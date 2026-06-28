package com.asha.copilot.data.dao;

/**
 * Data-access object for the [Visit] entity.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\u0006\u0010\t\u001a\u00020\nH\u00a7@\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\bH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\'J\u0016\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0014"}, d2 = {"Lcom/asha/copilot/data/dao/VisitDao;", "", "delete", "", "visit", "Lcom/asha/copilot/data/entity/Visit;", "(Lcom/asha/copilot/data/entity/Visit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecentVisits", "", "limit", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnsyncedVisits", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVisitsForPatient", "Lkotlinx/coroutines/flow/Flow;", "patientId", "", "insert", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface VisitDao {
    
    /**
     * Inserts or replaces a visit record.
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Updates an existing visit row.
     */
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Deletes a visit (cascading to its vitals via FK).
     */
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Visit visit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Observable list of visits for a given patient, newest first.
     *
     * @param patientId UUID of the patient.
     */
    @androidx.room.Query(value = "SELECT * FROM visits WHERE patientId = :patientId ORDER BY visitDate DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Visit>> getVisitsForPatient(@org.jetbrains.annotations.NotNull()
    java.lang.String patientId);
    
    /**
     * One-shot fetch of the most recent visits across **all** patients.
     *
     * @param limit maximum number of rows to return.
     */
    @androidx.room.Query(value = "SELECT * FROM visits ORDER BY visitDate DESC LIMIT :limit")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRecentVisits(int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Visit>> $completion);
    
    /**
     * Returns visits whose local mutations have not yet been synced.
     */
    @androidx.room.Query(value = "SELECT * FROM visits WHERE isSynced = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnsyncedVisits(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Visit>> $completion);
}