package com.asha.copilot.data.entity;

/**
 * Represents a patient record tracked by the ASHA worker.
 *
 * Key design decisions:
 * - [vectorClock] is a JSON-encoded `Map<String, Long>` used for CRDT
 *  last-writer-wins conflict resolution during multi-device sync.
 * - [riskTier] is indexed so high-risk patients surface first in list queries.
 * - [village] is indexed for sub-centre–level filtering.
 * - [isSynced] tracks whether the latest local mutation has been pushed upstream.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u00b5\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u00a2\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\t\u0010.\u001a\u00020\tH\u00c6\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010!J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0013H\u00c6\u0003J\t\u00103\u001a\u00020\u0013H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\fH\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\tH\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\fH\u00c6\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010!J\u00c0\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\fH\u00c6\u0001\u00a2\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010B\u001a\u00020\tH\u00d6\u0001J\t\u0010C\u001a\u00020\u0003H\u00d6\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u001a\u0010\r\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010%R\u0016\u0010\u0016\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010%R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\"\u001a\u0004\b)\u0010!R\u0016\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019\u00a8\u0006D"}, d2 = {"Lcom/asha/copilot/data/entity/Patient;", "", "id", "", "fullName", "abhaId", "village", "subCenter", "age", "", "gender", "isPregnant", "", "gestationalAgeWeeks", "gravida", "trimester", "riskTier", "phoneNumber", "createdAt", "", "updatedAt", "vectorClock", "isSynced", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Z)V", "getAbhaId", "()Ljava/lang/String;", "getAge", "()I", "getCreatedAt", "()J", "getFullName", "getGender", "getGestationalAgeWeeks", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGravida", "getId", "()Z", "getPhoneNumber", "getRiskTier", "getSubCenter", "getTrimester", "getUpdatedAt", "getVectorClock", "getVillage", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/Integer;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Z)Lcom/asha/copilot/data/entity/Patient;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "patients", indices = {@androidx.room.Index(value = {"riskTier"}), @androidx.room.Index(value = {"village"})})
public final class Patient {
    
    /**
     * Stable UUID generated client-side at registration time.
     */
    @androidx.room.PrimaryKey()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    
    /**
     * Full name of the patient (local language or transliterated).
     */
    @androidx.room.ColumnInfo(name = "fullName")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String fullName = null;
    
    /**
     * Ayushman Bharat Health Account ID; `null` if not yet linked.
     */
    @androidx.room.ColumnInfo(name = "abhaId")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String abhaId = null;
    
    /**
     * Village or habitation name.
     */
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String village = null;
    
    /**
     * Sub-centre that the ASHA worker is attached to.
     */
    @androidx.room.ColumnInfo(name = "subCenter")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String subCenter = null;
    
    /**
     * Age in completed years.
     */
    private final int age = 0;
    
    /**
     * Biological gender: "FEMALE", "MALE", "OTHER".
     */
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String gender = null;
    
    /**
     * Whether the patient is currently pregnant.
     */
    @androidx.room.ColumnInfo(name = "isPregnant")
    private final boolean isPregnant = false;
    
    /**
     * Gestational age in weeks; `null` when not pregnant.
     */
    @androidx.room.ColumnInfo(name = "gestationalAgeWeeks")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer gestationalAgeWeeks = null;
    
    /**
     * Number of previous pregnancies (gravida).
     */
    private final int gravida = 0;
    
    /**
     * Current trimester (1, 2, or 3); `null` when not pregnant.
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer trimester = null;
    
    /**
     * Risk classification: "LOW", "MEDIUM", "HIGH".
     * Determined by the on-device risk-scoring model after each visit.
     */
    @androidx.room.ColumnInfo(name = "riskTier")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String riskTier = null;
    
    /**
     * Primary contact phone number; `null` if unavailable.
     */
    @androidx.room.ColumnInfo(name = "phoneNumber")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String phoneNumber = null;
    
    /**
     * Epoch millis when the record was first created.
     */
    @androidx.room.ColumnInfo(name = "createdAt")
    private final long createdAt = 0L;
    
    /**
     * Epoch millis of the last local mutation.
     */
    @androidx.room.ColumnInfo(name = "updatedAt")
    private final long updatedAt = 0L;
    
    /**
     * CRDT vector clock serialised as a JSON object, e.g. `{"node_a":3}`.
     * Used by [com.asha.copilot.data.sync.CRDTMerge] during conflict resolution.
     */
    @androidx.room.ColumnInfo(name = "vectorClock")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String vectorClock = null;
    
    /**
     * `false` until the record has been successfully pushed to the server.
     */
    @androidx.room.ColumnInfo(name = "isSynced")
    private final boolean isSynced = false;
    
    public Patient(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String fullName, @org.jetbrains.annotations.Nullable()
    java.lang.String abhaId, @org.jetbrains.annotations.NotNull()
    java.lang.String village, @org.jetbrains.annotations.NotNull()
    java.lang.String subCenter, int age, @org.jetbrains.annotations.NotNull()
    java.lang.String gender, boolean isPregnant, @org.jetbrains.annotations.Nullable()
    java.lang.Integer gestationalAgeWeeks, int gravida, @org.jetbrains.annotations.Nullable()
    java.lang.Integer trimester, @org.jetbrains.annotations.NotNull()
    java.lang.String riskTier, @org.jetbrains.annotations.Nullable()
    java.lang.String phoneNumber, long createdAt, long updatedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String vectorClock, boolean isSynced) {
        super();
    }
    
    /**
     * Stable UUID generated client-side at registration time.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    /**
     * Full name of the patient (local language or transliterated).
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getFullName() {
        return null;
    }
    
    /**
     * Ayushman Bharat Health Account ID; `null` if not yet linked.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getAbhaId() {
        return null;
    }
    
    /**
     * Village or habitation name.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVillage() {
        return null;
    }
    
    /**
     * Sub-centre that the ASHA worker is attached to.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSubCenter() {
        return null;
    }
    
    /**
     * Age in completed years.
     */
    public final int getAge() {
        return 0;
    }
    
    /**
     * Biological gender: "FEMALE", "MALE", "OTHER".
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getGender() {
        return null;
    }
    
    /**
     * Whether the patient is currently pregnant.
     */
    public final boolean isPregnant() {
        return false;
    }
    
    /**
     * Gestational age in weeks; `null` when not pregnant.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getGestationalAgeWeeks() {
        return null;
    }
    
    /**
     * Number of previous pregnancies (gravida).
     */
    public final int getGravida() {
        return 0;
    }
    
    /**
     * Current trimester (1, 2, or 3); `null` when not pregnant.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getTrimester() {
        return null;
    }
    
    /**
     * Risk classification: "LOW", "MEDIUM", "HIGH".
     * Determined by the on-device risk-scoring model after each visit.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRiskTier() {
        return null;
    }
    
    /**
     * Primary contact phone number; `null` if unavailable.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPhoneNumber() {
        return null;
    }
    
    /**
     * Epoch millis when the record was first created.
     */
    public final long getCreatedAt() {
        return 0L;
    }
    
    /**
     * Epoch millis of the last local mutation.
     */
    public final long getUpdatedAt() {
        return 0L;
    }
    
    /**
     * CRDT vector clock serialised as a JSON object, e.g. `{"node_a":3}`.
     * Used by [com.asha.copilot.data.sync.CRDTMerge] during conflict resolution.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVectorClock() {
        return null;
    }
    
    /**
     * `false` until the record has been successfully pushed to the server.
     */
    public final boolean isSynced() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    public final int component10() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    public final long component14() {
        return 0L;
    }
    
    public final long component15() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component16() {
        return null;
    }
    
    public final boolean component17() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.Patient copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String fullName, @org.jetbrains.annotations.Nullable()
    java.lang.String abhaId, @org.jetbrains.annotations.NotNull()
    java.lang.String village, @org.jetbrains.annotations.NotNull()
    java.lang.String subCenter, int age, @org.jetbrains.annotations.NotNull()
    java.lang.String gender, boolean isPregnant, @org.jetbrains.annotations.Nullable()
    java.lang.Integer gestationalAgeWeeks, int gravida, @org.jetbrains.annotations.Nullable()
    java.lang.Integer trimester, @org.jetbrains.annotations.NotNull()
    java.lang.String riskTier, @org.jetbrains.annotations.Nullable()
    java.lang.String phoneNumber, long createdAt, long updatedAt, @org.jetbrains.annotations.NotNull()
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