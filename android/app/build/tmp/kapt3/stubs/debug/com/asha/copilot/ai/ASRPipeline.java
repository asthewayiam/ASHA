package com.asha.copilot.ai;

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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001GB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J)\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00182\f\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u0018H\u0002\u00a2\u0006\u0002\u0010&J\u001b\u0010\'\u001a\b\u0012\u0004\u0012\u00020#0\u00182\u0006\u0010(\u001a\u00020#H\u0002\u00a2\u0006\u0002\u0010)J+\u0010*\u001a\b\u0012\u0004\u0012\u00020#0\u00182\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0004H\u0002\u00a2\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u00020\u0004H\u0002J\u0006\u00101\u001a\u00020\u0013J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u000fJ\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J\u0006\u00109\u001a\u000203J\u0018\u0010:\u001a\u00020#2\u0006\u0010(\u001a\u00020#2\u0006\u0010;\u001a\u00020\u0004H\u0002J\u000e\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020@H\u0086@\u00a2\u0006\u0002\u0010AJ\u0006\u0010B\u001a\u000203J\u0006\u0010C\u001a\u00020>J\u0016\u0010D\u001a\u00020@2\u0006\u0010E\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u0010FR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006H"}, d2 = {"Lcom/asha/copilot/ai/ASRPipeline;", "", "()V", "AUDIO_FORMAT", "", "CHANNEL_CONFIG", "HOP_LENGTH", "MAX_OUTPUT_TOKENS", "MAX_RECORDING_SECONDS", "MAX_SAMPLES", "N_FFT", "N_MELS", "SAMPLE_RATE", "WHISPER_MEL_FRAMES", "appContext", "Landroid/content/Context;", "audioRecord", "Landroid/media/AudioRecord;", "isRecording", "", "recordingBuffer", "", "", "requiredPermissions", "", "", "getRequiredPermissions", "()[Ljava/lang/String;", "whisperInterpreter", "Lorg/tensorflow/lite/Interpreter;", "getWhisperInterpreter", "()Lorg/tensorflow/lite/Interpreter;", "whisperInterpreter$delegate", "Lkotlin/Lazy;", "applyMelFilters", "", "magnitudes", "melFilters", "([[F[[F)[F", "computeSTFTMagnitudes", "audio", "([F)[[F", "createMelFilterBank", "sampleRate", "nFft", "nMels", "(III)[[F", "hannWindow", "size", "hasRecordPermission", "init", "", "context", "loadMappedFile", "Ljava/nio/MappedByteBuffer;", "file", "Ljava/io/File;", "loadModel", "padOrTrim", "targetLength", "preprocessAudio", "samples", "", "recordAndTranscribe", "Lcom/asha/copilot/ai/ASRPipeline$TranscriptionResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startRecording", "stopRecording", "transcribe", "audioFeatures", "([FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TranscriptionResult", "app_debug"})
public final class ASRPipeline {
    private static final int SAMPLE_RATE = 16000;
    private static final int CHANNEL_CONFIG = android.media.AudioFormat.CHANNEL_IN_MONO;
    private static final int AUDIO_FORMAT = android.media.AudioFormat.ENCODING_PCM_16BIT;
    private static final int MAX_RECORDING_SECONDS = 30;
    private static final int MAX_SAMPLES = 480000;
    private static final int N_FFT = 400;
    private static final int HOP_LENGTH = 160;
    private static final int N_MELS = 80;
    private static final int WHISPER_MEL_FRAMES = 3000;
    private static final int MAX_OUTPUT_TOKENS = 448;
    private static android.content.Context appContext;
    @org.jetbrains.annotations.Nullable()
    private static android.media.AudioRecord audioRecord;
    private static boolean isRecording = false;
    @org.jetbrains.annotations.NotNull()
    private static java.util.List<java.lang.Short> recordingBuffer;
    
    /**
     * TFLite interpreter for Whisper Tiny, loaded lazily.
     *
     * TODO: Place `whisper-tiny.tflite` at `filesDir/models/whisper-tiny.tflite`.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy whisperInterpreter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.ai.ASRPipeline INSTANCE = null;
    
    private ASRPipeline() {
        super();
    }
    
    /**
     * TFLite interpreter for Whisper Tiny, loaded lazily.
     *
     * TODO: Place `whisper-tiny.tflite` at `filesDir/models/whisper-tiny.tflite`.
     */
    private final org.tensorflow.lite.Interpreter getWhisperInterpreter() {
        return null;
    }
    
    /**
     * Initialise the ASR pipeline with the application [context].
     * Call once, e.g. in Application.onCreate.
     */
    public final void init(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Eagerly loads the Whisper model so the first transcription is faster.
     *
     * TODO: Model path = `filesDir/models/whisper-tiny.tflite`
     */
    public final void loadModel() {
    }
    
    /**
     * Returns `true` if the [Manifest.permission.RECORD_AUDIO] permission has
     * been granted.
     */
    public final boolean hasRecordPermission() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String[] getRequiredPermissions() {
        return null;
    }
    
    /**
     * Starts recording 16 kHz mono PCM audio via [AudioRecord].
     *
     * @throws SecurityException if RECORD_AUDIO permission is missing.
     * @throws IllegalStateException if already recording.
     */
    public final void startRecording() {
    }
    
    /**
     * Stops the current recording and returns the captured PCM samples.
     *
     * @return Raw PCM samples as [ShortArray].
     * @throws IllegalStateException if not currently recording.
     */
    @org.jetbrains.annotations.NotNull()
    public final short[] stopRecording() {
        return null;
    }
    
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
    @org.jetbrains.annotations.NotNull()
    public final float[] preprocessAudio(@org.jetbrains.annotations.NotNull()
    short[] samples) {
        return null;
    }
    
    /**
     * Pads with zeros or trims [audio] to exactly [targetLength] samples.
     */
    private final float[] padOrTrim(float[] audio, int targetLength) {
        return null;
    }
    
    /**
     * Computes STFT magnitude-squared with a Hann window.
     *
     * @return 2-D array flattened as `[numFrames][N_FFT/2 + 1]`.
     */
    private final float[][] computeSTFTMagnitudes(float[] audio) {
        return null;
    }
    
    /**
     * Generates a Hann window of length [size].
     */
    private final float[] hannWindow(int size) {
        return null;
    }
    
    /**
     * Creates an 80-bin Mel filter bank.
     *
     * @return Array of [N_MELS] filters, each of length `N_FFT / 2 + 1`.
     */
    private final float[][] createMelFilterBank(int sampleRate, int nFft, int nMels) {
        return null;
    }
    
    /**
     * Applies Mel filter bank to STFT magnitudes.
     *
     * @return Flattened `[N_MELS × numFrames]` float array.
     */
    private final float[] applyMelFilters(float[][] magnitudes, float[][] melFilters) {
        return null;
    }
    
    /**
     * Runs Whisper Tiny inference on [audioFeatures] (log-Mel spectrogram).
     *
     * @return [TranscriptionResult] with decoded text, language, and confidence.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object transcribe(@org.jetbrains.annotations.NotNull()
    float[] audioFeatures, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.ai.ASRPipeline.TranscriptionResult> $completion) {
        return null;
    }
    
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
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object recordAndTranscribe(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.ai.ASRPipeline.TranscriptionResult> $completion) {
        return null;
    }
    
    /**
     * Memory-maps a model file for efficient TFLite loading.
     */
    private final java.nio.MappedByteBuffer loadMappedFile(java.io.File file) {
        return null;
    }
    
    /**
     * Result of a transcription.
     *
     * @property text       Transcribed text.
     * @property language   Detected / assumed language code (e.g. "hi", "en").
     * @property confidence Average token-level confidence.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J\'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u0017"}, d2 = {"Lcom/asha/copilot/ai/ASRPipeline$TranscriptionResult;", "", "text", "", "language", "confidence", "", "(Ljava/lang/String;Ljava/lang/String;F)V", "getConfidence", "()F", "getLanguage", "()Ljava/lang/String;", "getText", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class TranscriptionResult {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String text = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String language = null;
        private final float confidence = 0.0F;
        
        public TranscriptionResult(@org.jetbrains.annotations.NotNull()
        java.lang.String text, @org.jetbrains.annotations.NotNull()
        java.lang.String language, float confidence) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getText() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getLanguage() {
            return null;
        }
        
        public final float getConfidence() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final float component3() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.ASRPipeline.TranscriptionResult copy(@org.jetbrains.annotations.NotNull()
        java.lang.String text, @org.jetbrains.annotations.NotNull()
        java.lang.String language, float confidence) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}