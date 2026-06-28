package com.asha.copilot.ai;

/**
 * NERMapper — Named-Entity / Vital-Sign extractor for ASHA Copilot.
 *
 * Extracts clinical vitals (BP, haemoglobin, weight, gestational age,
 * temperature) from free-text transcriptions in **English** and **Hindi**
 * (transliterated to Latin script).
 *
 * Hindi number words are mapped to numeric values so voice-dictated readings
 * like *"ek sau bees upar aathsath"* become systolic 120, diastolic 68.
 *
 * Usage:
 * ```kotlin
 * val vitals = NERMapper.mapToVitals("BP ek sau bees upar aathsath, hb das point paanch")
 * // vitals.bpSystolic == 120, vitals.bpDiastolic == 68, vitals.haemoglobin == 10.5
 * ```
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0006\u0010\u000b\u001a\u00020\u0005J \u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u0015\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0011J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0005J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\u0005H\u0002\u00a2\u0006\u0002\u0010\u0011J\u001d\u0010\u0018\u001a\u0004\u0018\u00010\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0002\u00a2\u0006\u0002\u0010\u001bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2 = {"Lcom/asha/copilot/ai/NERMapper;", "", "()V", "BP_SEPARATORS", "", "", "HINDI_NUMBERS", "", "", "extractBP", "Lkotlin/Pair;", "text", "extractBPFromHindi", "extractGestationalAge", "(Ljava/lang/String;)Ljava/lang/Integer;", "extractHaemoglobin", "", "(Ljava/lang/String;)Ljava/lang/Float;", "extractTemperature", "extractWeight", "mapToVitals", "Lcom/asha/copilot/ai/NERMapper$ExtractedVitals;", "transcript", "parseHindiDecimal", "parseHindiNumber", "words", "", "(Ljava/util/List;)Ljava/lang/Integer;", "ExtractedVitals", "app_debug"})
public final class NERMapper {
    
    /**
     * Comprehensive mapping of Hindi number words (transliterated) to their
     * integer values.
     *
     * Includes:
     * - Units: ek (1) … nau (9)
     * - Teens: gyarah (11) … unees (19)
     * - Tens: das (10), bees (20), tees (30), … nabbe (90)
     * - Hundred: sau (100)
     * - Special: sava (1.25×), dedh (1.5×), dhaai (2.5×)
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Map<java.lang.String, java.lang.Integer> HINDI_NUMBERS = null;
    
    /**
     * Words used as BP separators in Hindi / English.
     */
    @org.jetbrains.annotations.NotNull()
    private static final java.util.Set<java.lang.String> BP_SEPARATORS = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.ai.NERMapper INSTANCE = null;
    
    private NERMapper() {
        super();
    }
    
    /**
     * Extracts blood pressure (systolic / diastolic) from [text].
     *
     * Supported patterns:
     * - English numeric: `120/80`, `120 / 80`
     * - English words: `120 over 80`, `120 upon 80`, `120 by 80`
     * - Hindi: `ek sau bees upar assi` → 120 / 80
     *
     * @return Pair of (systolic, diastolic); either or both may be null.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> extractBP(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * Parses Hindi-transliterated BP like "ek sau bees upar assi" → (120, 80).
     */
    private final kotlin.Pair<java.lang.Integer, java.lang.Integer> extractBPFromHindi(java.lang.String text) {
        return null;
    }
    
    /**
     * Converts a list of Hindi number words into a single integer.
     *
     * Handles patterns like:
     * - `["ek", "sau", "bees"]` → 120  (1 × 100 + 20)
     * - `["assi"]` → 80
     * - `["das"]` → 10
     */
    private final java.lang.Integer parseHindiNumber(java.util.List<java.lang.String> words) {
        return null;
    }
    
    /**
     * Extracts haemoglobin value from [text].
     *
     * Supported patterns:
     * - English: `hb 10.5`, `haemoglobin 10.5`, `hemoglobin is 10.5 grams`
     * - Hindi: `khoon das point paanch` → 10.5
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float extractHaemoglobin(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * Extracts weight value from [text].
     *
     * Supported patterns:
     * - English: `weight 55 kg`, `55 kilos`, `weight is 55`
     * - Hindi: `wajan pachas kilo` → 50.0
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float extractWeight(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * Extracts gestational age in weeks from [text].
     *
     * Supported patterns:
     * - English: `32 weeks`, `gestational age 32`, `32 week pregnancy`
     * - Hindi: `battees hafte` → 32, `battees saptaah` → 32
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer extractGestationalAge(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * Extracts body temperature from [text].
     *
     * Supported patterns:
     * - English: `temp 101.2`, `temperature 99.5 F`, `fever 102`
     * - Hindi: `bukhar ek sau do` → 102.0
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float extractTemperature(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
        return null;
    }
    
    /**
     * Runs all extractors over [transcript] and returns a combined
     * [ExtractedVitals] result.
     *
     * @param transcript Free-text transcription (English or Hindi-transliterated).
     * @return [ExtractedVitals] with every field that could be parsed filled in.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.ai.NERMapper.ExtractedVitals mapToVitals(@org.jetbrains.annotations.NotNull()
    java.lang.String transcript) {
        return null;
    }
    
    /**
     * Parses a Hindi decimal like "das point paanch" → 10.5.
     *
     * Splits on the word "point" and converts each side.
     */
    private final java.lang.Float parseHindiDecimal(java.lang.String text) {
        return null;
    }
    
    /**
     * Extracted clinical vitals. Each field is nullable — `null` means the
     * value was not found in the input text.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011JV\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006#"}, d2 = {"Lcom/asha/copilot/ai/NERMapper$ExtractedVitals;", "", "bpSystolic", "", "bpDiastolic", "haemoglobin", "", "weight", "gestationalAge", "temperature", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Float;)V", "getBpDiastolic", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBpSystolic", "getGestationalAge", "getHaemoglobin", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTemperature", "getWeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/asha/copilot/ai/NERMapper$ExtractedVitals;", "equals", "", "other", "hashCode", "toString", "", "app_debug"})
    public static final class ExtractedVitals {
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer bpSystolic = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer bpDiastolic = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Float haemoglobin = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Float weight = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Integer gestationalAge = null;
        @org.jetbrains.annotations.Nullable()
        private final java.lang.Float temperature = null;
        
        public ExtractedVitals(@org.jetbrains.annotations.Nullable()
        java.lang.Integer bpSystolic, @org.jetbrains.annotations.Nullable()
        java.lang.Integer bpDiastolic, @org.jetbrains.annotations.Nullable()
        java.lang.Float haemoglobin, @org.jetbrains.annotations.Nullable()
        java.lang.Float weight, @org.jetbrains.annotations.Nullable()
        java.lang.Integer gestationalAge, @org.jetbrains.annotations.Nullable()
        java.lang.Float temperature) {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getBpSystolic() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getBpDiastolic() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float getHaemoglobin() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float getWeight() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer getGestationalAge() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float getTemperature() {
            return null;
        }
        
        public ExtractedVitals() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component1() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component2() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float component3() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float component4() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Integer component5() {
            return null;
        }
        
        @org.jetbrains.annotations.Nullable()
        public final java.lang.Float component6() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.NERMapper.ExtractedVitals copy(@org.jetbrains.annotations.Nullable()
        java.lang.Integer bpSystolic, @org.jetbrains.annotations.Nullable()
        java.lang.Integer bpDiastolic, @org.jetbrains.annotations.Nullable()
        java.lang.Float haemoglobin, @org.jetbrains.annotations.Nullable()
        java.lang.Float weight, @org.jetbrains.annotations.Nullable()
        java.lang.Integer gestationalAge, @org.jetbrains.annotations.Nullable()
        java.lang.Float temperature) {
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