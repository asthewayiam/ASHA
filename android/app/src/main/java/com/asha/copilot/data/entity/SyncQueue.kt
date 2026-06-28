package com.asha.copilot.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * An outbound sync-queue entry.
 *
 * When a local entity is created or updated, a corresponding [SyncQueue] row is
 * inserted with an **encrypted** JSON payload (AES-256-GCM via Android Keystore).
 * The [com.asha.copilot.data.sync.SyncManager.SyncWorker] drains this queue
 * periodically.
 *
 * Retry semantics:
 * - Items with [retryCount] ≥ a configurable maximum are considered
 *   "dead-lettered" and skipped until manual intervention.
 * - [lastError] preserves the most recent failure reason for diagnostics.
 */
@Entity(tableName = "sync_queue")
data class SyncQueue(

    /** Auto-incremented local row ID. */
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    /**
     * Discriminator for the entity type being synced.
     * One of: `"PATIENT"`, `"VISIT"`, `"VITALS"`.
     */
    @ColumnInfo(name = "entityType")
    val entityType: String,

    /** The UUID ([Patient.id], [Visit.id], or [VitalsRecord.id]) of the entity. */
    @ColumnInfo(name = "entityId")
    val entityId: String,

    /**
     * AES-256-GCM encrypted JSON snapshot of the entity at enqueue time.
     * Decrypted only inside the sync worker before transmission.
     */
    val payload: String,

    /** Epoch millis when the item was enqueued. */
    @ColumnInfo(name = "createdAt")
    val createdAt: Long = System.currentTimeMillis(),

    /** Number of failed upload attempts so far. */
    @ColumnInfo(name = "retryCount")
    val retryCount: Int = 0,

    /** Human-readable description of the last sync failure, if any. */
    @ColumnInfo(name = "lastError")
    val lastError: String? = null
)

