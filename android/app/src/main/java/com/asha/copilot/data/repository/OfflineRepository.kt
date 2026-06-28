package com.asha.copilot.data.repository

import android.content.Context
import android.util.Log
import com.asha.copilot.data.dao.PatientDao
import com.asha.copilot.data.dao.SyncQueueDao
import com.asha.copilot.data.dao.VisitDao
import com.asha.copilot.data.dao.VitalsDao
import com.asha.copilot.data.db.AppDatabase
import com.asha.copilot.data.entity.Patient
import com.asha.copilot.data.entity.SyncQueue
import com.asha.copilot.data.entity.Visit
import com.asha.copilot.data.entity.VitalsRecord
import com.asha.copilot.data.sync.SyncManager
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow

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
class OfflineRepository(context: Context) {

    private val db: AppDatabase = AppDatabase.getInstance(context)
    private val gson = Gson()

    val patients = PatientRepository(db.patientDao(), db.syncQueueDao(), gson)
    val visits = VisitRepository(db.visitDao(), db.vitalsDao(), db.syncQueueDao(), gson)

    companion object {
        private const val TAG = "OfflineRepository"
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  Patient repository
// ═══════════════════════════════════════════════════════════════════════════

/**
 * Repository for [Patient] CRUD operations.
 *
 * All public functions are **suspend** (one-shot) or return **Flow** (observable).
 * Every write is accompanied by a sync-queue insertion so changes propagate
 * when connectivity returns.
 */
class PatientRepository(
    private val patientDao: PatientDao,
    private val syncQueueDao: SyncQueueDao,
    private val gson: Gson
) {

    /**
     * Observable list of all patients ordered by risk priority.
     * Suitable for binding to a RecyclerView via `collectAsState` / `collect`.
     */
    fun observeAll(): Flow<List<Patient>> = patientDao.getAll()

    /** Fetches a single patient by UUID, or `null` if not found. */
    suspend fun getById(id: String): Patient? = patientDao.getById(id)

    /** Observable name-search results (SQLite LIKE). */
    fun searchByName(query: String): Flow<List<Patient>> =
        patientDao.searchByName(query)

    /** Observable village-filtered list. */
    fun getByVillage(village: String): Flow<List<Patient>> =
        patientDao.getByVillage(village)

    /** Observable high-risk patient list. */
    fun observeHighRisk(): Flow<List<Patient>> =
        patientDao.getHighRiskPatients()

    /** One-shot list of patients pending sync. */
    suspend fun getUnsynced(): List<Patient> =
        patientDao.getUnsyncedPatients()

    /**
     * Inserts (or upserts) a patient into Room and enqueues a sync item.
     *
     * @param patient the entity to persist.
     */
    suspend fun save(patient: Patient) {
        val updated = patient.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        patientDao.insert(updated)
        addToSyncQueue("PATIENT", updated.id, gson.toJson(updated))
    }

    /**
     * Updates an existing patient and enqueues a sync item.
     */
    suspend fun update(patient: Patient) {
        val updated = patient.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        patientDao.update(updated)
        addToSyncQueue("PATIENT", updated.id, gson.toJson(updated))
    }

    /** Deletes a patient (cascades to visits/vitals via FK). */
    suspend fun delete(patient: Patient) {
        patientDao.delete(patient)
        // Optionally enqueue a tombstone for server-side deletion.
    }

    // ── Sync-queue helper ───────────────────────────────────────────────

    private suspend fun addToSyncQueue(
        entityType: String,
        entityId: String,
        jsonPayload: String
    ) {
        val encrypted = SyncManager.encryptPayload(jsonPayload)
        syncQueueDao.insert(
            SyncQueue(
                entityType = entityType,
                entityId = entityId,
                payload = encrypted
            )
        )
    }
}

// ═══════════════════════════════════════════════════════════════════════════
//  Visit + Vitals repository
// ═══════════════════════════════════════════════════════════════════════════

/**
 * Repository for [Visit] and [VitalsRecord] CRUD operations.
 *
 * Visits and vitals are tightly coupled (1:1 relationship enforced by FK),
 * so they share a single repository to keep transaction boundaries clear.
 */
class VisitRepository(
    private val visitDao: VisitDao,
    private val vitalsDao: VitalsDao,
    private val syncQueueDao: SyncQueueDao,
    private val gson: Gson
) {

    // ── Visit operations ────────────────────────────────────────────────

    /**
     * Observable list of visits for a patient, newest first.
     */
    fun observeVisitsForPatient(patientId: String): Flow<List<Visit>> =
        visitDao.getVisitsForPatient(patientId)

    /** One-shot fetch of the N most recent visits globally. */
    suspend fun getRecentVisits(limit: Int = 20): List<Visit> =
        visitDao.getRecentVisits(limit)

    /** One-shot list of visits pending sync. */
    suspend fun getUnsyncedVisits(): List<Visit> =
        visitDao.getUnsyncedVisits()

    /**
     * Saves a visit and enqueues it for sync.
     */
    suspend fun saveVisit(visit: Visit) {
        val updated = visit.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        visitDao.insert(updated)
        addToSyncQueue("VISIT", updated.id, gson.toJson(updated))
    }

    /** Updates an existing visit and enqueues it for sync. */
    suspend fun updateVisit(visit: Visit) {
        val updated = visit.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        visitDao.update(updated)
        addToSyncQueue("VISIT", updated.id, gson.toJson(updated))
    }

    /** Deletes a visit (cascading to vitals via FK). */
    suspend fun deleteVisit(visit: Visit) {
        visitDao.delete(visit)
    }

    // ── Vitals operations ───────────────────────────────────────────────

    /** Returns the vitals for a specific visit, or `null`. */
    suspend fun getVitalsForVisit(visitId: String): VitalsRecord? =
        vitalsDao.getVitalsForVisit(visitId)

    /** Returns the latest vitals for a patient (across all visits). */
    suspend fun getLatestVitalsForPatient(patientId: String): VitalsRecord? =
        vitalsDao.getLatestVitalsForPatient(patientId)

    /**
     * Saves a vitals record and enqueues it for sync.
     */
    suspend fun saveVitals(vitals: VitalsRecord) {
        val updated = vitals.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        vitalsDao.insert(updated)
        addToSyncQueue("VITALS", updated.id, gson.toJson(updated))
    }

    /** Updates an existing vitals record and enqueues it for sync. */
    suspend fun updateVitals(vitals: VitalsRecord) {
        val updated = vitals.copy(
            updatedAt = System.currentTimeMillis(),
            isSynced = false
        )
        vitalsDao.update(updated)
        addToSyncQueue("VITALS", updated.id, gson.toJson(updated))
    }

    // ── Sync-queue helper ───────────────────────────────────────────────

    private suspend fun addToSyncQueue(
        entityType: String,
        entityId: String,
        jsonPayload: String
    ) {
        val encrypted = SyncManager.encryptPayload(jsonPayload)
        syncQueueDao.insert(
            SyncQueue(
                entityType = entityType,
                entityId = entityId,
                payload = encrypted
            )
        )
    }
}

