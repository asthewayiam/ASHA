package com.asha.copilot.ai

import android.content.Context
import org.tensorflow.lite.Interpreter
import java.io.File
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import kotlin.math.abs

/**
 * RiskClassifier — Pregnancy risk stratification for ASHA Copilot.
 *
 * Runs an XGBoost model (exported to TFLite) over 12 clinical input features
 * and produces a [RiskTier] (LOW / MEDIUM / HIGH) together with a confidence
 * score and the name of the feature that deviates most from its normal range.
 *
 * Usage:
 * ```kotlin
 * RiskClassifier.init(context)
 * val result = RiskClassifier.classify(
 *     RiskClassifier.RiskInput(
 *         bpSystolic = 140f,
 *         bpDiastolic = 90f,
 *         fundalHeight = 28f,
 *         haemoglobin = 8.5f,
 *         oedema = 1f,
 *         gestationalAgeWeeks = 32f,
 *         weight = 52f,
 *         pallor = 1f,
 *         previousComplications = 0f,
 *         ancVisitsCount = 2f,
 *         age = 26f,
 *         gravida = 2f
 *     )
 * )
 * ```
 */
object RiskClassifier {

    // ── Enums & data classes ────────────────────────────────────────────────

    /** Pregnancy risk tiers. */
    enum class RiskTier { LOW, MEDIUM, HIGH }

    /**
     * Result of a risk classification.
     *
     * @property tier                  Predicted risk tier.
     * @property confidence            Model confidence (probability of predicted class).
     * @property topContributingFeature Human-readable name of the clinical feature
     *                                 that deviated most from its normal range.
     */
    data class RiskResult(
        val tier: RiskTier,
        val confidence: Float,
        val topContributingFeature: String
    )

    /**
     * Clinical input vector with 12 features.
     *
     * Binary flags ([oedema], [pallor], [previousComplications]) should be 0f or 1f.
     */
    data class RiskInput(
        val bpSystolic: Float,
        val bpDiastolic: Float,
        val fundalHeight: Float,
        val haemoglobin: Float,
        val oedema: Float,           // 0 or 1
        val gestationalAgeWeeks: Float,
        val weight: Float,
        val pallor: Float,           // 0 or 1
        val previousComplications: Float, // 0 or 1
        val ancVisitsCount: Float,
        val age: Float,
        val gravida: Float
    ) {
        /** Converts the input into a flat [FloatArray] in the model's expected order. */
        fun toFloatArray(): FloatArray = floatArrayOf(
            bpSystolic, bpDiastolic, fundalHeight, haemoglobin,
            oedema, gestationalAgeWeeks, weight, pallor,
            previousComplications, ancVisitsCount, age, gravida
        )
    }

    // ── Constants ───────────────────────────────────────────────────────────

    /** Human-readable feature names (order must match [RiskInput.toFloatArray]). */
    val FEATURE_NAMES = arrayOf(
        "BP Systolic",
        "BP Diastolic",
        "Fundal Height",
        "Haemoglobin",
        "Oedema",
        "Gestational Age (weeks)",
        "Weight",
        "Pallor",
        "Previous Complications",
        "ANC Visits Count",
        "Age",
        "Gravida"
    )

    /**
     * Normal ranges for each feature as `(low, high)`.
     * Binary flags use `(0, 0)` meaning "0 is normal, 1 is abnormal".
     */
    val NORMAL_RANGES = arrayOf(
        90f to 120f,    // BP Systolic
        60f to 80f,     // BP Diastolic
        24f to 36f,     // Fundal Height (cm, roughly weeks-matched)
        11f to 15f,     // Haemoglobin (g/dL)
        0f to 0f,       // Oedema (normal = absent = 0)
        37f to 42f,     // Gestational Age (weeks, term range)
        45f to 85f,     // Weight (kg)
        0f to 0f,       // Pallor (normal = absent = 0)
        0f to 0f,       // Previous Complications (normal = none)
        4f to 8f,       // ANC Visits Count
        18f to 35f,     // Age (years)
        1f to 4f        // Gravida
    )

    private const val NUM_FEATURES = 12
    private const val NUM_CLASSES = 3 // LOW, MEDIUM, HIGH

    // ── Lazy model ──────────────────────────────────────────────────────────

    private lateinit var appContext: Context

    /**
     * TFLite interpreter loaded lazily from internal storage.
     *
     * TODO: Place `xgboost-risk.tflite` at `filesDir/models/xgboost-risk.tflite`.
     */
    private val interpreter: Interpreter by lazy {
        val modelFile = File(appContext.filesDir, "models/xgboost-risk.tflite")
        if (!modelFile.exists()) {
            throw ModelNotLoadedException(
                "Risk-classifier model not found at ${modelFile.absolutePath}. " +
                "Download xgboost-risk.tflite and place it in Android internal storage under models/."
            )
        }
        val options = Interpreter.Options().apply {
            setNumThreads(2)
        }
        Interpreter(loadMappedFile(modelFile), options)
    }

    // ── Init ────────────────────────────────────────────────────────────────

    /**
     * Initialise the classifier with the application [context].
     * Must be called before [classify].
     */
    fun init(context: Context) {
        appContext = context.applicationContext
    }

    // ── Classification ──────────────────────────────────────────────────────

    /**
     * Classifies the given [input] into a [RiskTier].
     *
     * @return [RiskResult] containing tier, confidence, and the name of the
     *         most anomalous clinical feature.
     */
    fun classify(input: RiskInput): RiskResult {
        val features = input.toFloatArray()
        require(features.size == NUM_FEATURES) {
            "Expected $NUM_FEATURES features but got ${features.size}"
        }

        // Prepare input tensor [1, NUM_FEATURES]
        val inputBuffer = ByteBuffer.allocateDirect(NUM_FEATURES * 4)
            .order(ByteOrder.nativeOrder())
        features.forEach { inputBuffer.putFloat(it) }
        inputBuffer.rewind()

        // Prepare output tensor [1, NUM_CLASSES] — probabilities for LOW, MEDIUM, HIGH
        val outputBuffer = ByteBuffer.allocateDirect(NUM_CLASSES * 4)
            .order(ByteOrder.nativeOrder())

        interpreter.run(inputBuffer, outputBuffer)
        outputBuffer.rewind()

        val probabilities = FloatArray(NUM_CLASSES) { outputBuffer.getFloat() }
        val predictedIndex = probabilities.indices.maxByOrNull { probabilities[it] } ?: 0
        val confidence = probabilities[predictedIndex]

        val tier = when (predictedIndex) {
            0 -> RiskTier.LOW
            1 -> RiskTier.MEDIUM
            2 -> RiskTier.HIGH
            else -> RiskTier.MEDIUM
        }

        val topFeature = determineTopContributingFeature(features)

        return RiskResult(
            tier = tier,
            confidence = confidence,
            topContributingFeature = topFeature
        )
    }

    // ── Feature analysis ────────────────────────────────────────────────────

    /**
     * Determines which input feature deviates most from its normal range.
     *
     * For continuous features the deviation is `max(0, value − high)` or
     * `max(0, low − value)`, normalised by range width.
     * For binary flags any value of 1 counts as full deviation.
     */
    private fun determineTopContributingFeature(features: FloatArray): String {
        var maxDeviation = -1f
        var topIndex = 0

        for (i in features.indices) {
            val (low, high) = NORMAL_RANGES[i]
            val value = features[i]

            val deviation: Float = if (low == high) {
                // Binary flag — normal is 0; any positive value is abnormal.
                if (value > 0f) 1f else 0f
            } else {
                val rangeWidth = high - low
                when {
                    value < low -> abs(low - value) / rangeWidth
                    value > high -> abs(value - high) / rangeWidth
                    else -> 0f
                }
            }

            if (deviation > maxDeviation) {
                maxDeviation = deviation
                topIndex = i
            }
        }

        return FEATURE_NAMES[topIndex]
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

