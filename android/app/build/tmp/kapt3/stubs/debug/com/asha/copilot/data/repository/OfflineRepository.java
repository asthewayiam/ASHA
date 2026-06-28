package com.asha.copilot.data.repository;

/**
 * Single source of truth for all offline data operations.
 *
 * Room is the canonical store. Every mutation that needs to reach the
 * server is also pushed into the [SyncQueue] as an **encrypted** JSON
 * payload (via [addToSyncQueue]).
 *
 * This class aggregates [PatientRepository] and [VisitRepository] so that
 * ViewModel / UseCase callers have a single entry-point.
 *
 * @param context application context (used to obtain the [AppDatabase] singleton).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"}, d2 = {"Lcom/asha/copilot/data/repository/OfflineRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "db", "Lcom/asha/copilot/data/db/AppDatabase;", "gson", "Lcom/google/gson/Gson;", "patients", "Lcom/asha/copilot/data/repository/PatientRepository;", "getPatients", "()Lcom/asha/copilot/data/repository/PatientRepository;", "visits", "Lcom/asha/copilot/data/repository/VisitRepository;", "getVisits", "()Lcom/asha/copilot/data/repository/VisitRepository;", "Companion", "app_debug"})
public final class OfflineRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.db.AppDatabase db = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.repository.PatientRepository patients = null;
    @org.jetbrains.annotations.NotNull()
    private final com.asha.copilot.data.repository.VisitRepository visits = null;
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String TAG = "OfflineRepository";
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.data.repository.OfflineRepository.Companion Companion = null;
    
    public OfflineRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.repository.PatientRepository getPatients() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.asha.copilot.data.repository.VisitRepository getVisits() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/asha/copilot/data/repository/OfflineRepository$Companion;", "", "()V", "TAG", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}