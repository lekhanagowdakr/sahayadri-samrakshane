package com.sahyadri.samrakshane.data

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.LiveData
import com.google.firebase.firestore.FirebaseFirestore
import com.sahyadri.samrakshane.model.Alert
import com.sahyadri.samrakshane.model.AlertStatus
import com.sahyadri.samrakshane.model.AlertType
import kotlinx.coroutines.tasks.await

class AlertRepository(private val alertDao: AlertDao, private val context: Context) {

    private val firestore = FirebaseFirestore.getInstance()
    private val alertsCollection = firestore.collection("alerts")

    val allAlerts: LiveData<List<Alert>> = alertDao.getAllAlerts()

    suspend fun insertAlert(alert: Alert) {
        alertDao.insertAlert(alert)
        if (isNetworkAvailable()) {
            syncAlertToFirebase(alert)
        }
    }

    private suspend fun syncAlertToFirebase(alert: Alert) {
        try {
            val data = hashMapOf(
                "id" to alert.id,
                "alertType" to alert.alertType.name,
                "status" to alert.status.name,
                "latitude" to alert.latitude,
                "longitude" to alert.longitude,
                "description" to alert.description,
                "reporterName" to alert.reporterName,
                "timestamp" to alert.timestamp,
                "photoPath" to alert.photoPath
            )
            val docRef = alertsCollection.add(data).await()
            alertDao.updateAlert(alert.copy(isSynced = true, firebaseId = docRef.id))
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    suspend fun syncPendingAlerts() {
        val unsyncedAlerts = alertDao.getUnsyncedAlerts()
        unsyncedAlerts.forEach { syncAlertToFirebase(it) }
    }

    private fun isNetworkAvailable(): Boolean {
        val connectivityManager =
            context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}
