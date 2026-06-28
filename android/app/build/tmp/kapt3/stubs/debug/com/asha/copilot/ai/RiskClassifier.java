package com.asha.copilot.ai;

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
 *    RiskClassifier.RiskInput(
 *        bpSystolic = 140f,
 *        bpDiastolic = 90f,
 *        fundalHeight = 28f,
 *        haemoglobin = 8.5f,
 *        oedema = 1f,
 *        gestationalAgeWeeks = 32f,
 *        weight = 52f,
 *        pallor = 1f,
 *        previousComplications = 0f,
 *        ancVisitsCount = 2f,
 *        age = 26f,
 *        gravida = 2f
 *    )
 * )
 * ```
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003()*B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0010\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0013J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\'H\u0002R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R%\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\u0004\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006+"}, d2 = {"Lcom/asha/copilot/ai/RiskClassifier;", "", "()V", "FEATURE_NAMES", "", "", "getFEATURE_NAMES", "()[Ljava/lang/String;", "[Ljava/lang/String;", "NORMAL_RANGES", "Lkotlin/Pair;", "", "getNORMAL_RANGES", "()[Lkotlin/Pair;", "[Lkotlin/Pair;", "NUM_CLASSES", "", "NUM_FEATURES", "appContext", "Landroid/content/Context;", "interpreter", "Lorg/tensorflow/lite/Interpreter;", "getInterpreter", "()Lorg/tensorflow/lite/Interpreter;", "interpreter$delegate", "Lkotlin/Lazy;", "classify", "Lcom/asha/copilot/ai/RiskClassifier$RiskResult;", "input", "Lcom/asha/copilot/ai/RiskClassifier$RiskInput;", "determineTopContributingFeature", "features", "", "init", "", "context", "loadMappedFile", "Ljava/nio/MappedByteBuffer;", "file", "Ljava/io/File;", "RiskInput", "RiskResult", "RiskTier", "app_debug"})
public final class RiskClassifier {
    
    /**
     * Human-readable feature names (order must match [RiskInput.toFloatArray]).
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String[] FEATURE_NAMES = {"BP Systolic", "BP Diastolic", "Fundal Height", "Haemoglobin", "Oedema", "Gestational Age (weeks)", "Weight", "Pallor", "Previous Complications", "ANC Visits Count", "Age", "Gravida"};
    
    /**
     * Normal ranges for each feature as `(low, high)`.
     * Binary flags use `(0, 0)` meaning "0 is normal, 1 is abnormal".
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Pair<java.lang.Float, java.lang.Float>[] NORMAL_RANGES = null;
    private static final int NUM_FEATURES = 12;
    private static final int NUM_CLASSES = 3;
    private static android.content.Context appContext;
    
    /**
     * TFLite interpreter loaded lazily from internal storage.
     *
     * TODO: Place `xgboost-risk.tflite` at `filesDir/models/xgboost-risk.tflite`.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy interpreter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.ai.RiskClassifier INSTANCE = null;
    
    private RiskClassifier() {
        super();
    }
    
    /**
     * Human-readable feature names (order must match [RiskInput.toFloatArray]).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String[] getFEATURE_NAMES() {
        return null;
    }
    
    /**
     * Normal ranges for each feature as `(low, high)`.
     * Binary flags use `(0, 0)` meaning "0 is normal, 1 is abnormal".
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.Float, java.lang.Float>[] getNORMAL_RANGES() {
        return null;
    }
    
    /**
     * TFLite interpreter loaded lazily from internal storage.
     *
     * TODO: Place `xgboost-risk.tflite` at `filesDir/models/xgboost-risk.tflite`.
     */
    private final org.tensorflow.lite.Interpreter getInterpreter() {
        return null;
    }
    
    /**
     * Initialise the classifier with the application [context].
     * Must be called before [classify].
     */
    public final void init(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
    }
    
    /**
     * Classifies the given [input] into a [RiskTier].
     *
     * @return [RiskResult] containing tier, confidence, and the name of the
     *        most anomalous clinical feature.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.ai.RiskClassifier.RiskResult classify(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.ai.RiskClassifier.RiskInput input) {
        return null;
    }
    
    /**
     * Determines which input feature deviates most from its normal range.
     *
     * For continuous features the deviation is `max(0, value − high)` or
     * `max(0, low − value)`, normalised by range width.
     * For binary flags any value of 1 counts as full deviation.
     */
    private final java.lang.String determineTopContributingFeature(float[] features) {
        return null;
    }
    
    /**
     * Memory-maps a model file for efficient TFLite loading.
     */
    private final java.nio.MappedByteBuffer loadMappedFile(java.io.File file) {
        return null;
    }
    
    /**
     * Clinical input vector with 12 features.
     *
     * Binary flags ([oedema], [pallor], [previousComplications]) should be 0f or 1f.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u0081\u0001\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\u0006\u0010/\u001a\u000200J\t\u00101\u001a\u000202H\u00d6\u0001R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u00063"}, d2 = {"Lcom/asha/copilot/ai/RiskClassifier$RiskInput;", "", "bpSystolic", "", "bpDiastolic", "fundalHeight", "haemoglobin", "oedema", "gestationalAgeWeeks", "weight", "pallor", "previousComplications", "ancVisitsCount", "age", "gravida", "(FFFFFFFFFFFF)V", "getAge", "()F", "getAncVisitsCount", "getBpDiastolic", "getBpSystolic", "getFundalHeight", "getGestationalAgeWeeks", "getGravida", "getHaemoglobin", "getOedema", "getPallor", "getPreviousComplications", "getWeight", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toFloatArray", "", "toString", "", "app_debug"})
    public static final class RiskInput {
        private final float bpSystolic = 0.0F;
        private final float bpDiastolic = 0.0F;
        private final float fundalHeight = 0.0F;
        private final float haemoglobin = 0.0F;
        private final float oedema = 0.0F;
        private final float gestationalAgeWeeks = 0.0F;
        private final float weight = 0.0F;
        private final float pallor = 0.0F;
        private final float previousComplications = 0.0F;
        private final float ancVisitsCount = 0.0F;
        private final float age = 0.0F;
        private final float gravida = 0.0F;
        
        public RiskInput(float bpSystolic, float bpDiastolic, float fundalHeight, float haemoglobin, float oedema, float gestationalAgeWeeks, float weight, float pallor, float previousComplications, float ancVisitsCount, float age, float gravida) {
            super();
        }
        
        public final float getBpSystolic() {
            return 0.0F;
        }
        
        public final float getBpDiastolic() {
            return 0.0F;
        }
        
        public final float getFundalHeight() {
            return 0.0F;
        }
        
        public final float getHaemoglobin() {
            return 0.0F;
        }
        
        public final float getOedema() {
            return 0.0F;
        }
        
        public final float getGestationalAgeWeeks() {
            return 0.0F;
        }
        
        public final float getWeight() {
            return 0.0F;
        }
        
        public final float getPallor() {
            return 0.0F;
        }
        
        public final float getPreviousComplications() {
            return 0.0F;
        }
        
        public final float getAncVisitsCount() {
            return 0.0F;
        }
        
        public final float getAge() {
            return 0.0F;
        }
        
        public final float getGravida() {
            return 0.0F;
        }
        
        /**
         * Converts the input into a flat [FloatArray] in the model's expected order.
         */
        @org.jetbrains.annotations.NotNull()
        public final float[] toFloatArray() {
            return null;
        }
        
        public final float component1() {
            return 0.0F;
        }
        
        public final float component10() {
            return 0.0F;
        }
        
        public final float component11() {
            return 0.0F;
        }
        
        public final float component12() {
            return 0.0F;
        }
        
        public final float component2() {
            return 0.0F;
        }
        
        public final float component3() {
            return 0.0F;
        }
        
        public final float component4() {
            return 0.0F;
        }
        
        public final float component5() {
            return 0.0F;
        }
        
        public final float component6() {
            return 0.0F;
        }
        
        public final float component7() {
            return 0.0F;
        }
        
        public final float component8() {
            return 0.0F;
        }
        
        public final float component9() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RiskClassifier.RiskInput copy(float bpSystolic, float bpDiastolic, float fundalHeight, float haemoglobin, float oedema, float gestationalAgeWeeks, float weight, float pallor, float previousComplications, float ancVisitsCount, float age, float gravida) {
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
    
    /**
     * Result of a risk classification.
     *
     * @property tier                  Predicted risk tier.
     * @property confidence            Model confidence (probability of predicted class).
     * @property topContributingFeature Human-readable name of the clinical feature
     *                                that deviated most from its normal range.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J\'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2 = {"Lcom/asha/copilot/ai/RiskClassifier$RiskResult;", "", "tier", "Lcom/asha/copilot/ai/RiskClassifier$RiskTier;", "confidence", "", "topContributingFeature", "", "(Lcom/asha/copilot/ai/RiskClassifier$RiskTier;FLjava/lang/String;)V", "getConfidence", "()F", "getTier", "()Lcom/asha/copilot/ai/RiskClassifier$RiskTier;", "getTopContributingFeature", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class RiskResult {
        @org.jetbrains.annotations.NotNull()
        private final com.asha.copilot.ai.RiskClassifier.RiskTier tier = null;
        private final float confidence = 0.0F;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String topContributingFeature = null;
        
        public RiskResult(@org.jetbrains.annotations.NotNull()
        com.asha.copilot.ai.RiskClassifier.RiskTier tier, float confidence, @org.jetbrains.annotations.NotNull()
        java.lang.String topContributingFeature) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RiskClassifier.RiskTier getTier() {
            return null;
        }
        
        public final float getConfidence() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getTopContributingFeature() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RiskClassifier.RiskTier component1() {
            return null;
        }
        
        public final float component2() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RiskClassifier.RiskResult copy(@org.jetbrains.annotations.NotNull()
        com.asha.copilot.ai.RiskClassifier.RiskTier tier, float confidence, @org.jetbrains.annotations.NotNull()
        java.lang.String topContributingFeature) {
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
    
    /**
     * Pregnancy risk tiers.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/asha/copilot/ai/RiskClassifier$RiskTier;", "", "(Ljava/lang/String;I)V", "LOW", "MEDIUM", "HIGH", "app_debug"})
    public static enum RiskTier {
        /*public static final*/ LOW /* = new LOW() */,
        /*public static final*/ MEDIUM /* = new MEDIUM() */,
        /*public static final*/ HIGH /* = new HIGH() */;
        
        RiskTier() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.asha.copilot.ai.RiskClassifier.RiskTier> getEntries() {
            return null;
        }
    }
}