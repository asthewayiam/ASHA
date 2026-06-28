package com.asha.copilot.data.entity;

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
 *  "dead-lettered" and skipped until manual intervention.
 * - [lastError] preserves the most recent failure reason for diagnostics.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003JQ\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020\nH\u00d6\u0001J\t\u0010#\u001a\u00020\u0005H\u00d6\u0001R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006$"}, d2 = {"Lcom/asha/copilot/data/entity/SyncQueue;", "", "id", "", "entityType", "", "entityId", "payload", "createdAt", "retryCount", "", "lastError", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;)V", "getCreatedAt", "()J", "getEntityId", "()Ljava/lang/String;", "getEntityType", "getId", "getLastError", "getPayload", "getRetryCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
@androidx.room.Entity(tableName = "sync_queue")
public final class SyncQueue {
    
    /**
     * Auto-incremented local row ID.
     */
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    
    /**
     * Discriminator for the entity type being synced.
     * One of: `"PATIENT"`, `"VISIT"`, `"VITALS"`.
     */
    @androidx.room.ColumnInfo(name = "entityType")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String entityType = null;
    
    /**
     * The UUID ([Patient.id], [Visit.id], or [VitalsRecord.id]) of the entity.
     */
    @androidx.room.ColumnInfo(name = "entityId")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String entityId = null;
    
    /**
     * AES-256-GCM encrypted JSON snapshot of the entity at enqueue time.
     * Decrypted only inside the sync worker before transmission.
     */
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String payload = null;
    
    /**
     * Epoch millis when the item was enqueued.
     */
    @androidx.room.ColumnInfo(name = "createdAt")
    private final long createdAt = 0L;
    
    /**
     * Number of failed upload attempts so far.
     */
    @androidx.room.ColumnInfo(name = "retryCount")
    private final int retryCount = 0;
    
    /**
     * Human-readable description of the last sync failure, if any.
     */
    @androidx.room.ColumnInfo(name = "lastError")
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String lastError = null;
    
    public SyncQueue(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String entityType, @org.jetbrains.annotations.NotNull()
    java.lang.String entityId, @org.jetbrains.annotations.NotNull()
    java.lang.String payload, long createdAt, int retryCount, @org.jetbrains.annotations.Nullable()
    java.lang.String lastError) {
        super();
    }
    
    /**
     * Auto-incremented local row ID.
     */
    public final long getId() {
        return 0L;
    }
    
    /**
     * Discriminator for the entity type being synced.
     * One of: `"PATIENT"`, `"VISIT"`, `"VITALS"`.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEntityType() {
        return null;
    }
    
    /**
     * The UUID ([Patient.id], [Visit.id], or [VitalsRecord.id]) of the entity.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getEntityId() {
        return null;
    }
    
    /**
     * AES-256-GCM encrypted JSON snapshot of the entity at enqueue time.
     * Decrypted only inside the sync worker before transmission.
     */
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPayload() {
        return null;
    }
    
    /**
     * Epoch millis when the item was enqueued.
     */
    public final long getCreatedAt() {
        return 0L;
    }
    
    /**
     * Number of failed upload attempts so far.
     */
    public final int getRetryCount() {
        return 0;
    }
    
    /**
     * Human-readable description of the last sync failure, if any.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getLastError() {
        return null;
    }
    
    public final long component1() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    public final long component5() {
        return 0L;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.entity.SyncQueue copy(long id, @org.jetbrains.annotations.NotNull()
    java.lang.String entityType, @org.jetbrains.annotations.NotNull()
    java.lang.String entityId, @org.jetbrains.annotations.NotNull()
    java.lang.String payload, long createdAt, int retryCount, @org.jetbrains.annotations.Nullable()
    java.lang.String lastError) {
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