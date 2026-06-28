package com.asha.copilot.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.asha.copilot.data.entity.Patient
import kotlinx.coroutines.flow.Flow

/**
 * Data-access object for the [Patient] entity.
 *
 * All queries that return [Flow] are observable — the UI layer collects them
 * and automatically receives updates whenever the underlying table changes.
 */
@Dao
interface PatientDao {

    /**
     * Inserts or replaces a patient record.
     *
     * Uses [OnConflictStrategy.REPLACE] so an upsert from the sync layer
     * or a local edit both funnel through the same call.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(patient: Patient)

    /** Updates an existing patient row (matched by primary key). */
    @Update
    suspend fun update(patient: Patient)

    /** Deletes a patient (cascading to visits and vitals via FK). */
    @Delete
    suspend fun delete(patient: Patient)

    /**
     * Returns **all** patients ordered by clinical urgency:
     * HIGH-risk first, then MEDIUM, then LOW.
     *
     * The `CASE` expression maps the tier string to a sort-priority integer.
     */
    @Query(
        """
        SELECT * FROM patients
        ORDER BY
            CASE riskTier
                WHEN 'HIGH'   THEN 0
                WHEN 'MEDIUM' THEN 1
                WHEN 'LOW'    THEN 2
                ELSE 3
            END,
            updatedAt DESC
        """
    )
    fun getAll(): Flow<List<Patient>>

    /** Fetches a single patient by UUID. */
    @Query("SELECT * FROM patients WHERE id = :id LIMIT 1")
    suspend fun getById(id: String): Patient?

    /**
     * Full-text–like name search (uses SQLite `LIKE` with wildcard wrapping).
     *
     * @param query partial name string, e.g. "Priya".
     */
    @Query("SELECT * FROM patients WHERE fullName LIKE '%' || :query || '%'")
    fun searchByName(query: String): Flow<List<Patient>>

    /** Filters patients by village. */
    @Query("SELECT * FROM patients WHERE village = :village ORDER BY fullName ASC")
    fun getByVillage(village: String): Flow<List<Patient>>

    /** Returns only HIGH-risk patients, most-recently-updated first. */
    @Query("SELECT * FROM patients WHERE riskTier = 'HIGH' ORDER BY updatedAt DESC")
    fun getHighRiskPatients(): Flow<List<Patient>>

    /** Returns patients whose local mutations have not yet been synced. */
    @Query("SELECT * FROM patients WHERE isSynced = 0")
    suspend fun getUnsyncedPatients(): List<Patient>
}

