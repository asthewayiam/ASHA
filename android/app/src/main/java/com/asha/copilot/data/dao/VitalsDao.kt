package com.asha.copilot.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.asha.copilot.data.entity.VitalsRecord

/**
 * Data-access object for the [VitalsRecord] entity.
 */
@Dao
interface VitalsDao {

    /** Inserts or replaces a vitals record. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(vitals: VitalsRecord)

    /** Updates an existing vitals row. */
    @Update
    suspend fun update(vitals: VitalsRecord)

    /**
     * Returns the vitals snapshot for a specific visit, or `null` if none
     * have been recorded yet.
     *
     * @param visitId UUID of the visit.
     */
    @Query("SELECT * FROM vitals_records WHERE visitId = :visitId LIMIT 1")
    suspend fun getVitalsForVisit(visitId: String): VitalsRecord?

    /**
     * Returns the **most recent** vitals for a patient by joining through the
     * visits table and ordering by visit date.
     *
     * Useful for the patient summary card on the dashboard.
     *
     * @param patientId UUID of the patient.
     */
    @Query(
        """
        SELECT vr.* FROM vitals_records vr
        INNER JOIN visits v ON vr.visitId = v.id
        WHERE v.patientId = :patientId
        ORDER BY v.visitDate DESC
        LIMIT 1
        """
    )
    suspend fun getLatestVitalsForPatient(patientId: String): VitalsRecord?

    /** Returns vitals records whose local mutations have not yet been synced. */
    @Query("SELECT * FROM vitals_records WHERE isSynced = 0")
    suspend fun getUnsyncedVitals(): List<VitalsRecord>
}

