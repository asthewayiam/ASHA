package com.asha.copilot.ai

import android.content.Context
import android.graphics.Bitmap
import org.tensorflow.lite.Interpreter
import java.io.File
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

/**
 * AnaemiaDetector — Conjunctiva pallor detection for ASHA Copilot.
 *
 * Uses a MobileNetV3-based classifier to estimate anaemia severity from a
 * photograph of the patient's lower-eyelid conjunctiva. The model outputs
 * probabilities for four classes: Normal, Mild, Moderate, Severe anaemia.
 *
 * Optionally provides a rough haemoglobin estimate derived from the
 * classification midpoints.
 *
 * Usage:
 * ```kotlin
 * AnaemiaDetector.init(context)
 * val bitmap = ... // conjunctiva photo
 * val result = AnaemiaDetector.classify(bitmap)
 * println("${result.classification}: ${result.confidence}")
 * println("Estimated Hb: ${result.haemoglobinEstimate} g/dL")
 * ```
 */
object AnaemiaDetector {

    // ── Data class ──────────────────────────────────────────────────────────

    /**
     * Result of the anaemia classification.
     *
     * @property classification      Human-readable label: "Normal", "Mild Anaemia",
     *                               "Moderate Anaemia", or "Severe Anaemia".
     * @property confidence          Probability of the predicted class (0–1).
     * @property haemoglobinEstimate Rough Hb estimate (g/dL) based on classification
     *                               midpoint. May be null if mapping is unavailable.
     */
    data class AnaemiaResult(
        val classification: String,
        val confidence: Float,
        val haemoglobinEstimate: Float?
    )

    // ── Constants ───────────────────────────────────────────────────────────

    private const val IMAGE_SIZE = 224            // MobileNetV3 input resolution
    private const val NUM_CHANNELS = 3            // RGB
    private const val NUM_CLASSES = 4
    private const val PIXEL_SIZE = 4              // Float32

    /** Class labels in model output order. */
    private val CLASS_LABELS = arrayOf(
        "Normal",
        "Mild Anaemia",
        "Moderate Anaemia",
        "Severe Anaemia"
    )

    /**
     * Approximate haemoglobin midpoints (g/dL) per WHO anaemia classification
     * for non-pregnant women (used as rough estimates):
     * - Normal: ≥12 → midpoint 13.0
     * - Mild:   11–11.9 → midpoint 11.5
     * - Moderate: 8–10.9 → midpoint 9.5
     * - Severe: <8 → midpoint 6.5
     */
    private val HB_MIDPOINTS = floatArrayOf(13.0f, 11.5f, 9.5f, 6.5f)

    // ── Lazy model ──────────────────────────────────────────────────────────

    private lateinit var appContext: Context

    /**
     * TFLite interpreter for MobileNetV3-anaemia, loaded lazily.
     *
     * TODO: Place `mobilenetv3-anaemia.tflite` at `filesDir/models/mobilenetv3-anaemia.tflite`.
     */
    private val interpreter: Interpreter by lazy {
        val modelFile = File(appContext.filesDir, "models/mobilenetv3-anaemia.tflite")
        if (!modelFile.exists()) {
            throw ModelNotLoadedException(
                "Anaemia detector model not found at ${modelFile.absolutePath}. " +
                "Download mobilenetv3-anaemia.tflite and place it in Android internal " +
                "storage under models/."
            )
        }
        val options = Interpreter.Options().apply {
            setNumThreads(4)
        }
        Interpreter(loadMappedFile(modelFile), options)
    }

    // ── Init ────────────────────────────────────────────────────────────────

    /**
     * Initialise the detector with the application [context].
     * Must be called before [classify].
     */
    fun init(context: Context) {
        appContext = context.applicationContext
    }

    /**
     * Eagerly loads the TFLite model so the first classification is faster.
     *
     * TODO: Model path = `filesDir/models/mobilenetv3-anaemia.tflite`
     */
    fun loadModel() {
        // Accessing the lazy property forces loading.
        interpreter.toString()
    }

    // ── Image preprocessing ─────────────────────────────────────────────────

    /**
     * Preprocesses a [Bitmap] for MobileNetV3 inference.
     *
     * Steps:
     * 1. Resize to 224 × 224.
     * 2. Extract RGB pixel values.
     * 3. Normalise each channel to [0, 1] (divide by 255).
     * 4. Pack into a [ByteBuffer] in `NHWC` order (batch=1, H, W, C).
     *
     * @return Direct [ByteBuffer] ready for TFLite input.
     */
    fun preprocessImage(bitmap: Bitmap): ByteBuffer {
        val resized = Bitmap.createScaledBitmap(bitmap, IMAGE_SIZE, IMAGE_SIZE, true)

        val bufferSize = 1 * IMAGE_SIZE * IMAGE_SIZE * NUM_CHANNELS * PIXEL_SIZE
        val buffer = ByteBuffer.allocateDirect(bufferSize).apply {
            order(ByteOrder.nativeOrder())
        }

        val pixels = IntArray(IMAGE_SIZE * IMAGE_SIZE)
        resized.getPixels(pixels, 0, IMAGE_SIZE, 0, 0, IMAGE_SIZE, IMAGE_SIZE)

        for (pixel in pixels) {
            // Extract RGB and normalise to [0, 1]
            val r = ((pixel shr 16) and 0xFF) / 255f
            val g = ((pixel shr 8) and 0xFF) / 255f
            val b = (pixel and 0xFF) / 255f
            buffer.putFloat(r)
            buffer.putFloat(g)
            buffer.putFloat(b)
        }

        buffer.rewind()

        // Recycle the intermediate bitmap if it was newly created
        if (resized !== bitmap) {
            resized.recycle()
        }

        return buffer
    }

    // ── Classification ──────────────────────────────────────────────────────

    /**
     * Classifies a conjunctiva photograph into one of four anaemia categories.
     *
     * @param bitmap Camera or gallery image of the patient's lower-eyelid
     *               conjunctiva. Any resolution is accepted (will be resized).
     * @return [AnaemiaResult] with classification label, confidence, and
     *         optional Hb estimate.
     */
    fun classify(bitmap: Bitmap): AnaemiaResult {
        val inputBuffer = preprocessImage(bitmap)

        // Output: [1, NUM_CLASSES] probabilities
        val outputBuffer = ByteBuffer.allocateDirect(NUM_CLASSES * PIXEL_SIZE)
            .order(ByteOrder.nativeOrder())

        interpreter.run(inputBuffer, outputBuffer)
        outputBuffer.rewind()

        val probabilities = FloatArray(NUM_CLASSES) { outputBuffer.getFloat() }

        // Apply softmax if the model outputs logits instead of probabilities.
        // Most exported TFLite models include a final softmax, but we guard
        // against unnormalised outputs.
        val probs = softmaxIfNeeded(probabilities)

        val predictedIndex = probs.indices.maxByOrNull { probs[it] } ?: 0
        val confidence = probs[predictedIndex]

        return AnaemiaResult(
            classification = CLASS_LABELS[predictedIndex],
            confidence = confidence,
            haemoglobinEstimate = HB_MIDPOINTS[predictedIndex]
        )
    }

    // ── Helpers ─────────────────────────────────────────────────────────────

    /**
     * Applies softmax only if [values] do not already sum to ~1.0.
     */
    private fun softmaxIfNeeded(values: FloatArray): FloatArray {
        val sum = values.sum()
        // If already normalised (within tolerance), return as-is
        if (sum in 0.95f..1.05f) return values

        val maxVal = values.maxOrNull() ?: 0f
        val exps = FloatArray(values.size) { kotlin.math.exp((values[it] - maxVal).toDouble()).toFloat() }
        val expSum = exps.sum()
        return FloatArray(values.size) { exps[it] / expSum }
    }

    /** Memory-maps a model file for efficient TFLite loading. */
    private fun loadMappedFile(file: File): MappedByteBuffer {
        FileInputStream(file).use { fis ->
            val channel = fis.channel
            return channel.map(FileChannel.MapMode.READ_ONLY, 0, channel.size())
        }
    }
}

