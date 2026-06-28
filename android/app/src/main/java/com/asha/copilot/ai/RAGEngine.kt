package com.asha.copilot.ai

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.tensorflow.lite.Interpreter
import java.io.File
import java.io.FileOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel
import java.io.FileInputStream
import kotlin.math.sqrt

// TODO: Add ONNX Runtime dependency — ai.onnxruntime:onnxruntime-android:<version>
// import ai.onnxruntime.OnnxTensor
// import ai.onnxruntime.OrtEnvironment
// import ai.onnxruntime.OrtSession

/**
 * RAGEngine — Retrieval-Augmented Generation engine for ASHA Copilot.
 *
 * Provides a full RAG pipeline:
 * 1. Embed the user query using paraphrase-multilingual-MiniLM-L12-v2 (ONNX).
 * 2. Search a FAISS index for the top-K most relevant protocol chunks.
 * 3. Build a grounded prompt from retrieved chunks.
 * 4. Generate a concise answer using Gemma 2B 4-bit (TFLite).
 *
 * On first launch the FAISS index and chunks JSON are copied from assets to
 * internal storage so they can be memory-mapped by native code.
 */
object RAGEngine {

    // ── Data classes ────────────────────────────────────────────────────────

    /**
     * A single chunk from the NRHM protocol corpus.
     *
     * @property chunkId   Unique identifier for this chunk.
     * @property sourceFile Original PDF / document filename.
     * @property pageNum   Page number within [sourceFile].
     * @property sectionHeader Human-readable section heading.
     * @property text      The raw text content of the chunk.
     */
    data class ChunkEntry(
        val chunkId: String,
        val sourceFile: String,
        val pageNum: Int,
        val sectionHeader: String,
        val text: String
    )

    /**
     * A source reference attached to an answer.
     */
    data class Source(
        val documentName: String,
        val pageNumber: Int,
        val sectionHeader: String
    )

    /**
     * Complete response from the RAG pipeline.
     *
     * @property answer     Generated answer text.
     * @property sources    List of protocol sources backing the answer.
     * @property confidence Cosine-similarity score of the best-matching chunk.
     */
    data class RAGResponse(
        val answer: String,
        val sources: List<Source>,
        val confidence: Float
    )

    // ── Constants ───────────────────────────────────────────────────────────

    private const val FAISS_INDEX_ASSET = "nrhm_index.faiss"
    private const val CHUNKS_JSON_ASSET = "chunks.json"
    private const val COSINE_THRESHOLD = 0.45f
    private const val EMBEDDING_DIM = 384 // MiniLM-L12-v2 output dimension
    private const val FALLBACK_ANSWER =
        "इस प्रश्न का उत्तर उपलब्ध प्रोटोकॉल में नहीं मिला। कृपया अपने सुपरवाइज़र से संपर्क करें। " +
        "(The answer was not found in the available protocols. Please consult your supervisor.)"

    // ── Lazy model / data holders ───────────────────────────────────────────

    private lateinit var appContext: Context
    private var chunks: List<ChunkEntry> = emptyList()

    // TODO: Replace with actual FAISS JNI wrapper instance once native lib is integrated.
    // private var faissIndex: FaissIndex? = null

    /**
     * Lazy-loaded TFLite interpreter for Gemma 2B 4-bit.
     * Throws [ModelNotLoadedException] if the model file is absent.
     */
    private val gemmaInterpreter: Interpreter by lazy {
        // TODO: Model path — place gemma-2b-it-q4.tflite in filesDir/models/
        val modelFile = File(appContext.filesDir, "models/gemma-2b-it-q4.tflite")
        if (!modelFile.exists()) {
            throw ModelNotLoadedException(
                "Gemma 2B model not found at ${modelFile.absolutePath}. " +
                "Download gemma-2b-it-q4.tflite and place it in Android internal storage under models/."
            )
        }
        val options = Interpreter.Options().apply {
            setNumThreads(4)
        }
        Interpreter(loadMappedFile(modelFile), options)
    }

    // TODO: Uncomment when ONNX Runtime dependency is added.
    // private val ortEnvironment: OrtEnvironment by lazy { OrtEnvironment.getEnvironment() }
    // private val embeddingSession: OrtSession by lazy {
    //     val modelFile = File(appContext.filesDir, "models/minilm-l12-v2.onnx")
    //     if (!modelFile.exists()) {
    //         throw ModelNotLoadedException(
    //             "MiniLM embedding model not found at ${modelFile.absolutePath}. " +
    //             "Download minilm-l12-v2.onnx and place it in Android internal storage under models/."
    //         )
    //     }
    //     ortEnvironment.createSession(modelFile.absolutePath)
    // }

    // ── Initialisation ──────────────────────────────────────────────────────

    /**
     * Initialise the RAG engine. Must be called once (e.g. in Application.onCreate).
     *
     * On the very first launch this copies the FAISS index and chunks.json from
     * the APK assets into internal storage so they can be memory-mapped.
     *
     * @param context Application context.
     */
    suspend fun init(context: Context) = withContext(Dispatchers.IO) {
        appContext = context.applicationContext
        copyAssetIfNeeded(FAISS_INDEX_ASSET)
        copyAssetIfNeeded(CHUNKS_JSON_ASSET)
        loadChunks()
        loadIndex()
    }

    // ── Asset copy ──────────────────────────────────────────────────────────

    /**
     * Copies [assetName] from APK assets to [Context.getFilesDir] if it does
     * not already exist there.
     */
    private fun copyAssetIfNeeded(assetName: String) {
        val dest = File(appContext.filesDir, assetName)
        if (dest.exists()) return
        appContext.assets.open(assetName).use { input ->
            FileOutputStream(dest).use { output ->
                input.copyTo(output)
            }
        }
    }

    // ── Index loading ───────────────────────────────────────────────────────

    /**
     * Loads the FAISS index from internal storage via JNI.
     *
     * TODO: Integrate a FAISS JNI wrapper (e.g. faiss-mobile) and call
     *       `FaissIndex.read(indexPath)` here.
     */
    private fun loadIndex() {
        val indexFile = File(appContext.filesDir, FAISS_INDEX_ASSET)
        if (!indexFile.exists()) {
            throw ModelNotLoadedException(
                "FAISS index not found at ${indexFile.absolutePath}. " +
                "Ensure nrhm_index.faiss is bundled in assets/."
            )
        }
        // TODO: Initialise FAISS JNI and load the index:
        // faissIndex = FaissIndex.read(indexFile.absolutePath)
    }

    // ── Chunks loading ──────────────────────────────────────────────────────

    /**
     * Parses `chunks.json` from internal storage into [ChunkEntry] list.
     *
     * Expected JSON structure:
     * ```json
     * [
     *   {
     *     "chunkId": "c001",
     *     "sourceFile": "nrhm_module_6.pdf",
     *     "pageNum": 12,
     *     "sectionHeader": "ANC Registration",
     *     "text": "..."
     *   }
     * ]
     * ```
     */
    private fun loadChunks() {
        val file = File(appContext.filesDir, CHUNKS_JSON_ASSET)
        if (!file.exists()) {
            throw ModelNotLoadedException(
                "Chunks file not found at ${file.absolutePath}. " +
                "Ensure chunks.json is bundled in assets/."
            )
        }
        val jsonString = file.readText(Charsets.UTF_8)
        val jsonArray = JSONArray(jsonString)
        val result = mutableListOf<ChunkEntry>()
        for (i in 0 until jsonArray.length()) {
            val obj = jsonArray.getJSONObject(i)
            result.add(
                ChunkEntry(
                    chunkId = obj.getString("chunkId"),
                    sourceFile = obj.getString("sourceFile"),
                    pageNum = obj.getInt("pageNum"),
                    sectionHeader = obj.getString("sectionHeader"),
                    text = obj.getString("text")
                )
            )
        }
        chunks = result
    }

    // ── Embedding ───────────────────────────────────────────────────────────

    /**
     * Embeds [query] into a 384-dim float vector using
     * paraphrase-multilingual-MiniLM-L12-v2 via ONNX Runtime.
     *
     * @return L2-normalised embedding as [FloatArray].
     */
    suspend fun embedQuery(query: String): FloatArray = withContext(Dispatchers.Default) {
        // TODO: Replace placeholder tokenisation with a proper WordPiece tokenizer
        //       (e.g. load vocab.txt and perform BPE / WordPiece segmentation).
        val tokens = tokenize(query)

        // TODO: Uncomment when ONNX Runtime is integrated:
        // val inputIds = LongArray(tokens.size) { tokens[it].toLong() }
        // val attentionMask = LongArray(tokens.size) { 1L }
        // val tokenTypeIds = LongArray(tokens.size) { 0L }
        //
        // val inputIdsTensor = OnnxTensor.createTensor(
        //     ortEnvironment,
        //     arrayOf(inputIds),
        //     longArrayOf(1, inputIds.size.toLong())
        // )
        // val attentionMaskTensor = OnnxTensor.createTensor(
        //     ortEnvironment,
        //     arrayOf(attentionMask),
        //     longArrayOf(1, attentionMask.size.toLong())
        // )
        // val tokenTypeIdsTensor = OnnxTensor.createTensor(
        //     ortEnvironment,
        //     arrayOf(tokenTypeIds),
        //     longArrayOf(1, tokenTypeIds.size.toLong())
        // )
        //
        // val inputs = mapOf(
        //     "input_ids" to inputIdsTensor,
        //     "attention_mask" to attentionMaskTensor,
        //     "token_type_ids" to tokenTypeIdsTensor
        // )
        //
        // val results = embeddingSession.run(inputs)
        // val output = (results[0].value as Array<Array<FloatArray>>)[0]
        //
        // // Mean-pool over token dimension
        // val pooled = FloatArray(EMBEDDING_DIM)
        // for (token in output) {
        //     for (d in pooled.indices) pooled[d] += token[d]
        // }
        // for (d in pooled.indices) pooled[d] /= output.size.toFloat()
        //
        // l2Normalise(pooled)

        // Placeholder — returns a zero vector until model is wired up.
        val placeholder = FloatArray(EMBEDDING_DIM)
        l2Normalise(placeholder)
    }

    /**
     * Basic whitespace tokeniser placeholder.
     *
     * TODO: Implement proper WordPiece tokenisation using vocab.txt from
     *       paraphrase-multilingual-MiniLM-L12-v2.
     */
    private fun tokenize(text: String): List<Int> {
        // CLS = 101, SEP = 102, UNK = 100 (BERT convention)
        val tokens = mutableListOf(101) // [CLS]
        text.lowercase().split(Regex("\\s+")).forEach { word ->
            // TODO: Map each sub-word to its vocab ID; using UNK for now.
            tokens.add(100) // [UNK]
        }
        tokens.add(102) // [SEP]
        return tokens
    }

    /** L2-normalises [vector] in-place and returns it. */
    private fun l2Normalise(vector: FloatArray): FloatArray {
        var sumSq = 0f
        for (v in vector) sumSq += v * v
        val norm = sqrt(sumSq.toDouble()).toFloat()
        if (norm > 0f) {
            for (i in vector.indices) vector[i] /= norm
        }
        return vector
    }

    // ── FAISS search ────────────────────────────────────────────────────────

    /**
     * Searches the FAISS index for the [topK] chunks most similar to
     * [queryEmbedding]. Results with cosine score below [COSINE_THRESHOLD]
     * are filtered out.
     *
     * @return Matching [ChunkEntry] list ordered by descending similarity.
     */
    suspend fun searchChunks(
        queryEmbedding: FloatArray,
        topK: Int = 5
    ): List<ChunkEntry> = withContext(Dispatchers.Default) {
        // TODO: Replace with actual FAISS inner-product search:
        // val (scores, ids) = faissIndex!!.search(queryEmbedding, topK)
        // return@withContext ids.zip(scores)
        //     .filter { (_, score) -> score > COSINE_THRESHOLD }
        //     .sortedByDescending { (_, score) -> score }
        //     .mapNotNull { (id, _) -> chunks.getOrNull(id.toInt()) }

        // Placeholder: return empty list until FAISS JNI is integrated.
        emptyList()
    }

    // ── Prompt construction ─────────────────────────────────────────────────

    /**
     * Builds a grounded LLM prompt from retrieved [chunks] and the user
     * [query], instructing the model to answer in [language].
     */
    fun buildPrompt(
        query: String,
        chunks: List<ChunkEntry>,
        language: String = "Hindi"
    ): String {
        val excerpts = chunks.joinToString("\n---\n") { chunk ->
            "[${chunk.sourceFile}, p.${chunk.pageNum} — ${chunk.sectionHeader}]\n${chunk.text}"
        }
        return """
            |You are a health assistant for ASHA workers. Answer ONLY from the protocol excerpts below.
            |If the answer is not in the excerpts, say 'Please consult your supervisor.'
            |Answer in $language. Keep to 2-3 sentences. State the action clearly.
            |
            |Protocol excerpts:
            |$excerpts
            |
            |Question: $query
            |Answer:
        """.trimMargin()
    }

    // ── Answer generation ───────────────────────────────────────────────────

    /**
     * Generates an answer from the given [prompt] using Gemma 2B 4-bit
     * via TFLite.
     *
     * Temperature is set to 0.1 for deterministic, protocol-grounded output.
     * Maximum output length is capped at 300 tokens.
     *
     * @return The generated answer string.
     */
    suspend fun generateAnswer(prompt: String): String = withContext(Dispatchers.Default) {
        // Use MockGemmaRunner for demo purposes to avoid 1.35 GB model download
        MockGemmaRunner.generateAnswer(prompt)
    }

    // ── Full RAG pipeline ───────────────────────────────────────────────────

    /**
     * End-to-end RAG query.
     *
     * 1. Embeds [userQuery].
     * 2. Retrieves top-K chunks via FAISS.
     * 3. If no chunk exceeds the cosine threshold, returns a fallback.
     * 4. Otherwise builds a grounded prompt and generates an answer with Gemma.
     *
     * @param userQuery  Natural-language question from the ASHA worker.
     * @param language   Target answer language (default "Hindi").
     * @return [RAGResponse] containing the answer, sources, and confidence.
     */
    suspend fun query(userQuery: String, language: String = "Hindi"): RAGResponse =
        withContext(Dispatchers.IO) {
            val embedding = embedQuery(userQuery)
            val relevantChunks = searchChunks(embedding)

            if (relevantChunks.isEmpty()) {
                return@withContext RAGResponse(
                    answer = FALLBACK_ANSWER,
                    sources = emptyList(),
                    confidence = 0f
                )
            }

            val prompt = buildPrompt(userQuery, relevantChunks, language)
            val answer = generateAnswer(prompt)

            val sources = relevantChunks.map { chunk ->
                Source(
                    documentName = chunk.sourceFile,
                    pageNumber = chunk.pageNum,
                    sectionHeader = chunk.sectionHeader
                )
            }

            // Confidence = score of best-matching chunk (placeholder 0.0 until FAISS live).
            // TODO: Propagate actual cosine score from FAISS search.
            val confidence = 0f

            RAGResponse(
                answer = answer,
                sources = sources,
                confidence = confidence
            )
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

