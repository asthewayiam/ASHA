package com.asha.copilot.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

/**
 * Represents a patient record tracked by the ASHA worker.
 *
 * Key design decisions:
 * - [vectorClock] is a JSON-encoded `Map<String, Long>` used for CRDT
 *   last-writer-wins conflict resolution during multi-device sync.
 * - [riskTier] is indexed so high-risk patients surface first in list queries.
 * - [village] is indexed for sub-centre–level filtering.
 * - [isSynced] tracks whether the latest local mutation has been pushed upstream.
 */
@Entity(
    tableName = "patients",
    indices = [
        Index(value = ["riskTier"]),
        Index(value = ["village"])
    ]
)
data class Patient(

    /** Stable UUID generated client-side at registration time. */
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),

    /** Full name of the patient (local language or transliterated). */
    @ColumnInfo(name = "fullName")
    val fullName: String,

    /** Ayushman Bharat Health Account ID; `null` if not yet linked. */
    @ColumnInfo(name = "abhaId")
    val abhaId: String? = null,

    /** Village or habitation name. */
    val village: String = "",

    /** Sub-centre that the ASHA worker is attached to. */
    @ColumnInfo(name = "subCenter")
    val subCenter: String = "",

    /** Age in completed years. */
    val age: Int = 0,

    /** Biological gender: "FEMALE", "MALE", "OTHER". */
    val gender: String = "FEMALE",

    /** Whether the patient is currently pregnant. */
    @ColumnInfo(name = "isPregnant")
    val isPregnant: Boolean = false,

    /** Gestational age in weeks; `null` when not pregnant. */
    @ColumnInfo(name = "gestationalAgeWeeks")
    val gestationalAgeWeeks: Int? = null,

    /** Number of previous pregnancies (gravida). */
    val gravida: Int = 0,

    /** Current trimester (1, 2, or 3); `null` when not pregnant. */
    val trimester: Int? = null,

    /**
     * Risk classification: "LOW", "MEDIUM", "HIGH".
     * Determined by the on-device risk-scoring model after each visit.
     */
    @ColumnInfo(name = "riskTier")
    val riskTier: String = "LOW",

    /** Primary contact phone number; `null` if unavailable. */
    @ColumnInfo(name = "phoneNumber")
    val phoneNumber: String? = null,

    /** Epoch millis when the record was first created. */
    @ColumnInfo(name = "createdAt")
    val createdAt: Long = System.currentTimeMillis(),

    /** Epoch millis of the last local mutation. */
    @ColumnInfo(name = "updatedAt")
    val updatedAt: Long = System.currentTimeMillis(),

    /**
     * CRDT vector clock serialised as a JSON object, e.g. `{"node_a":3}`.
     * Used by [com.asha.copilot.data.sync.CRDTMerge] during conflict resolution.
     */
    @ColumnInfo(name = "vectorClock")
    val vectorClock: String = "{}",

    /** `false` until the record has been successfully pushed to the server. */
    @ColumnInfo(name = "isSynced")
    val isSynced: Boolean = false
)

