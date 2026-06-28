package com.asha.copilot.data.repository;

/**
 * Repository for [Visit] and [VitalsRecord] CRUD operations.
 *
 * Visits and vitals are tightly coupled (1:1 relationship enforced by FK),
 * so they share a single repository to keep transaction boundaries clear.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bH\u0086@\u00a2\u0006\u0002\u0010 J\u0018\u0010!\u001a\u0004\u0018\u00010\u00172\u0006\u0010\"\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001b0$2\u0006\u0010\u0018\u001a\u00020\u000eJ\u0016\u0010%\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010&\u001a\u00020\f2\u0006\u0010\'\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010*\u001a\u00020\f2\u0006\u0010\'\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010(R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006+"}, d2 = {"Lcom/asha/copilot/data/repository/VisitRepository;", "", "visitDao", "Lcom/asha/copilot/data/dao/VisitDao;", "vitalsDao", "Lcom/asha/copilot/data/dao/VitalsDao;", "syncQueueDao", "Lcom/asha/copilot/data/dao/SyncQueueDao;", "gson", "Lcom/google/gson/Gson;", "(Lcom/asha/copilot/data/dao/VisitDao;Lcom/asha/copilot/data/dao/VitalsDao;Lcom/asha/copilot/data/dao/SyncQueueDao;Lcom/google/gson/Gson;)V", "addToSyncQueue", "", "entityType", "", "entityId", "jsonPayload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteVisit", "visit", "Lcom/asha/copilot/data/entity/Visit;", "(Lcom/asha/copilot/data/entity/Visit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLatestVitalsForPatient", "Lcom/asha/copilot/data/entity/VitalsRecord;", "patientId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentVisits", "", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnsyncedVisits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVitalsForVisit", "visitId", "observeVisitsForPatient", "Lkotlinx/coroutines/flow/Flow;", "saveVisit", "saveVitals", "vitals", "(Lcom/asha/copilot/data/entity/VitalsRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateVisit", "updateVitals", "app_debug"})
public final class VisitRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.dao.VisitDao visitDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.dao.VitalsDao vitalsDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.dao.SyncQueueDao syncQueueDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    
    public VisitRepository(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.dao.VisitDao visitDao, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.dao.VitalsDao vitalsDao, @org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.dao.SyncQueueDao syncQueueDao, @org.jetbrains.annotations.NotNull()
    com.google.gson.Gson gson) {
        super();
    }
    
    /**
     * Observable list of visits for a patient, newest first.
     */
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Visit>> observeVisitsForPatient(@org.jetbrains.annotations.NotNull()
    java.lang.String patientId) {
        return null;
    }
    
    /**
     * One-shot fetch of the N most recent visits globally.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getRecentVisits(int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Visit>> $completion) {
        return null;
    }
    
    /**
     * One-shot list of visits pending sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getUnsyncedVisits(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Visit>> $completion) {
        return null;
    }
    
    /**
     * Saves a visit and enqueues it for sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveVisit(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Updates an existing visit and enqueues it for sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateVisit(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Deletes a visit (cascading to vitals via FK).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteVisit(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Returns the vitals for a specific visit, or `null`.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getVitalsForVisit(@org.jetbrains.annotations.NotNull()
    java.lang.String visitId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.VitalsRecord> $completion) {
        return null;
    }
    
    /**
     * Returns the latest vitals for a patient (across all visits).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getLatestVitalsForPatient(@org.jetbrains.annotations.NotNull()
    java.lang.String patientId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.VitalsRecord> $completion) {
        return null;
    }
    
    /**
     * Saves a vitals record and enqueues it for sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object saveVitals(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord vitals, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    /**
     * Updates an existing vitals record and enqueues it for sync.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateVitals(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord vitals, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object addToSyncQueue(java.lang.String entityType, java.lang.String entityId, java.lang.String jsonPayload, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}