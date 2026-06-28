package com.asha.copilot.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

/**
 * A single visit recorded by the ASHA worker.
 *
 * Each visit belongs to exactly one [Patient] (enforced by a Room foreign key
 * with cascade delete). The [visitType] discriminator controls which vitals
 * fields are expected downstream.
 */
@Entity(
    tableName = "visits",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["patientId"])
    ]
)
data class Visit(

    /** Stable UUID generated client-side. */
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    /** FK → [Patient.id]. */
    @ColumnInfo(name = "patientId")
    val patientId: String,

    /** Epoch millis of the visit date (midnight-normalised on the device). */
    @ColumnInfo(name = "visitDate")
    val visitDate: Long = System.currentTimeMillis(),

    /**
     * Visit category. One of:
     * - `ANC`  – Ante-Natal Care
     * - `PNC`  – Post-Natal Care
     * - `IMMUNIZATION`
     * - `GENERAL`
     */
    @ColumnInfo(name = "visitType")
    val visitType: String = "GENERAL",

    /** Free-text clinical notes entered by the ASHA worker; nullable. */
    val notes: String? = null,

    /** Snapshot of the patient's risk tier at the time of this visit. */
    @ColumnInfo(name = "riskTierAtVisit")
    val riskTierAtVisit: String = "LOW",

    /** Epoch millis of the last local mutation. */
    @ColumnInfo(name = "updatedAt")
    val updatedAt: Long = System.currentTimeMillis(),

    /** CRDT vector clock as JSON. See [com.asha.copilot.data.sync.CRDTMerge]. */
    @ColumnInfo(name = "vectorClock")
    val vectorClock: String = "{}",

    /** Whether this record has been pushed to the server. */
    @ColumnInfo(name = "isSynced")
    val isSynced: Boolean = false
)

