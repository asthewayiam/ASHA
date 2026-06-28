package com.asha.copilot.ai;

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
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003567B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J&\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0018\u001a\u00020\u0004J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020\u001dH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010\'\u001a\u00020\u001aH\u0002J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J \u0010\u0017\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00042\b\b\u0002\u0010\u0018\u001a\u00020\u0004H\u0086@\u00a2\u0006\u0002\u0010.J&\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u00100\u001a\u00020\u001d2\b\b\u0002\u00101\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u00102J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u00104\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\u00a8\u00068"}, d2 = {"Lcom/asha/copilot/ai/RAGEngine;", "", "()V", "CHUNKS_JSON_ASSET", "", "COSINE_THRESHOLD", "", "EMBEDDING_DIM", "", "FAISS_INDEX_ASSET", "FALLBACK_ANSWER", "appContext", "Landroid/content/Context;", "chunks", "", "Lcom/asha/copilot/ai/RAGEngine$ChunkEntry;", "gemmaInterpreter", "Lorg/tensorflow/lite/Interpreter;", "getGemmaInterpreter", "()Lorg/tensorflow/lite/Interpreter;", "gemmaInterpreter$delegate", "Lkotlin/Lazy;", "buildPrompt", "query", "language", "copyAssetIfNeeded", "", "assetName", "embedQuery", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateAnswer", "prompt", "init", "context", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l2Normalise", "vector", "loadChunks", "loadIndex", "loadMappedFile", "Ljava/nio/MappedByteBuffer;", "file", "Ljava/io/File;", "Lcom/asha/copilot/ai/RAGEngine$RAGResponse;", "userQuery", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchChunks", "queryEmbedding", "topK", "([FILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tokenize", "text", "ChunkEntry", "RAGResponse", "Source", "app_debug"})
public final class RAGEngine {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FAISS_INDEX_ASSET = "nrhm_index.faiss";
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String CHUNKS_JSON_ASSET = "chunks.json";
    private static final float COSINE_THRESHOLD = 0.45F;
    private static final int EMBEDDING_DIM = 384;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String FALLBACK_ANSWER = "\u0907\u0938 \u092a\u094d\u0930\u0936\u094d\u0928 \u0915\u093e \u0909\u0924\u094d\u0924\u0930 \u0909\u092a\u0932\u092c\u094d\u0927 \u092a\u094d\u0930\u094b\u091f\u094b\u0915\u0949\u0932 \u092e\u0947\u0902 \u0928\u0939\u0940\u0902 \u092e\u093f\u0932\u093e\u0964 \u0915\u0943\u092a\u092f\u093e \u0905\u092a\u0928\u0947 \u0938\u0941\u092a\u0930\u0935\u093e\u0907\u091c\u093c\u0930 \u0938\u0947 \u0938\u0902\u092a\u0930\u094d\u0915 \u0915\u0930\u0947\u0902\u0964 (The answer was not found in the available protocols. Please consult your supervisor.)";
    private static android.content.Context appContext;
    @org.jetbrains.annotations.NotNull()
    private static java.util.List<com.asha.copilot.ai.RAGEngine.ChunkEntry> chunks;
    
    /**
     * Lazy-loaded TFLite interpreter for Gemma 2B 4-bit.
     * Throws [ModelNotLoadedException] if the model file is absent.
     */
    @org.jetbrains.annotations.NotNull()
    private static final kotlin.Lazy gemmaInterpreter$delegate = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.ai.RAGEngine INSTANCE = null;
    
    private RAGEngine() {
        super();
    }
    
    /**
     * Lazy-loaded TFLite interpreter for Gemma 2B 4-bit.
     * Throws [ModelNotLoadedException] if the model file is absent.
     */
    private final org.tensorflow.lite.Interpreter getGemmaInterpreter() {
        return null;
    }
    
    /**
     * Initialise the RAG engine. Must be called once (e.g. in Application.onCreate).
     *
     * On the very first launch this copies the FAISS index and chunks.json from
     * the APK assets into internal storage so they can be memory-mapped.
     *
     * @param context Application context.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object init(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Copies [assetName] from APK assets to [Context.getFilesDir] if it does
     * not already exist there.
     */
    private final void copyAssetIfNeeded(java.lang.String assetName) {
    }
    
    /**
     * Loads the FAISS index from internal storage via JNI.
     *
     * TODO: Integrate a FAISS JNI wrapper (e.g. faiss-mobile) and call
     *      `FaissIndex.read(indexPath)` here.
     */
    private final void loadIndex() {
    }
    
    /**
     * Parses `chunks.json` from internal storage into [ChunkEntry] list.
     *
     * Expected JSON structure:
     * ```json
     * [
     *  {
     *    "chunkId": "c001",
     *    "sourceFile": "nrhm_module_6.pdf",
     *    "pageNum": 12,
     *    "sectionHeader": "ANC Registration",
     *    "text": "..."
     *  }
     * ]
     * ```
     */
    private final void loadChunks() {
    }
    
    /**
     * Embeds [query] into a 384-dim float vector using
     * paraphrase-multilingual-MiniLM-L12-v2 via ONNX Runtime.
     *
     * @return L2-normalised embedding as [FloatArray].
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object embedQuery(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super float[]> $completion) {
        return null;
    }
    
    /**
     * Basic whitespace tokeniser placeholder.
     *
     * TODO: Implement proper WordPiece tokenisation using vocab.txt from
     *      paraphrase-multilingual-MiniLM-L12-v2.
     */
    private final java.util.List<java.lang.Integer> tokenize(java.lang.String text) {
        return null;
    }
    
    /**
     * L2-normalises [vector] in-place and returns it.
     */
    private final float[] l2Normalise(float[] vector) {
        return null;
    }
    
    /**
     * Searches the FAISS index for the [topK] chunks most similar to
     * [queryEmbedding]. Results with cosine score below [COSINE_THRESHOLD]
     * are filtered out.
     *
     * @return Matching [ChunkEntry] list ordered by descending similarity.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object searchChunks(@org.jetbrains.annotations.NotNull()
    float[] queryEmbedding, int topK, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.ai.RAGEngine.ChunkEntry>> $completion) {
        return null;
    }
    
    /**
     * Builds a grounded LLM prompt from retrieved [chunks] and the user
     * [query], instructing the model to answer in [language].
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String buildPrompt(@org.jetbrains.annotations.NotNull()
    java.lang.String query, @org.jetbrains.annotations.NotNull()
    java.util.List<com.asha.copilot.ai.RAGEngine.ChunkEntry> chunks, @org.jetbrains.annotations.NotNull()
    java.lang.String language) {
        return null;
    }
    
    /**
     * Generates an answer from the given [prompt] using Gemma 2B 4-bit
     * via TFLite.
     *
     * Temperature is set to 0.1 for deterministic, protocol-grounded output.
     * Maximum output length is capped at 300 tokens.
     *
     * @return The generated answer string.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateAnswer(@org.jetbrains.annotations.NotNull()
    java.lang.String prompt, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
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
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object query(@org.jetbrains.annotations.NotNull()
    java.lang.String userQuery, @org.jetbrains.annotations.NotNull()
    java.lang.String language, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.ai.RAGEngine.RAGResponse> $completion) {
        return null;
    }
    
    /**
     * Memory-maps a model file for efficient TFLite loading.
     */
    private final java.nio.MappedByteBuffer loadMappedFile(java.io.File file) {
        return null;
    }
    
    /**
     * A single chunk from the NRHM protocol corpus.
     *
     * @property chunkId   Unique identifier for this chunk.
     * @property sourceFile Original PDF / document filename.
     * @property pageNum   Page number within [sourceFile].
     * @property sectionHeader Human-readable section heading.
     * @property text      The raw text content of the chunk.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u0006H\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006\u001c"}, d2 = {"Lcom/asha/copilot/ai/RAGEngine$ChunkEntry;", "", "chunkId", "", "sourceFile", "pageNum", "", "sectionHeader", "text", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getChunkId", "()Ljava/lang/String;", "getPageNum", "()I", "getSectionHeader", "getSourceFile", "getText", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class ChunkEntry {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String chunkId = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sourceFile = null;
        private final int pageNum = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sectionHeader = null;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String text = null;
        
        public ChunkEntry(@org.jetbrains.annotations.NotNull()
        java.lang.String chunkId, @org.jetbrains.annotations.NotNull()
        java.lang.String sourceFile, int pageNum, @org.jetbrains.annotations.NotNull()
        java.lang.String sectionHeader, @org.jetbrains.annotations.NotNull()
        java.lang.String text) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getChunkId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSourceFile() {
            return null;
        }
        
        public final int getPageNum() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSectionHeader() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getText() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component2() {
            return null;
        }
        
        public final int component3() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component4() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component5() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RAGEngine.ChunkEntry copy(@org.jetbrains.annotations.NotNull()
        java.lang.String chunkId, @org.jetbrains.annotations.NotNull()
        java.lang.String sourceFile, int pageNum, @org.jetbrains.annotations.NotNull()
        java.lang.String sectionHeader, @org.jetbrains.annotations.NotNull()
        java.lang.String text) {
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
     * Complete response from the RAG pipeline.
     *
     * @property answer     Generated answer text.
     * @property sources    List of protocol sources backing the answer.
     * @property confidence Cosine-similarity score of the best-matching chunk.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\bH\u00c6\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001a"}, d2 = {"Lcom/asha/copilot/ai/RAGEngine$RAGResponse;", "", "answer", "", "sources", "", "Lcom/asha/copilot/ai/RAGEngine$Source;", "confidence", "", "(Ljava/lang/String;Ljava/util/List;F)V", "getAnswer", "()Ljava/lang/String;", "getConfidence", "()F", "getSources", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"})
    public static final class RAGResponse {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String answer = null;
        @org.jetbrains.annotations.NotNull()
        private final java.util.List<com.asha.copilot.ai.RAGEngine.Source> sources = null;
        private final float confidence = 0.0F;
        
        public RAGResponse(@org.jetbrains.annotations.NotNull()
        java.lang.String answer, @org.jetbrains.annotations.NotNull()
        java.util.List<com.asha.copilot.ai.RAGEngine.Source> sources, float confidence) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getAnswer() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.util.List<com.asha.copilot.ai.RAGEngine.Source> getSources() {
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
        public final java.util.List<com.asha.copilot.ai.RAGEngine.Source> component2() {
            return null;
        }
        
        public final float component3() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RAGEngine.RAGResponse copy(@org.jetbrains.annotations.NotNull()
        java.lang.String answer, @org.jetbrains.annotations.NotNull()
        java.util.List<com.asha.copilot.ai.RAGEngine.Source> sources, float confidence) {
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
     * A source reference attached to an answer.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0016"}, d2 = {"Lcom/asha/copilot/ai/RAGEngine$Source;", "", "documentName", "", "pageNumber", "", "sectionHeader", "(Ljava/lang/String;ILjava/lang/String;)V", "getDocumentName", "()Ljava/lang/String;", "getPageNumber", "()I", "getSectionHeader", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
    public static final class Source {
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String documentName = null;
        private final int pageNumber = 0;
        @org.jetbrains.annotations.NotNull()
        private final java.lang.String sectionHeader = null;
        
        public Source(@org.jetbrains.annotations.NotNull()
        java.lang.String documentName, int pageNumber, @org.jetbrains.annotations.NotNull()
        java.lang.String sectionHeader) {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getDocumentName() {
            return null;
        }
        
        public final int getPageNumber() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String getSectionHeader() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component1() {
            return null;
        }
        
        public final int component2() {
            return 0;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String component3() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.ai.RAGEngine.Source copy(@org.jetbrains.annotations.NotNull()
        java.lang.String documentName, int pageNumber, @org.jetbrains.annotations.NotNull()
        java.lang.String sectionHeader) {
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