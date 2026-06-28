package com.asha.copilot.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

/**
 * Clinical vitals captured during a single [Visit].
 *
 * Every field is nullable (except metadata) because ASHA workers may not have
 * equipment for every measurement during a home visit. The on-device risk model
 * treats missing values as "not observed" rather than "normal".
 */
@Entity(
    tableName = "vitals_records",
    foreignKeys = [
        ForeignKey(
            entity = Visit::class,
            parentColumns = ["id"],
            childColumns = ["visitId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["visitId"])
    ]
)
data class VitalsRecord(

    /** Stable UUID generated client-side. */
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    /** FK → [Visit.id]. */
    @ColumnInfo(name = "visitId")
    val visitId: String,

    // ── Blood Pressure ──────────────────────────────────────────────────

    /** Systolic blood pressure in mmHg. */
    @ColumnInfo(name = "bpSystolic")
    val bpSystolic: Int? = null,

    /** Diastolic blood pressure in mmHg. */
    @ColumnInfo(name = "bpDiastolic")
    val bpDiastolic: Int? = null,

    // ── Obstetric ───────────────────────────────────────────────────────

    /** Fundal height in centimetres. */
    @ColumnInfo(name = "fundalHeight")
    val fundalHeight: Float? = null,

    /** Haemoglobin level in g/dL. */
    val haemoglobin: Float? = null,

    /** Presence of oedema (pitting/non-pitting). */
    val oedema: Boolean = false,

    // ── General ─────────────────────────────────────────────────────────

    /** Body weight in kilograms. */
    val weight: Float? = null,

    /** Clinical pallor observed on conjunctiva/nails. */
    val pallor: Boolean = false,

    /** Body temperature in °C. */
    val temperature: Float? = null,

    /** Pulse rate in beats per minute. */
    @ColumnInfo(name = "pulseRate")
    val pulseRate: Int? = null,

    // ── Foetal ───────────────────────────────────────────────────────────

    /** Foetal heart rate in beats per minute (Doppler). */
    @ColumnInfo(name = "fetalHeartRate")
    val fetalHeartRate: Int? = null,

    // ── Urine Dipstick ──────────────────────────────────────────────────

    /** Urine protein result: "NIL", "TRACE", "+", "++", "+++". */
    @ColumnInfo(name = "urineProtein")
    val urineProtein: String? = null,

    /** Urine glucose result: "NIL", "TRACE", "+", "++", "+++". */
    @ColumnInfo(name = "urineGlucose")
    val urineGlucose: String? = null,

    // ── Anaemia Screening ───────────────────────────────────────────────

    /**
     * Result from the on-device anaemia CV model.
     * Values: "NORMAL", "MILD", "MODERATE", "SEVERE", or `null` if not screened.
     */
    @ColumnInfo(name = "anaemiaScreenResult")
    val anaemiaScreenResult: String? = null,

    // ── Sync Metadata ───────────────────────────────────────────────────

    /** Epoch millis of the last local mutation. */
    @ColumnInfo(name = "updatedAt")
    val updatedAt: Long = System.currentTimeMillis(),

    /** CRDT vector clock as JSON. */
    @ColumnInfo(name = "vectorClock")
    val vectorClock: String = "{}",

    /** Whether this record has been pushed to the server. */
    @ColumnInfo(name = "isSynced")
    val isSynced: Boolean = false
)

