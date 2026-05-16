package com.sahyadri.samrakshane.utils

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.sahyadri.samrakshane.data.AlertRepository
import com.sahyadri.samrakshane.data.AppDatabase

class SyncWorker(appContext: Context, workerParams: WorkerParameters) :
    CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val db = AppDatabase.getDatabase(applicationContext)
            val repo = AlertRepository(db.alertDao(), applicationContext)
            repo.syncPendingAlerts()
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}
