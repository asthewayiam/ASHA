package com.asha.copilot.data.dao;

/**
 * Data-access object for the [VitalsRecord] entity.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u0018\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u00a7@\u00a2\u0006\u0002\u0010\u000f\u00a8\u0006\u0011"}, d2 = {"Lcom/asha/copilot/data/dao/VitalsDao;", "", "getLatestVitalsForPatient", "Lcom/asha/copilot/data/entity/VitalsRecord;", "patientId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnsyncedVitals", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVitalsForVisit", "visitId", "insert", "", "vitals", "(Lcom/asha/copilot/data/entity/VitalsRecord;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "app_debug"})
@androidx.room.Dao()
public abstract interface VitalsDao {
    
    /**
     * Inserts or replaces a vitals record.
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord vitals, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Updates an existing vitals row.
     */
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object update(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.VitalsRecord vitals, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Returns the vitals snapshot for a specific visit, or `null` if none
     * have been recorded yet.
     *
     * @param visitId UUID of the visit.
     */
    @androidx.room.Query(value = "SELECT * FROM vitals_records WHERE visitId = :visitId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getVitalsForVisit(@org.jetbrains.annotations.NotNull()
    java.lang.String visitId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.VitalsRecord> $completion);
    
    /**
     * Returns the **most recent** vitals for a patient by joining through the
     * visits table and ordering by visit date.
     *
     * Useful for the patient summary card on the dashboard.
     *
     * @param patientId UUID of the patient.
     */
    @androidx.room.Query(value = "\n        SELECT vr.* FROM vitals_records vr\n        INNER JOIN visits v ON vr.visitId = v.id\n        WHERE v.patientId = :patientId\n        ORDER BY v.visitDate DESC\n        LIMIT 1\n        ")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLatestVitalsForPatient(@org.jetbrains.annotations.NotNull()
    java.lang.String patientId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.asha.copilot.data.entity.VitalsRecord> $completion);
    
    /**
     * Returns vitals records whose local mutations have not yet been synced.
     */
    @androidx.room.Query(value = "SELECT * FROM vitals_records WHERE isSynced = 0")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getUnsyncedVitals(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.VitalsRecord>> $completion);
}