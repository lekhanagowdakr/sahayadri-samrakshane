package com.sahyadri.samrakshane.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sahyadri.samrakshane.databinding.ItemAlertBinding
import com.sahyadri.samrakshane.model.Alert
import com.sahyadri.samrakshane.model.AlertStatus
import com.sahyadri.samrakshane.model.AlertType
import java.text.SimpleDateFormat
import java.util.*

class AlertAdapter(private val onItemClick: (Alert) -> Unit) :
    ListAdapter<Alert, AlertAdapter.AlertViewHolder>(AlertDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AlertViewHolder {
        val binding = ItemAlertBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AlertViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AlertViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AlertViewHolder(private val binding: ItemAlertBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(alert: Alert) {
            val alertTypeText = when (alert.alertType) {
                AlertType.FOREST_FIRE -> "🔥 Forest Fire"
                AlertType.LANDSLIDE -> "⛰️ Landslide"
                AlertType.ILLEGAL_TREE_CUTTING -> "🪓 Illegal Tree Cutting"
                AlertType.WILDLIFE_SIGHTING -> "🐾 Wildlife Sighting"
            }
            binding.tvAlertType.text = alertTypeText
            binding.tvDescription.text = alert.description
            binding.tvGps.text = "%.4f, %.4f".format(alert.latitude, alert.longitude)

            val statusText = when (alert.status) {
                AlertStatus.REPORTED -> "📋 Reported"
                AlertStatus.VERIFIED -> "✅ Verified"
                AlertStatus.TEAM_DISPATCHED -> "🚁 Team Dispatched"
            }
            binding.tvStatus.text = statusText

            val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
            binding.tvTimestamp.text = sdf.format(Date(alert.timestamp))
            binding.tvSyncStatus.text = if (alert.isSynced) "✓ Synced" else "⏳ Pending sync"

            binding.root.setOnClickListener { onItemClick(alert) }
        }
    }

    class AlertDiffCallback : DiffUtil.ItemCallback<Alert>() {
        override fun areItemsTheSame(oldItem: Alert, newItem: Alert) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Alert, newItem: Alert) = oldItem == newItem
    }
}
