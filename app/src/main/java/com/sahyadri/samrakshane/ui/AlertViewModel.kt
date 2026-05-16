package com.sahyadri.samrakshane.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.sahyadri.samrakshane.data.AlertRepository
import com.sahyadri.samrakshane.data.AppDatabase
import com.sahyadri.samrakshane.model.Alert
import kotlinx.coroutines.launch

class AlertViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: AlertRepository
    val allAlerts: LiveData<List<Alert>>

    init {
        val alertDao = AppDatabase.getDatabase(application).alertDao()
        repository = AlertRepository(alertDao, application)
        allAlerts = repository.allAlerts
    }

    fun insertAlert(alert: Alert) = viewModelScope.launch {
        repository.insertAlert(alert)
    }

    fun syncPendingAlerts() = viewModelScope.launch {
        repository.syncPendingAlerts()
    }
}
