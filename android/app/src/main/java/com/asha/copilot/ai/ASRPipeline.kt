package com.asha.copilot.ai

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import androidx.core.content.ContextCompat
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.tensorflow.lite.Interpreter
import java.io.File
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.max
import kotlin.math.min
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * ASRPipeline — Automatic Speech Recognition for ASHA Copilot.
 *
 * Records audio through [AudioRecord] at 16 kHz mono, computes an 80-bin
 * log-Mel spectrogram (Whisper format), and runs Whisper Tiny via TFLite to
 * produce a transcription.
 *
 * Usage:
 * ```kotlin
 * ASRPipeline.init(context)
 * val result = ASRPipeline.recordAndTranscribe()
 * println(result.text)     // transcribed text
 * println(result.language) // detected language
 * ```
 */
object ASRPipeline {

    // ── Data classes ────────────────────────────────────────────────────────

    /**
     * Result of a transcription.
     *
     * @property text       Transcribed text.
     * @property language   Detected / assumed language code (e.g. "hi", "en").
     * @property confidence Average token-level confidence.
     */
    data class TranscriptionResult(
        val text: String,
        val language: String,
        val confidence: Float
    )

    // ── Constants ───────────────────────────────────────────────────────────

    private const val SAMPLE_RATE = 16_000            // 16 kHz
    private const val CHANNEL_CONFIG = AudioFormat.CHANNEL_IN_MONO
    private const val AUDIO_FORMAT = AudioFormat.ENCODING_PCM_16BIT
    private const val MAX_RECORDING_SECONDS = 30      // Whisper context window
    private const val MAX_SAMPLES = SAMPLE_RATE * MAX_RECORDING_SECONDS // 480 000

    // Mel spectrogram parameters (Whisper defaults)
    private const val N_FFT = 400                     // 25 ms window @ 16 kHz
    private const val HOP_LENGTH = 160                // 10 ms hop  @ 16 kHz
    private const val N_MELS = 80
    private const val WHISPER_MEL_FRAMES = 3000       // 30 s × 100 frames/s

    // TODO: Maximum output token count for decoding
    private const val MAX_OUTPUT_TOKENS = 448

    // ── State ───────────────────────────────────────────────────────────────

    private lateinit var appContext: Context
    private var audioRecord: AudioRecord? = null
    private var isRecording = false
    private var recordingBuffer = mutableListOf<Short>()

    // ── Lazy model ──────────────────────────────────────────────────────────

    /**
     * TFLite interpreter for Whisper Tiny, loaded lazily.
     *
     * TODO: Place `whisper-tiny.tflite` at `filesDir/models/whisper-tiny.tflite`.
     */
    private val whisperInterpreter: Interpreter by lazy {
        val modelFile = File(appContext.filesDir, "models/whisper-tiny.tflite")
        if (!modelFile.exists()) {
            throw ModelNotLoadedException(
                "Whisper Tiny model not found at ${modelFile.absolutePath}. " +
                "Download whisper-tiny.tflite and place it in Android internal storage under models/."
            )
        }
        val options = Interpreter.Options().apply {
            setNumThreads(4)
        }
        Interpreter(loadMappedFile(modelFile), options)
    }

    // ── Init ────────────────────────────────────────────────────────────────

    /**
     * Initialise the ASR pipeline with the application [context].
     * Call once, e.g. in Application.onCreate.
     */
    fun init(context: Context) {
        appContext = context.applicationContext
    }

    /**
     * Eagerly loads the Whisper model so the first transcription is faster.
     *
     * TODO: Model path = `filesDir/models/whisper-tiny.tflite`
     */
    fun loadModel() {
        // Accessing the lazy property forces loading.
        whisperInterpreter.toString()
    }

    // ── Permission helpers ──────────────────────────────────────────────────

    /**
     * Returns `true` if the [Manifest.permission.RECORD_AUDIO] permission has
     * been granted.
     */
    fun hasRecordPermission(): Boolean =
        ContextCompat.checkSelfPermission(
            appContext,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED

    /**
     * List of runtime permissions required by the ASR pipeline.
     */
    val requiredPermissions: Array<String>
        get() = arrayOf(Manifest.permission.RECORD_AUDIO)

    // ── Recording ───────────────────────────────────────────────────────────

    /**
     * Starts recording 16 kHz mono PCM audio via [AudioRecord].
     *
     * @throws SecurityException if RECORD_AUDIO permission is missing.
     * @throws IllegalStateException if already recording.
     */
    fun startRecording() {
        check(!isRecording) { "Recording is already in progress." }
        if (!hasRecordPermission()) {
            throw SecurityException(
                "RECORD_AUDIO permission not granted. " +
                "Request it before calling startRecording()."
            )
        }

        val minBufSize = AudioRecord.getMinBufferSize(
            SAMPLE_RATE, CHANNEL_CONFIG, AUDIO_FORMAT
        )
        val bufferSize = max(minBufSize, SAMPLE_RATE * 2) // at least 1 s buffer

        audioRecord = AudioRecord(
            MediaRecorder.AudioSource.MIC,
            SAMPLE_RATE,
            CHANNEL_CONFIG,
            AUDIO_FORMAT,
            bufferSize
        )

        recordingBuffer = mutableListOf()
        audioRecord?.startRecording()
        isRecording = true

        // Spawn a reader thread that fills the buffer until stopped.
        Thread {
            val chunk = ShortArray(1024)
            while (isRecording) {
                val read = audioRecord?.read(chunk, 0, chunk.size) ?: 0
                if (read > 0) {
                    synchronized(recordingBuffer) {
                        for (i in 0 until read) {
                            if (recordingBuffer.size < MAX_SAMPLES) {
                                recordingBuffer.add(chunk[i])
                            }
                        }
                    }
                }
            }
        }.apply {
            name = "ASRPipeline-AudioReader"
            isDaemon = true
            start()
        }
    }

    /**
     * Stops the current recording and returns the captured PCM samples.
     *
     * @return Raw PCM samples as [ShortArray].
     * @throws IllegalStateException if not currently recording.
     */
    fun stopRecording(): ShortArray {
        check(isRecording) { "No recording in progress." }
        isRecording = false
        audioRecord?.stop()
        audioRecord?.release()
        audioRecord = null
        return synchronized(recordingBuffer) {
            recordingBuffer.toShortArray()
        }
    }

    // ── Audio preprocessing ─────────────────────────────────────────────────

    /**
     * Converts raw PCM [samples] into a log-Mel spectrogram suitable for
     * Whisper Tiny.
     *
     * Steps:
     * 1. Convert Int16 → Float32 and normalise to [-1, 1].
     * 2. Pad / trim to exactly 30 seconds (480 000 samples).
     * 3. Compute STFT with 25 ms window / 10 ms hop.
     * 4. Apply 80-bin Mel filter bank.
     * 5. Log-scale and clamp.
     *
     * @return Flattened float array of shape `[N_MELS × WHISPER_MEL_FRAMES]`.
     */
    fun preprocessAudio(samples: ShortArray): FloatArray {
        // Step 1 — normalise to [-1, 1]
        var audio = FloatArray(samples.size) { samples[it].toFloat() / 32768f }

        // Step 2 — pad or trim to 30 s
        audio = padOrTrim(audio, MAX_SAMPLES)

        // Step 3 — STFT magnitudes
        val magnitudes = computeSTFTMagnitudes(audio)

        // Step 4 — Mel filter bank
        val melFilters = createMelFilterBank(SAMPLE_RATE, N_FFT, N_MELS)
        val melSpec = applyMelFilters(magnitudes, melFilters)

        // Step 5 — log scale and clamp
        val logMelSpec = FloatArray(melSpec.size) {
            val clamped = max(melSpec[it], 1e-10f)
            ln(clamped)
        }

        // Normalise to Whisper convention: max = 0, floor at max − 8
        val maxVal = logMelSpec.maxOrNull() ?: 0f
        for (i in logMelSpec.indices) {
            logMelSpec[i] = max(logMelSpec[i], maxVal - 8f)
            logMelSpec[i] = (logMelSpec[i] + 4f) / 4f // shift into roughly [0, 1]
        }

        return logMelSpec
    }

    /** Pads with zeros or trims [audio] to exactly [targetLength] samples. */
    private fun padOrTrim(audio: FloatArray, targetLength: Int): FloatArray {
        return when {
            audio.size == targetLength -> audio
            audio.size > targetLength -> audio.copyOfRange(0, targetLength)
            else -> FloatArray(targetLength).also { audio.copyInto(it) }
        }
    }

    /**
     * Computes STFT magnitude-squared with a Hann window.
     *
     * @return 2-D array flattened as `[numFrames][N_FFT/2 + 1]`.
     */
    private fun computeSTFTMagnitudes(audio: FloatArray): Array<FloatArray> {
        val numFrames = WHISPER_MEL_FRAMES
        val fftBins = N_FFT / 2 + 1
        val window = hannWindow(N_FFT)
        val magnitudes = Array(numFrames) { FloatArray(fftBins) }

        for (frame in 0 until numFrames) {
            val start = frame * HOP_LENGTH
            val windowed = FloatArray(N_FFT) { i ->
                val idx = start + i
                if (idx < audio.size) audio[idx] * window[i] else 0f
            }

            // Naive DFT — acceptable for on-device prototype; replace with FFT for prod.
            // TODO: Replace with an optimised FFT (e.g. JTransforms or native).
            for (k in 0 until fftBins) {
                var real = 0f
                var imag = 0f
                val freq = 2.0 * PI * k / N_FFT
                for (n in windowed.indices) {
                    val angle = (freq * n).toFloat()
                    real += windowed[n] * cos(angle.toDouble()).toFloat()
                    imag -= windowed[n] * kotlin.math.sin(angle.toDouble()).toFloat()
                }
                magnitudes[frame][k] = real * real + imag * imag
            }
        }

        return magnitudes
    }

    /** Generates a Hann window of length [size]. */
    private fun hannWindow(size: Int): FloatArray =
        FloatArray(size) { n ->
            (0.5 * (1.0 - cos(2.0 * PI * n / (size - 1)))).toFloat()
        }

    /**
     * Creates an 80-bin Mel filter bank.
     *
     * @return Array of [N_MELS] filters, each of length `N_FFT / 2 + 1`.
     */
    private fun createMelFilterBank(
        sampleRate: Int,
        nFft: Int,
        nMels: Int
    ): Array<FloatArray> {
        val fftBins = nFft / 2 + 1
        val fMin = 0.0
        val fMax = sampleRate / 2.0

        fun hzToMel(hz: Double): Double = 2595.0 * kotlin.math.log10(1.0 + hz / 700.0)
        fun melToHz(mel: Double): Double = 700.0 * (10.0.pow(mel / 2595.0) - 1.0)

        val melMin = hzToMel(fMin)
        val melMax = hzToMel(fMax)
        val melPoints = DoubleArray(nMels + 2) { i ->
            melToHz(melMin + (melMax - melMin) * i / (nMels + 1))
        }
        val binPoints = IntArray(nMels + 2) { i ->
            floor(melPoints[i] * (nFft + 1) / sampleRate).roundToInt()
        }

        val filters = Array(nMels) { FloatArray(fftBins) }
        for (m in 0 until nMels) {
            for (k in binPoints[m]..min(binPoints[m + 2], fftBins - 1)) {
                filters[m][k] = when {
                    k < binPoints[m + 1] && binPoints[m + 1] != binPoints[m] ->
                        (k - binPoints[m]).toFloat() / (binPoints[m + 1] - binPoints[m])
                    k >= binPoints[m + 1] && binPoints[m + 2] != binPoints[m + 1] ->
                        (binPoints[m + 2] - k).toFloat() / (binPoints[m + 2] - binPoints[m + 1])
                    else -> 0f
                }
            }
        }
        return filters
    }

    /**
     * Applies Mel filter bank to STFT magnitudes.
     *
     * @return Flattened `[N_MELS × numFrames]` float array.
     */
    private fun applyMelFilters(
        magnitudes: Array<FloatArray>,
        melFilters: Array<FloatArray>
    ): FloatArray {
        val numFrames = magnitudes.size
        val result = FloatArray(N_MELS * numFrames)
        for (m in 0 until N_MELS) {
            for (t in 0 until numFrames) {
                var sum = 0f
                for (k in melFilters[m].indices) {
                    sum += melFilters[m][k] * magnitudes[t][k]
                }
                result[m * numFrames + t] = sum
            }
        }
        return result
    }

    // ── Transcription ───────────────────────────────────────────────────────

    /**
     * Runs Whisper Tiny inference on [audioFeatures] (log-Mel spectrogram).
     *
     * @return [TranscriptionResult] with decoded text, language, and confidence.
     */
    suspend fun transcribe(audioFeatures: FloatArray): TranscriptionResult =
        withContext(Dispatchers.Default) {
            // TODO: Implement full Whisper Tiny TFLite inference.
            //
            // Rough flow:
            //   1. Prepare input tensor from audioFeatures shaped [1, N_MELS, WHISPER_MEL_FRAMES].
            //   2. Run encoder: whisperInterpreter.run(encoderInput, encoderOutput).
            //   3. Auto-regressive decoder loop (up to MAX_OUTPUT_TOKENS):
            //      a. Feed previous tokens + encoder output.
            //      b. Greedy-decode the next token ID.
            //      c. Break on <|endoftext|> token.
            //   4. Map token IDs → text using the vocabulary file.
            //
            // val inputBuffer = ByteBuffer.allocateDirect(N_MELS * WHISPER_MEL_FRAMES * 4)
            //     .order(ByteOrder.nativeOrder())
            // audioFeatures.forEach { inputBuffer.putFloat(it) }
            // inputBuffer.rewind()
            //
            // val outputBuffer = ByteBuffer.allocateDirect(MAX_OUTPUT_TOKENS * 4)
            //     .order(ByteOrder.nativeOrder())
            //
            // whisperInterpreter.run(inputBuffer, outputBuffer)
            // outputBuffer.rewind()
            //
            // val tokenIds = IntArray(MAX_OUTPUT_TOKENS) { outputBuffer.getInt() }
            // val text = decodeTokens(tokenIds)
            //
            // TODO: Token vocabulary file path = filesDir/models/whisper-vocab.json

            TranscriptionResult(
                text = "⚠️ Whisper model not loaded. Place whisper-tiny.tflite in internal storage/models/.",
                language = "unknown",
                confidence = 0f
            )
        }

    // ── Full pipeline ───────────────────────────────────────────────────────

    /**
     * End-to-end pipeline: record audio → preprocess → transcribe.
     *
     * Call [startRecording] beforehand, then this method will [stopRecording],
     * compute features, and run the model.
     *
     * If recording has not been started, this records for up to
     * [MAX_RECORDING_SECONDS] seconds automatically.
     *
     * @return [TranscriptionResult].
     */
    suspend fun recordAndTranscribe(): TranscriptionResult =
        withContext(Dispatchers.IO) {
            if (!isRecording) {
                startRecording()
                // Record for a short duration (placeholder — in production the UI
                // controls start/stop).
                kotlinx.coroutines.delay(5_000L) // 5 seconds default
            }
            val samples = stopRecording()
            val features = preprocessAudio(samples)
            transcribe(features)
        }

    // ── Helpers ─────────────────────────────────────────────────────────────

    /** Memory-maps a model file for efficient TFLite loading. */
    private fun loadMappedFile(file: File): MappedByteBuffer {
        FileInputStream(file).use { fis ->
            val channel = fis.channel
            return channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size())
        }
    }
}

