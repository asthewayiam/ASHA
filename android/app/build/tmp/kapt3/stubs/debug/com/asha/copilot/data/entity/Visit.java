package com.asha.copilot.data.entity;

/**
 * A single visit recorded by the ASHA worker.
 *
 * Each visit belongs to exactly one [Patient] (enforced by a Room foreign key
 * with cascade delete). The [visitType] discriminator controls which vitals
 * fields are expected downstream.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\rH\u00c6\u0003Je\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010&\u001a\u00020\'H\u00d6\u0001J\t\u0010(\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010\u00a8\u0006)"}, d2 = {"Lcom/asha/copilot/data/entity/Visit;", "", "id", "", "patientId", "visitDate", "", "visitType", "notes", "riskTierAtVisit", "updatedAt", "vectorClock", "isSynced", "", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "getNotes", "getPatientId", "getRiskTierAtVisit", "getUpdatedAt", "()J", "getVectorClock", "getVisitDate", "getVisitType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
@androidx.room.Entity(tableName = "visits", foreignKeys = {@androidx.room.ForeignKey(entity = com.asha.copilot.data.entity.Patient.class, parentColumns = {"id"}, childColumns = {"patientId"}, onDelete = 5)}, indices = {@androidx.room.Index(value = {"patientId"})})
public final class Visit {
    
    /**
     * Stable UUID generated client-side.
     */
    @androidx.room.PrimaryKey()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    
    /**
     * FK → [Patient.id].
     */
    @androidx.room.ColumnInfo(name = "patientId")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String patientId = null;
    
    /**
     * Epoch millis of the visit date (midnight-normalised on the device).
     */
    @androidx.room.ColumnInfo(name = "visitDate")
    private final long visitDate = 0L;
    
    /**
     * Visit category. One of:
     * - `ANC`  – Ante-Natal Care
     * - `PNC`  – Post-Natal Care
     * - `IMMUNIZATION`
     * - `GENERAL`
     */
    @androidx.room.ColumnInfo(name = "visitType")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String visitType = null;
    
    /**
     * Free-text clinical notes entered by the ASHA worker; nullable.
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String notes = null;
    
    /**
     * Snapshot of the patient's risk tier at the time of this visit.
     */
    @androidx.room.ColumnInfo(name = "riskTierAtVisit")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String riskTierAtVisit = null;
    
    /**
     * Epoch millis of the last local mutation.
     */
    @androidx.room.ColumnInfo(name = "updatedAt")
    private final long updatedAt = 0L;
    
    /**
     * CRDT vector clock as JSON. See [com.asha.copilot.data.sync.CRDTMerge].
     */
    @androidx.room.ColumnInfo(name = "vectorClock")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String vectorClock = null;
    
    /**
     * Whether this record has been pushed to the server.
     */
    @androidx.room.ColumnInfo(name = "isSynced")
    private final boolean isSynced = false;
    
    public Visit(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String patientId, long visitDate, @org.jetbrains.annotations.NotNull()
    java.lang.String visitType, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, @org.jetbrains.annotations.NotNull()
    java.lang.String riskTierAtVisit, long updatedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String vectorClock, boolean isSynced) {
        super();
    }
    
    /**
     * Stable UUID generated client-side.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    /**
     * FK → [Patient.id].
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPatientId() {
        return null;
    }
    
    /**
     * Epoch millis of the visit date (midnight-normalised on the device).
     */
    public final long getVisitDate() {
        return 0L;
    }
    
    /**
     * Visit category. One of:
     * - `ANC`  – Ante-Natal Care
     * - `PNC`  – Post-Natal Care
     * - `IMMUNIZATION`
     * - `GENERAL`
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVisitType() {
        return null;
    }
    
    /**
     * Free-text clinical notes entered by the ASHA worker; nullable.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNotes() {
        return null;
    }
    
    /**
     * Snapshot of the patient's risk tier at the time of this visit.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRiskTierAtVisit() {
        return null;
    }
    
    /**
     * Epoch millis of the last local mutation.
     */
    public final long getUpdatedAt() {
        return 0L;
    }
    
    /**
     * CRDT vector clock as JSON. See [com.asha.copilot.data.sync.CRDTMerge].
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVectorClock() {
        return null;
    }
    
    /**
     * Whether this record has been pushed to the server.
     */
    public final boolean isSynced() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final long component3() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    public final long component7() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component8() {
        return null;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.Visit copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String patientId, long visitDate, @org.jetbrains.annotations.NotNull()
    java.lang.String visitType, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, @org.jetbrains.annotations.NotNull()
    java.lang.String riskTierAtVisit, long updatedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String vectorClock, boolean isSynced) {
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