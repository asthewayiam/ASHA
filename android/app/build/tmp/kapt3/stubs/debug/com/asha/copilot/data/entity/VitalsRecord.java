package com.asha.copilot.data.entity;

/**
 * Clinical vitals captured during a single [Visit].
 *
 * Every field is nullable (except metadata) because ASHA workers may not have
 * equipment for every measurement during a home visit. The on-device risk model
 * treats missing values as "not observed" rather than "normal".
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u0001B\u00cd\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u00a2\u0006\u0002\u0010\u0019J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u00104\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u00105\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0016H\u00c6\u0003J\t\u0010:\u001a\u00020\u0003H\u00c6\u0003J\t\u0010;\u001a\u00020\fH\u00c6\u0003J\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001dJ\u0010\u0010?\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\u0010\u0010@\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010A\u001a\u00020\fH\u00c6\u0003J\u0010\u0010B\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010C\u001a\u00020\fH\u00c6\u0003J\u00d8\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\fH\u00c6\u0001\u00a2\u0006\u0002\u0010EJ\u0013\u0010F\u001a\u00020\f2\b\u0010G\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010H\u001a\u00020\u0006H\u00d6\u0001J\t\u0010I\u001a\u00020\u0003H\u00d6\u0001R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b \u0010\u001dR\u001a\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b$\u0010\"R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0016\u0010\u0018\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010&R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010&R\u0011\u0010\u000e\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b)\u0010\u001dR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b*\u0010\"R\u0016\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001bR\u0015\u0010\r\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010#\u001a\u0004\b1\u0010\"\u00a8\u0006J"}, d2 = {"Lcom/asha/copilot/data/entity/VitalsRecord;", "", "id", "", "visitId", "bpSystolic", "", "bpDiastolic", "fundalHeight", "", "haemoglobin", "oedema", "", "weight", "pallor", "temperature", "pulseRate", "fetalHeartRate", "urineProtein", "urineGlucose", "anaemiaScreenResult", "updatedAt", "", "vectorClock", "isSynced", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/Float;ZLjava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)V", "getAnaemiaScreenResult", "()Ljava/lang/String;", "getBpDiastolic", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBpSystolic", "getFetalHeartRate", "getFundalHeight", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getHaemoglobin", "getId", "()Z", "getOedema", "getPallor", "getPulseRate", "getTemperature", "getUpdatedAt", "()J", "getUrineGlucose", "getUrineProtein", "getVectorClock", "getVisitId", "getWeight", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;ZLjava/lang/Float;ZLjava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Z)Lcom/asha/copilot/data/entity/VitalsRecord;", "equals", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "vitals_records", foreignKeys = {@androidx.room.ForeignKey(entity = com.asha.copilot.data.entity.Visit.class, parentColumns = {"id"}, childColumns = {"visitId"}, onDelete = 5)}, indices = {@androidx.room.Index(value = {"visitId"})})
public final class VitalsRecord {
    
    /**
     * Stable UUID generated client-side.
     */
    @androidx.room.PrimaryKey()
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    
    /**
     * FK → [Visit.id].
     */
    @androidx.room.ColumnInfo(name = "visitId")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String visitId = null;
    
    /**
     * Systolic blood pressure in mmHg.
     */
    @androidx.room.ColumnInfo(name = "bpSystolic")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer bpSystolic = null;
    
    /**
     * Diastolic blood pressure in mmHg.
     */
    @androidx.room.ColumnInfo(name = "bpDiastolic")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer bpDiastolic = null;
    
    /**
     * Fundal height in centimetres.
     */
    @androidx.room.ColumnInfo(name = "fundalHeight")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float fundalHeight = null;
    
    /**
     * Haemoglobin level in g/dL.
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float haemoglobin = null;
    
    /**
     * Presence of oedema (pitting/non-pitting).
     */
    private final boolean oedema = false;
    
    /**
     * Body weight in kilograms.
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float weight = null;
    
    /**
     * Clinical pallor observed on conjunctiva/nails.
     */
    private final boolean pallor = false;
    
    /**
     * Body temperature in °C.
     */
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Float temperature = null;
    
    /**
     * Pulse rate in beats per minute.
     */
    @androidx.room.ColumnInfo(name = "pulseRate")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer pulseRate = null;
    
    /**
     * Foetal heart rate in beats per minute (Doppler).
     */
    @androidx.room.ColumnInfo(name = "fetalHeartRate")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.Integer fetalHeartRate = null;
    
    /**
     * Urine protein result: "NIL", "TRACE", "+", "++", "+++".
     */
    @androidx.room.ColumnInfo(name = "urineProtein")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String urineProtein = null;
    
    /**
     * Urine glucose result: "NIL", "TRACE", "+", "++", "+++".
     */
    @androidx.room.ColumnInfo(name = "urineGlucose")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String urineGlucose = null;
    
    /**
     * Result from the on-device anaemia CV model.
     * Values: "NORMAL", "MILD", "MODERATE", "SEVERE", or `null` if not screened.
     */
    @androidx.room.ColumnInfo(name = "anaemiaScreenResult")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String anaemiaScreenResult = null;
    
    /**
     * Epoch millis of the last local mutation.
     */
    @androidx.room.ColumnInfo(name = "updatedAt")
    private final long updatedAt = 0L;
    
    /**
     * CRDT vector clock as JSON.
     */
    @androidx.room.ColumnInfo(name = "vectorClock")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String vectorClock = null;
    
    /**
     * Whether this record has been pushed to the server.
     */
    @androidx.room.ColumnInfo(name = "isSynced")
    private final boolean isSynced = false;
    
    public VitalsRecord(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String visitId, @org.jetbrains.annotations.Nullable()
    java.lang.Integer bpSystolic, @org.jetbrains.annotations.Nullable()
    java.lang.Integer bpDiastolic, @org.jetbrains.annotations.Nullable()
    java.lang.Float fundalHeight, @org.jetbrains.annotations.Nullable()
    java.lang.Float haemoglobin, boolean oedema, @org.jetbrains.annotations.Nullable()
    java.lang.Float weight, boolean pallor, @org.jetbrains.annotations.Nullable()
    java.lang.Float temperature, @org.jetbrains.annotations.Nullable()
    java.lang.Integer pulseRate, @org.jetbrains.annotations.Nullable()
    java.lang.Integer fetalHeartRate, @org.jetbrains.annotations.Nullable()
    java.lang.String urineProtein, @org.jetbrains.annotations.Nullable()
    java.lang.String urineGlucose, @org.jetbrains.annotations.Nullable()
    java.lang.String anaemiaScreenResult, long updatedAt, @org.jetbrains.annotations.NotNull()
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
     * FK → [Visit.id].
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getVisitId() {
        return null;
    }
    
    /**
     * Systolic blood pressure in mmHg.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getBpSystolic() {
        return null;
    }
    
    /**
     * Diastolic blood pressure in mmHg.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getBpDiastolic() {
        return null;
    }
    
    /**
     * Fundal height in centimetres.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getFundalHeight() {
        return null;
    }
    
    /**
     * Haemoglobin level in g/dL.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getHaemoglobin() {
        return null;
    }
    
    /**
     * Presence of oedema (pitting/non-pitting).
     */
    public final boolean getOedema() {
        return false;
    }
    
    /**
     * Body weight in kilograms.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getWeight() {
        return null;
    }
    
    /**
     * Clinical pallor observed on conjunctiva/nails.
     */
    public final boolean getPallor() {
        return false;
    }
    
    /**
     * Body temperature in °C.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float getTemperature() {
        return null;
    }
    
    /**
     * Pulse rate in beats per minute.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getPulseRate() {
        return null;
    }
    
    /**
     * Foetal heart rate in beats per minute (Doppler).
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer getFetalHeartRate() {
        return null;
    }
    
    /**
     * Urine protein result: "NIL", "TRACE", "+", "++", "+++".
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getUrineProtein() {
        return null;
    }
    
    /**
     * Urine glucose result: "NIL", "TRACE", "+", "++", "+++".
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getUrineGlucose() {
        return null;
    }
    
    /**
     * Result from the on-device anaemia CV model.
     * Values: "NORMAL", "MILD", "MODERATE", "SEVERE", or `null` if not screened.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getAnaemiaScreenResult() {
        return null;
    }
    
    /**
     * Epoch millis of the last local mutation.
     */
    public final long getUpdatedAt() {
        return 0L;
    }
    
    /**
     * CRDT vector clock as JSON.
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
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component11() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component12() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component15() {
        return null;
    }
    
    public final long component16() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component17() {
        return null;
    }
    
    public final boolean component18() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Integer component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component5() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component6() {
        return null;
    }
    
    public final boolean component7() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Float component8() {
        return null;
    }
    
    public final boolean component9() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.VitalsRecord copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String visitId, @org.jetbrains.annotations.Nullable()
    java.lang.Integer bpSystolic, @org.jetbrains.annotations.Nullable()
    java.lang.Integer bpDiastolic, @org.jetbrains.annotations.Nullable()
    java.lang.Float fundalHeight, @org.jetbrains.annotations.Nullable()
    java.lang.Float haemoglobin, boolean oedema, @org.jetbrains.annotations.Nullable()
    java.lang.Float weight, boolean pallor, @org.jetbrains.annotations.Nullable()
    java.lang.Float temperature, @org.jetbrains.annotations.Nullable()
    java.lang.Integer pulseRate, @org.jetbrains.annotations.Nullable()
    java.lang.Integer fetalHeartRate, @org.jetbrains.annotations.Nullable()
    java.lang.String urineProtein, @org.jetbrains.annotations.Nullable()
    java.lang.String urineGlucose, @org.jetbrains.annotations.Nullable()
    java.lang.String anaemiaScreenResult, long updatedAt, @org.jetbrains.annotations.NotNull()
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