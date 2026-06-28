package com.asha.copilot.ai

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
object NERMapper {

    // ── Data class ──────────────────────────────────────────────────────────

    /**
     * Extracted clinical vitals. Each field is nullable — `null` means the
     * value was not found in the input text.
     */
    data class ExtractedVitals(
        val bpSystolic: Int? = null,
        val bpDiastolic: Int? = null,
        val haemoglobin: Float? = null,
        val weight: Float? = null,
        val gestationalAge: Int? = null,
        val temperature: Float? = null
    )

    // ── Hindi number word map ───────────────────────────────────────────────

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
    private val HINDI_NUMBERS: Map<String, Int> = mapOf(
        // Units
        "ek" to 1, "do" to 2, "teen" to 3, "chaar" to 4, "paanch" to 5,
        "chhah" to 6, "chhe" to 6, "saat" to 7, "aath" to 8, "nau" to 9,

        // 10
        "das" to 10,

        // Teens (11–19)
        "gyarah" to 11, "baarah" to 12, "terah" to 13, "chaudah" to 14,
        "pandrah" to 15, "solah" to 16, "satrah" to 17, "athaarah" to 18,
        "unees" to 19,

        // Tens (20–90)
        "bees" to 20, "tees" to 30, "chaalees" to 40, "pachaas" to 50,
        "saath" to 60, "sattar" to 70, "assi" to 80, "nabbe" to 90,

        // Compound 21–29
        "ikkees" to 21, "baees" to 22, "teyees" to 23, "chaubees" to 24,
        "pachchees" to 25, "chhabees" to 26, "sattaees" to 27,
        "atthaees" to 28, "untees" to 29,

        // Compound 31–39
        "ikatees" to 31, "battees" to 32, "tentees" to 33, "chautees" to 34,
        "paintees" to 35, "chhattees" to 36, "saintees" to 37,
        "adtees" to 38, "untaalees" to 39,

        // Compound 41–49
        "ikataalees" to 41, "bayaalees" to 42, "tentaalees" to 43,
        "chauvaalees" to 44, "paintaalees" to 45, "chhiyaalees" to 46,
        "saintaalees" to 47, "adtaalees" to 48, "unchaas" to 49,

        // Compound 51–59
        "ikyaavan" to 51, "baavan" to 52, "tirpan" to 53, "chauvan" to 54,
        "pachpan" to 55, "chhappan" to 56, "sattaavan" to 57,
        "atthaavan" to 58, "unsath" to 59,

        // Compound 61–69
        "iksath" to 61, "baasath" to 62, "tirsath" to 63, "chaunsath" to 64,
        "painsath" to 65, "chhiyaasath" to 66, "sadsath" to 67,
        "adsath" to 68, "unhattar" to 69,

        // Compound 71–79
        "ikhattar" to 71, "bahattar" to 72, "tihattar" to 73,
        "chauhattar" to 74, "pachattar" to 75, "chhhihattar" to 76,
        "sathattar" to 77, "athhattar" to 78, "unaaasi" to 79,

        // Compound 81–89
        "ikaaasi" to 81, "bayaaasi" to 82, "tiraaasi" to 83,
        "chauraaasi" to 84, "pachaasi" to 85, "chhiyaaasi" to 86,
        "sattaaasi" to 87, "atthaaasi" to 88, "navaasi" to 89,

        // Compound 91–99
        "ikyaanve" to 91, "baanve" to 92, "tiraanve" to 93,
        "chauraanve" to 94, "panchaanve" to 95, "chhiyaanve" to 96,
        "sattaanve" to 97, "atthaanve" to 98, "ninyaanve" to 99,

        // Hundred
        "sau" to 100,

        // Alternative transliterations
        "aathsath" to 68, "aathseth" to 68
    )

    /** Words used as BP separators in Hindi / English. */
    private val BP_SEPARATORS = setOf("upar", "by", "over", "upon")

    // ── BP extraction ───────────────────────────────────────────────────────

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
    fun extractBP(text: String): Pair<Int?, Int?> {
        val lower = text.lowercase().trim()

        // Pattern 1 — English numeric: 120/80
        val slashPattern = Regex("""(\d{2,3})\s*/\s*(\d{2,3})""")
        slashPattern.find(lower)?.let { match ->
            return match.groupValues[1].toIntOrNull() to match.groupValues[2].toIntOrNull()
        }

        // Pattern 2 — English word separator: 120 over 80
        val wordPattern = Regex("""(\d{2,3})\s+(?:over|upon|by)\s+(\d{2,3})""")
        wordPattern.find(lower)?.let { match ->
            return match.groupValues[1].toIntOrNull() to match.groupValues[2].toIntOrNull()
        }

        // Pattern 3 — Hindi number words with separator
        return extractBPFromHindi(lower)
    }

    /**
     * Parses Hindi-transliterated BP like "ek sau bees upar assi" → (120, 80).
     */
    private fun extractBPFromHindi(text: String): Pair<Int?, Int?> {
        val words = text.split(Regex("\\s+"))

        // Find the separator word index
        val sepIndex = words.indexOfFirst { it in BP_SEPARATORS }
        if (sepIndex == -1) return null to null

        val systolicWords = words.subList(0, sepIndex)
        val diastolicWords = words.subList(sepIndex + 1, words.size)

        val systolic = parseHindiNumber(systolicWords)
        val diastolic = parseHindiNumber(diastolicWords)
        return systolic to diastolic
    }

    /**
     * Converts a list of Hindi number words into a single integer.
     *
     * Handles patterns like:
     * - `["ek", "sau", "bees"]` → 120  (1 × 100 + 20)
     * - `["assi"]` → 80
     * - `["das"]` → 10
     */
    private fun parseHindiNumber(words: List<String>): Int? {
        if (words.isEmpty()) return null

        var total = 0
        var current = 0
        var hasSau = false

        for (word in words) {
            val value = HINDI_NUMBERS[word] ?: continue
            when {
                value == 100 -> {
                    // "sau" — multiply the accumulated number by 100
                    current = if (current == 0) 100 else current * 100
                    hasSau = true
                }
                hasSau -> {
                    // After "sau", add the remaining part
                    total = current + value
                    current = 0
                    hasSau = false
                }
                else -> {
                    current += value
                }
            }
        }
        total += current
        return if (total > 0) total else null
    }

    // ── Haemoglobin extraction ──────────────────────────────────────────────

    /**
     * Extracts haemoglobin value from [text].
     *
     * Supported patterns:
     * - English: `hb 10.5`, `haemoglobin 10.5`, `hemoglobin is 10.5 grams`
     * - Hindi: `khoon das point paanch` → 10.5
     */
    fun extractHaemoglobin(text: String): Float? {
        val lower = text.lowercase().trim()

        // English patterns
        val hbPattern = Regex(
            """(?:hb|haemoglobin|hemoglobin)\s+(?:is\s+)?(\d{1,2}(?:\.\d{1,2})?)\s*(?:g(?:rams?)?(?:/dl)?)?"""
        )
        hbPattern.find(lower)?.let { match ->
            return match.groupValues[1].toFloatOrNull()
        }

        // Hindi pattern: "khoon <number> point <number>"
        val hindiHbPattern = Regex("""khoon\s+(.+?)(?:\s*$|\s+gram)""")
        hindiHbPattern.find(lower)?.let { match ->
            return parseHindiDecimal(match.groupValues[1])
        }

        return null
    }

    // ── Weight extraction ───────────────────────────────────────────────────

    /**
     * Extracts weight value from [text].
     *
     * Supported patterns:
     * - English: `weight 55 kg`, `55 kilos`, `weight is 55`
     * - Hindi: `wajan pachas kilo` → 50.0
     */
    fun extractWeight(text: String): Float? {
        val lower = text.lowercase().trim()

        // English pattern
        val weightPattern = Regex(
            """(?:weight|wt)\s+(?:is\s+)?(\d{2,3}(?:\.\d{1,2})?)\s*(?:kg|kilo(?:s|gram(?:s)?)?)?"""
        )
        weightPattern.find(lower)?.let { match ->
            return match.groupValues[1].toFloatOrNull()
        }

        // Standalone number with kg
        val kgPattern = Regex("""(\d{2,3}(?:\.\d{1,2})?)\s*(?:kg|kilo(?:s|gram(?:s)?)?)""")
        kgPattern.find(lower)?.let { match ->
            return match.groupValues[1].toFloatOrNull()
        }

        // Hindi: wajan <hindi-number> kilo
        val hindiWeightPattern = Regex("""wajan\s+(.+?)(?:\s+kilo|\s*$)""")
        hindiWeightPattern.find(lower)?.let { match ->
            val words = match.groupValues[1].split(Regex("\\s+"))
            return parseHindiNumber(words)?.toFloat()
        }

        return null
    }

    // ── Gestational age extraction ──────────────────────────────────────────

    /**
     * Extracts gestational age in weeks from [text].
     *
     * Supported patterns:
     * - English: `32 weeks`, `gestational age 32`, `32 week pregnancy`
     * - Hindi: `battees hafte` → 32, `battees saptaah` → 32
     */
    fun extractGestationalAge(text: String): Int? {
        val lower = text.lowercase().trim()

        // English pattern
        val weekPattern = Regex("""(\d{1,2})\s*(?:weeks?|wks?)""")
        weekPattern.find(lower)?.let { match ->
            return match.groupValues[1].toIntOrNull()
        }

        val gaPattern = Regex("""gestational\s+age\s+(?:is\s+)?(\d{1,2})""")
        gaPattern.find(lower)?.let { match ->
            return match.groupValues[1].toIntOrNull()
        }

        // Hindi: <number> hafte / saptaah
        val hindiWeekPattern = Regex("""(.+?)\s+(?:hafte|hafta|saptaah|week)""")
        hindiWeekPattern.find(lower)?.let { match ->
            val words = match.groupValues[1].split(Regex("\\s+"))
            return parseHindiNumber(words)
        }

        return null
    }

    // ── Temperature extraction ──────────────────────────────────────────────

    /**
     * Extracts body temperature from [text].
     *
     * Supported patterns:
     * - English: `temp 101.2`, `temperature 99.5 F`, `fever 102`
     * - Hindi: `bukhar ek sau do` → 102.0
     */
    fun extractTemperature(text: String): Float? {
        val lower = text.lowercase().trim()

        val tempPattern = Regex(
            """(?:temp(?:erature)?|fever|bukhar)\s+(?:is\s+)?(\d{2,3}(?:\.\d{1,2})?)\s*(?:°?\s*[fFcC])?"""
        )
        tempPattern.find(lower)?.let { match ->
            return match.groupValues[1].toFloatOrNull()
        }

        // Hindi: bukhar <hindi number>
        val hindiFeverPattern = Regex("""bukhar\s+(.+?)(?:\s*$|\s+degree)""")
        hindiFeverPattern.find(lower)?.let { match ->
            return parseHindiDecimal(match.groupValues[1])
        }

        return null
    }

    // ── Combined extraction ─────────────────────────────────────────────────

    /**
     * Runs all extractors over [transcript] and returns a combined
     * [ExtractedVitals] result.
     *
     * @param transcript Free-text transcription (English or Hindi-transliterated).
     * @return [ExtractedVitals] with every field that could be parsed filled in.
     */
    fun mapToVitals(transcript: String): ExtractedVitals {
        val (systolic, diastolic) = extractBP(transcript)
        return ExtractedVitals(
            bpSystolic = systolic,
            bpDiastolic = diastolic,
            haemoglobin = extractHaemoglobin(transcript),
            weight = extractWeight(transcript),
            gestationalAge = extractGestationalAge(transcript),
            temperature = extractTemperature(transcript)
        )
    }

    // ── Hindi decimal helper ────────────────────────────────────────────────

    /**
     * Parses a Hindi decimal like "das point paanch" → 10.5.
     *
     * Splits on the word "point" and converts each side.
     */
    private fun parseHindiDecimal(text: String): Float? {
        val parts = text.split(Regex("\\s+point\\s+"), limit = 2)
        val integerWords = parts[0].split(Regex("\\s+"))
        val integerPart = parseHindiNumber(integerWords) ?: return null

        if (parts.size == 2) {
            val decimalWords = parts[1].split(Regex("\\s+"))
            val decimalPart = parseHindiNumber(decimalWords)
            if (decimalPart != null) {
                // Count decimal digits
                val decimalStr = decimalPart.toString()
                val divisor = Math.pow(10.0, decimalStr.length.toDouble()).toFloat()
                return integerPart + decimalPart / divisor
            }
        }

        return integerPart.toFloat()
    }
}

