package com.asha.copilot.data.sync;

/**
 * CRDT (Conflict-free Replicated Data Type) merge utilities.
 *
 * ASHA Copilot runs offline-first on multiple devices (ASHA worker phone,
 * supervisor tablet, PHC desktop). When connectivity returns, conflicting
 * edits are reconciled using **vector clocks**:
 *
 * 1. If one clock *dominates* the other → the dominating version wins.
 * 2. If clocks are *concurrent* → fall back to latest `updatedAt` timestamp
 *   (last-writer-wins tie-breaker).
 * 3. After merge the resulting vector clock is the element-wise max of both.
 *
 * All functions are pure — they return new instances and have no side-effects.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bJ.\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u0011\u001a\u00020\fJ<\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bH\u0002J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u001aJ\u001a\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u001c\u001a\u00020\fJ\u001a\u0010\u001d\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2 = {"Lcom/asha/copilot/data/sync/CRDTMerge;", "", "()V", "clockType", "Ljava/lang/reflect/Type;", "kotlin.jvm.PlatformType", "gson", "Lcom/google/gson/Gson;", "compareClocks", "Lcom/asha/copilot/data/sync/CRDTMerge$ClockRelation;", "a", "", "", "", "b", "incrementClock", "clock", "nodeId", "mergeClocksMax", "mergePatient", "Lcom/asha/copilot/data/entity/Patient;", "local", "remote", "mergeVisit", "Lcom/asha/copilot/data/entity/Visit;", "mergeVitals", "Lcom/asha/copilot/data/entity/VitalsRecord;", "parseVectorClock", "json", "serializeVectorClock", "ClockRelation", "app_debug"})
public final class CRDTMerge {
    @org.jetbrains.annotations.NotNull()
    private static final com.google.gson.Gson gson = null;
    private static final java.lang.reflect.Type clockType = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.data.sync.CRDTMerge INSTANCE = null;
    
    private CRDTMerge() {
        super();
    }
    
    /**
     * Deserialises a JSON object string into a vector clock map.
     *
     * @param json e.g. `{"node_a":3,"node_b":1}`
     * @return mutable map; empty map if [json] is blank or `{}`.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Long> parseVectorClock(@org.jetbrains.annotations.NotNull()
    java.lang.String json) {
        return null;
    }
    
    /**
     * Serialises a vector clock map to a compact JSON object string.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String serializeVectorClock(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Long> clock) {
        return null;
    }
    
    /**
     * Compares two vector clocks according to the partial ordering:
     *
     * - `A < B`  (BEFORE)  iff ∀ k: A[k] ≤ B[k] and ∃ k: A[k] < B[k]
     * - `A > B`  (AFTER)   iff ∀ k: A[k] ≥ B[k] and ∃ k: A[k] > B[k]
     * - otherwise CONCURRENT (or EQUAL if identical)
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.sync.CRDTMerge.ClockRelation compareClocks(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Long> a, @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Long> b) {
        return null;
    }
    
    /**
     * Increments the counter for [nodeId] in the given clock and returns a
     * new map (the original is not mutated).
     *
     * @param clock  current vector clock.
     * @param nodeId stable device/node identifier.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.lang.Long> incrementClock(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Long> clock, @org.jetbrains.annotations.NotNull()
    java.lang.String nodeId) {
        return null;
    }
    
    /**
     * Computes the element-wise maximum of two vector clocks.
     * This is the merged clock after conflict resolution.
     */
    private final java.util.Map<java.lang.String, java.lang.Long> mergeClocksMax(java.util.Map<java.lang.String, java.lang.Long> a, java.util.Map<java.lang.String, java.lang.Long> b) {
        return null;
    }
    
    /**
     * Merges a locally-held [Patient] with an incoming remote copy.
     *
     * Resolution rules:
     * 1. Remote clock dominates local  → take remote.
     * 2. Local clock dominates remote  → keep local.
     * 3. Concurrent / equal            → take the one with latest `updatedAt`.
     *
     * The resulting record always carries the merged (max) vector clock.
     *
     * @param local  the version currently in the local Room DB.
     * @param remote the version received from the sync server.
     * @return the winning [Patient] with the merged vector clock.
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.Patient mergePatient(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient local, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient remote) {
        return null;
    }
    
    /**
     * Merges a locally-held [Visit] with an incoming remote copy.
     * Same resolution semantics as [mergePatient].
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.Visit mergeVisit(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit local, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit remote) {
        return null;
    }
    
    /**
     * Merges a locally-held [VitalsRecord] with an incoming remote copy.
     * Same resolution semantics as [mergePatient].
     */
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.VitalsRecord mergeVitals(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord local, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord remote) {
        return null;
    }
    
    /**
     * Outcome of comparing two vector clocks.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/asha/copilot/data/sync/CRDTMerge$ClockRelation;", "", "(Ljava/lang/String;I)V", "BEFORE", "AFTER", "CONCURRENT", "EQUAL", "app_debug"})
    public static enum ClockRelation {
        /*public static final*/ BEFORE /* = new BEFORE() */,
        /*public static final*/ AFTER /* = new AFTER() */,
        /*public static final*/ CONCURRENT /* = new CONCURRENT() */,
        /*public static final*/ EQUAL /* = new EQUAL() */;
        
        ClockRelation() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public static kotlin.enums.EnumEntries<com.asha.copilot.data.sync.CRDTMerge.ClockRelation> getEntries() {
            return null;
        }
    }
}