package com.sahyadri.samrakshane.data

import androidx.lifecycle.LiveData
import androidx.room.*
import com.sahyadri.samrakshane.model.Alert

@Dao
interface AlertDao {
    @Query("SELECT * FROM alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): LiveData<List<Alert>>

    @Query("SELECT * FROM alerts WHERE isSynced = 0")
    suspend fun getUnsyncedAlerts(): List<Alert>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: Alert)

    @Update
    suspend fun updateAlert(alert: Alert)

    @Delete
    suspend fun deleteAlert(alert: Alert)

    @Query("SELECT * FROM alerts WHERE id = :id")
    suspend fun getAlertById(id: String): Alert?
}
