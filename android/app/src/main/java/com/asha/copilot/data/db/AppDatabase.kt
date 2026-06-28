package com.asha.copilot.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.asha.copilot.data.dao.PatientDao
import com.asha.copilot.data.dao.SyncQueueDao
import com.asha.copilot.data.dao.VisitDao
import com.asha.copilot.data.dao.VitalsDao
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.entity.SyncQueue
import com.asha.copilot.data.entity.Visit
import com.asha.copilot.data.entity.VitalsRecord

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
@Database(
    entities = [
        Patient::class,
        Visit::class,
        VitalsRecord::class,
        SyncQueue::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    /** DAO for patient CRUD and queries. */
    abstract fun patientDao(): PatientDao

    /** DAO for visit CRUD and queries. */
    abstract fun visitDao(): VisitDao

    /** DAO for vitals CRUD and queries. */
    abstract fun vitalsDao(): VitalsDao

    /** DAO for the outbound sync queue. */
    abstract fun syncQueueDao(): SyncQueueDao

    companion object {

        private const val DATABASE_NAME = "asha_copilot.db"

        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Returns the singleton [AppDatabase] instance, creating it on first call.
         *
         * Thread-safe via double-checked locking on [INSTANCE].
         *
         * @param context any [Context]; `applicationContext` is used internally
         *                to avoid leaking activities.
         */
        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context.applicationContext).also {
                    INSTANCE = it
                }
            }

        private fun buildDatabase(appContext: Context): AppDatabase =
            Room.databaseBuilder(
                appContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
                .fallbackToDestructiveMigration()
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Seed Patient 1: High Risk
                        db.execSQL("INSERT INTO patients (id, fullName, abhaId, village, subCenter, age, gender, isPregnant, gestationalAgeWeeks, gravida, trimester, riskTier, createdAt, updatedAt, vectorClock, isSynced) VALUES ('p1', 'Sunita Devi', 'ABHA-1111-2222-3333', 'Rampur', 'SubCenter A', 28, 'Female', 1, 32, 1, 3, 'HIGH', 1700000000000, 1700000000000, '{}', 0)")
                        // Seed Patient 2: Medium Risk
                        db.execSQL("INSERT INTO patients (id, fullName, abhaId, village, subCenter, age, gender, isPregnant, gestationalAgeWeeks, gravida, trimester, riskTier, createdAt, updatedAt, vectorClock, isSynced) VALUES ('p2', 'Radha Kumari', 'ABHA-4444-5555-6666', 'Sitapur', 'SubCenter A', 24, 'Female', 1, 20, 1, 2, 'MEDIUM', 1700000000000, 1700000000000, '{}', 0)")
                        // Seed Patient 3: Low Risk
                        db.execSQL("INSERT INTO patients (id, fullName, abhaId, village, subCenter, age, gender, isPregnant, gestationalAgeWeeks, gravida, trimester, riskTier, createdAt, updatedAt, vectorClock, isSynced) VALUES ('p3', 'Priya Singh', 'ABHA-7777-8888-9999', 'Sitapur', 'SubCenter B', 26, 'Female', 1, 12, 1, 1, 'LOW', 1700000000000, 1700000000000, '{}', 0)")
                        
                        // Seed Visits
                        db.execSQL("INSERT INTO visits (id, patientId, visitDate, visitType, notes, riskTierAtVisit, updatedAt, vectorClock, isSynced) VALUES ('v1', 'p1', 1700000000000, 'ANC', 'High BP and low Hb with oedema', 'HIGH', 1700000000000, '{}', 0)")
                        db.execSQL("INSERT INTO visits (id, patientId, visitDate, visitType, notes, riskTierAtVisit, updatedAt, vectorClock, isSynced) VALUES ('v2', 'p2', 1700000000000, 'ANC', 'Normal progress, slight low Hb', 'MEDIUM', 1700000000000, '{}', 0)")
                        db.execSQL("INSERT INTO visits (id, patientId, visitDate, visitType, notes, riskTierAtVisit, updatedAt, vectorClock, isSynced) VALUES ('v3', 'p3', 1700000000000, 'ANC', 'All normal', 'LOW', 1700000000000, '{}', 0)")

                        // Seed Vitals
                        db.execSQL("INSERT INTO vitals_records (id, visitId, bpSystolic, bpDiastolic, fundalHeight, haemoglobin, oedema, weight, pallor, temperature, pulseRate, fetalHeartRate, urineProtein, urineGlucose, anaemiaScreenResult, updatedAt, vectorClock, isSynced) VALUES ('vr1', 'v1', 150, 95, null, 6.8, 1, 60.0, 1, 98.6, null, null, null, null, 'Severe', 1700000000000, '{}', 0)")
                        db.execSQL("INSERT INTO vitals_records (id, visitId, bpSystolic, bpDiastolic, fundalHeight, haemoglobin, oedema, weight, pallor, temperature, pulseRate, fetalHeartRate, urineProtein, urineGlucose, anaemiaScreenResult, updatedAt, vectorClock, isSynced) VALUES ('vr2', 'v2', 130, 85, null, 9.2, 0, 55.0, 0, 98.6, null, null, null, null, 'Moderate', 1700000000000, '{}', 0)")
                        db.execSQL("INSERT INTO vitals_records (id, visitId, bpSystolic, bpDiastolic, fundalHeight, haemoglobin, oedema, weight, pallor, temperature, pulseRate, fetalHeartRate, urineProtein, urineGlucose, anaemiaScreenResult, updatedAt, vectorClock, isSynced) VALUES ('vr3', 'v3', 110, 70, null, 11.5, 0, 52.0, 0, 98.6, null, null, null, null, 'Normal', 1700000000000, '{}', 0)")
                    }
                })
                .build()
    }
}

