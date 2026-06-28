package com.asha.copilot.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.asha.copilot.data.entity.Visit
import kotlinx.coroutines.flow.Flow

/**
 * Data-access object for the [Visit] entity.
 */
@Dao
interface VisitDao {

    /** Inserts or replaces a visit record. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(visit: Visit)

    /** Updates an existing visit row. */
    @Update
    suspend fun update(visit: Visit)

    /** Deletes a visit (cascading to its vitals via FK). */
    @Delete
    suspend fun delete(visit: Visit)

    /**
     * Observable list of visits for a given patient, newest first.
     *
     * @param patientId UUID of the patient.
     */
    @Query("SELECT * FROM visits WHERE patientId = :patientId ORDER BY visitDate DESC")
    fun getVisitsForPatient(patientId: String): Flow<List<Visit>>

    /**
     * One-shot fetch of the most recent visits across **all** patients.
     *
     * @param limit maximum number of rows to return.
     */
    @Query("SELECT * FROM visits ORDER BY visitDate DESC LIMIT :limit")
    suspend fun getRecentVisits(limit: Int): List<Visit>

    /** Returns visits whose local mutations have not yet been synced. */
    @Query("SELECT * FROM visits WHERE isSynced = 0")
    suspend fun getUnsyncedVisits(): List<Visit>
}

