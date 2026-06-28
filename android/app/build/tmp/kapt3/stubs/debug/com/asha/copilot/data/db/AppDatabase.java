package com.asha.copilot.data.db;

/**
 * Room database for the ASHA Copilot application.
 *
 * ### Schema version history
 * | Version | Description                      |
 * |---------|----------------------------------|
 * | 1       | Initial schema — patients, visits, vitals, sync queue |
 *
 * ### Singleton access
 * Use [AppDatabase.getInstance] to obtain the single database instance.
 * The builder uses [fallbackToDestructiveMigration] during early development;
 * replace with proper [Migration] objects before production release.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&\u00a8\u0006\f"}, d2 = {"Lcom/asha/copilot/data/db/AppDatabase;", "Landroidx/room/RoomDatabase;", "()V", "patientDao", "Lcom/asha/copilot/data/dao/PatientDao;", "syncQueueDao", "Lcom/asha/copilot/data/dao/SyncQueueDao;", "visitDao", "Lcom/asha/copilot/data/dao/VisitDao;", "vitalsDao", "Lcom/asha/copilot/data/dao/VitalsDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.asha.copilot.data.entity.Patient.class, com.asha.copilot.data.entity.Visit.class, com.asha.copilot.data.entity.VitalsRecord.class, com.asha.copilot.data.entity.SyncQueue.class}, version = 1, exportSchema = true)
@androidx.room.TypeConverters(value = {com.asha.copilot.data.db.Converters.class})
public abstract class AppDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    private static final java.lang.String DATABASE_NAME = "asha_copilot.db";
    @kotlin.jvm.Volatile()
    @org.jetbrains.annotations.Nullable()
    private static volatile com.asha.copilot.data.db.AppDatabase INSTANCE;
    @org.jetbrains.annotations.NotNull()
    public static final com.asha.copilot.data.db.AppDatabase.Companion Companion = null;
    
    public AppDatabase() {
        super();
    }
    
    /**
     * DAO for patient CRUD and queries.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract com.asha.copilot.data.dao.PatientDao patientDao();
    
    /**
     * DAO for visit CRUD and queries.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract com.asha.copilot.data.dao.VisitDao visitDao();
    
    /**
     * DAO for vitals CRUD and queries.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract com.asha.copilot.data.dao.VitalsDao vitalsDao();
    
    /**
     * DAO for the outbound sync queue.
     */
    @org.jetbrains.annotations.NotNull()
    public abstract com.asha.copilot.data.dao.SyncQueueDao syncQueueDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2 = {"Lcom/asha/copilot/data/db/AppDatabase$Companion;", "", "()V", "DATABASE_NAME", "", "INSTANCE", "Lcom/asha/copilot/data/db/AppDatabase;", "buildDatabase", "appContext", "Landroid/content/Context;", "getInstance", "context", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        /**
         * Returns the singleton [AppDatabase] instance, creating it on first call.
         *
         * Thread-safe via double-checked locking on [INSTANCE].
         *
         * @param context any [Context]; `applicationContext` is used internally
         *               to avoid leaking activities.
         */
        @org.jetbrains.annotations.NotNull()
        public final com.asha.copilot.data.db.AppDatabase getInstance(@org.jetbrains.annotations.NotNull()
        android.content.Context context) {
            return null;
        }
        
        private final com.asha.copilot.data.db.AppDatabase buildDatabase(android.content.Context appContext) {
            return null;
        }
    }
}