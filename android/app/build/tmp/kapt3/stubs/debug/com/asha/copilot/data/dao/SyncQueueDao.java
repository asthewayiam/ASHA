package com.asha.copilot.data.dao;

/**
 * Data-access object for the [SyncQueue] table.
 *
 * The sync worker drains this queue in FIFO order. Items that repeatedly
 * fail are skipped once [retryCount] exceeds a configurable threshold.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J\u001e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014H\u00a7@\u00a2\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0017"}, d2 = {"Lcom/asha/copilot/data/dao/SyncQueueDao;", "", "delete", "", "item", "Lcom/asha/copilot/data/entity/SyncQueue;", "(Lcom/asha/copilot/data/entity/SyncQueue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteById", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingItems", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRetryableItems", "maxRetries", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementRetryCount", "error", "", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insert", "app_debug"})
@androidx.room.Dao()
public abstract interface SyncQueueDao {
    
    /**
     * Enqueues a new sync item.
     */
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insert(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.SyncQueue item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Removes a successfully-synced item.
     */
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object delete(@org.jetbrains.annotations.NotNull()
    com.asha.copilot.data.entity.SyncQueue item, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Removes a sync item by its auto-generated row ID.
     */
    @androidx.room.Query(value = "DELETE FROM sync_queue WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Returns all pending items in FIFO order.
     * The sync worker processes these sequentially.
     */
    @androidx.room.Query(value = "SELECT * FROM sync_queue ORDER BY createdAt ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPendingItems(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.SyncQueue>> $completion);
    
    /**
     * Returns items that have not exceeded the retry limit.
     *
     * @param maxRetries maximum allowed retry count (default 3).
     */
    @androidx.room.Query(value = "SELECT * FROM sync_queue WHERE retryCount < :maxRetries ORDER BY createdAt ASC")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRetryableItems(int maxRetries, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.asha.copilot.data.entity.SyncQueue>> $completion);
    
    /**
     * Atomically increments the retry count and records the error message.
     *
     * @param id   the auto-generated row ID.
     * @param error human-readable failure reason.
     */
    @androidx.room.Query(value = "UPDATE sync_queue SET retryCount = retryCount + 1, lastError = :error WHERE id = :id")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object incrementRetryCount(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String error, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    /**
     * Data-access object for the [SyncQueue] table.
     *
     * The sync worker drains this queue in FIFO order. Items that repeatedly
     * fail are skipped once [retryCount] exceeds a configurable threshold.
     */
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}