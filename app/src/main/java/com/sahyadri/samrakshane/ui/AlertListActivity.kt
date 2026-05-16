package com.sahyadri.samrakshane.ui

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.sahyadri.samrakshane.databinding.ActivityAlertListBinding

class AlertListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAlertListBinding
    private val viewModel: AlertViewModel by viewModels()
    private lateinit var adapter: AlertAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "My Reports"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        adapter = AlertAdapter { alert ->
            val intent = Intent(this, AlertDetailActivity::class.java)
            intent.putExtra("alert_id", alert.id)
            startActivity(intent)
        }

        binding.rvAlerts.layoutManager = LinearLayoutManager(this)
        binding.rvAlerts.adapter = adapter

        viewModel.allAlerts.observe(this) { alerts ->
            adapter.submitList(alerts)
            binding.tvEmptyState.visibility = if (alerts.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.btnSync.setOnClickListener {
            viewModel.syncPendingAlerts()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
