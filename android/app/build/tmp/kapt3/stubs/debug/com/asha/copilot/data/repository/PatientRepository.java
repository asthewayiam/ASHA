package com.asha.copilot.data.repository;

/**
 * Repository for [Patient] CRUD operations.
 *
 * All public functions are **suspend** (one-shot) or return **Flow** (observable).
 * Every write is accompanied by a sync-queue insertion so changes propagate
 * when connectivity returns.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0016J\u001a\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010\u001a\u001a\u00020\fJ\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00120\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00190\u0018J\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00190\u0018J\u0016\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013J\u001a\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00190\u00182\u0006\u0010!\u001a\u00020\fJ\u0016\u0010\"\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#"}, d2 = {"Lcom/asha/copilot/data/repository/PatientRepository;", "", "patientDao", "Lcom/asha/copilot/data/dao/PatientDao;", "syncQueueDao", "Lcom/asha/copilot/data/dao/SyncQueueDao;", "gson", "Lcom/google/gson/Gson;", "(Lcom/asha/copilot/data/dao/PatientDao;Lcom/asha/copilot/data/dao/SyncQueueDao;Lcom/google/gson/Gson;)V", "addToSyncQueue", "", "entityType", "", "entityId", "jsonPayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "patient", "Lcom/asha/copilot/data/entity/Patient;", "(Lcom/asha/copilot/data/entity/Patient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByVillage", "Lkotlinx/coroutines/flow/Flow;", "", "village", "getUnsynced", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAll", "observeHighRisk", "save", "searchByName", "query", "update", "app_debug"})
public final class PatientRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.dao.PatientDao patientDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.dao.SyncQueueDao syncQueueDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    public PatientRepository(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.dao.PatientDao patientDao, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.dao.SyncQueueDao syncQueueDao, @org.jetbrains.annotations.NotNull()
    com.google.gson.Gson gson) {
        super();
    }
    
    /**
     * Observable list of all patients ordered by risk priority.
     * Suitable for binding to a RecyclerView via `collectAsState` / `collect`.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> observeAll() {
        return null;
    }
    
    /**
     * Fetches a single patient by UUID, or `null` if not found.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.Patient> $completion) {
        return null;
    }
    
    /**
     * Observable name-search results (SQLite LIKE).
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> searchByName(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    /**
     * Observable village-filtered list.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> getByVillage(@org.jetbrains.annotations.NotNull()
    java.lang.String village) {
        return null;
    }
    
    /**
     * Observable high-risk patient list.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> observeHighRisk() {
        return null;
    }
    
    /**
     * One-shot list of patients pending sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUnsynced(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Patient>> $completion) {
        return null;
    }
    
    /**
     * Inserts (or upserts) a patient into Room and enqueues a sync item.
     *
     * @param patient the entity to persist.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object save(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Updates an existing patient and enqueues a sync item.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Deletes a patient (cascades to visits/vitals via FK).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object addToSyncQueue(java.lang.String entityType, java.lang.String entityId, java.lang.String jsonPayload, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}