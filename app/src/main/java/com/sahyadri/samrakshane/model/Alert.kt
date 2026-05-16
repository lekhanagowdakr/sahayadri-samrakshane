package com.sahyadri.samrakshane.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

enum class AlertType {
    FOREST_FIRE,
    LANDSLIDE,
    ILLEGAL_TREE_CUTTING,
    WILDLIFE_SIGHTING
}

enum class AlertStatus {
    REPORTED,
    VERIFIED,
    TEAM_DISPATCHED
}

@Entity(tableName = "alerts")
data class Alert(
    @PrimaryKey
    val id: String = java.util.UUID.randomUUID().toString(),
    val alertType: AlertType = AlertType.FOREST_FIRE,
    val status: AlertStatus = AlertStatus.REPORTED,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val photoPath: String? = null,
    val description: String = "",
    val reporterName: String = "Anonymous",
    val timestamp: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false,
    val firebaseId: String? = null
)
