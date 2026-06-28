package com.asha.copilot.data.dao;

/**
 * Data-access object for the [Patient] entity.
 *
 * All queries that return [Flow] are observable — the UI layer collects them
 * and automatically receives updates whenever the underlying table changes.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u000f\u001a\u00020\fH\'J\u0014\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\bH\'J\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\tH\u00a7@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t0\b2\u0006\u0010\u0015\u001a\u00020\fH\'J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0017"}, d2 = {"Lcom/asha/copilot/data/dao/PatientDao;", "", "delete", "", "patient", "Lcom/asha/copilot/data/entity/Patient;", "(Lcom/asha/copilot/data/entity/Patient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lkotlinx/coroutines/flow/Flow;", "", "getById", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getByVillage", "village", "getHighRiskPatients", "getUnsyncedPatients", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "searchByName", "query", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface PatientDao {
    
    /**
     * Inserts or replaces a patient record.
     *
     * Uses [OnConflictStrategy.REPLACE] so an upsert from the sync layer
     * or a local edit both funnel through the same call.
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Updates an existing patient row (matched by primary key).
     */
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Deletes a patient (cascading to visits and vitals via FK).
     */
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.Patient patient, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Returns **all** patients ordered by clinical urgency:
     * HIGH-risk first, then MEDIUM, then LOW.
     *
     * The `CASE` expression maps the tier string to a sort-priority integer.
     */
    @androidx.room.Query(value = "\n        SELECT * FROM patients\n        ORDER BY\n            CASE riskTier\n                WHEN \'HIGH\'   THEN 0\n                WHEN \'MEDIUM\' THEN 1\n                WHEN \'LOW\'    THEN 2\n                ELSE 3\n            END,\n            updatedAt DESC\n        ")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> getAll();
    
    /**
     * Fetches a single patient by UUID.
     */
    @androidx.room.Query(value = "SELECT * FROM patients WHERE id = :id LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getById(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.Patient> $completion);
    
    /**
     * Full-text–like name search (uses SQLite `LIKE` with wildcard wrapping).
     *
     * @param query partial name string, e.g. "Priya".
     */
    @androidx.room.Query(value = "SELECT * FROM patients WHERE fullName LIKE \'%\' || :query || \'%\'")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> searchByName(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    /**
     * Filters patients by village.
     */
    @androidx.room.Query(value = "SELECT * FROM patients WHERE village = :village ORDER BY fullName ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> getByVillage(@org.jetbrains.annotations.NotNull()
    java.lang.String village);
    
    /**
     * Returns only HIGH-risk patients, most-recently-updated first.
     */
    @androidx.room.Query(value = "SELECT * FROM patients WHERE riskTier = \'HIGH\' ORDER BY updatedAt DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.asha.copilot.data.entity.Patient>> getHighRiskPatients();
    
    /**
     * Returns patients whose local mutations have not yet been synced.
     */
    @androidx.room.Query(value = "SELECT * FROM patients WHERE isSynced = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnsyncedPatients(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.Patient>> $completion);
}