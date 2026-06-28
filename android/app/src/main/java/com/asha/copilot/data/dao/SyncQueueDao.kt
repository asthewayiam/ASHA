package com.asha.copilot.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.asha.copilot.data.entity.SyncQueue

/**
 * Data-access object for the [SyncQueue] table.
 *
 * The sync worker drains this queue in FIFO order. Items that repeatedly
 * fail are skipped once [retryCount] exceeds a configurable threshold.
 */
@Dao
interface SyncQueueDao {

    /** Enqueues a new sync item. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: SyncQueue)

    /** Removes a successfully-synced item. */
    @Delete
    suspend fun delete(item: SyncQueue)

    /** Removes a sync item by its auto-generated row ID. */
    @Query("DELETE FROM sync_queue WHERE id = :id")
    suspend fun deleteById(id: Long)

    /**
     * Returns all pending items in FIFO order.
     * The sync worker processes these sequentially.
     */
    @Query("SELECT * FROM sync_queue ORDER BY createdAt ASC")
    suspend fun getPendingItems(): List<SyncQueue>

    /**
     * Returns items that have not exceeded the retry limit.
     *
     * @param maxRetries maximum allowed retry count (default 3).
     */
    @Query("SELECT * FROM sync_queue WHERE retryCount < :maxRetries ORDER BY createdAt ASC")
    suspend fun getRetryableItems(maxRetries: Int = 3): List<SyncQueue>

    /**
     * Atomically increments the retry count and records the error message.
     *
     * @param id   the auto-generated row ID.
     * @param error human-readable failure reason.
     */
    @Query("UPDATE sync_queue SET retryCount = retryCount + 1, lastError = :error WHERE id = :id")
    suspend fun incrementRetryCount(id: Long, error: String)
}

