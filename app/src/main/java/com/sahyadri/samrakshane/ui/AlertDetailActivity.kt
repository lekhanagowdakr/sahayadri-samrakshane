package com.sahyadri.samrakshane.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sahyadri.samrakshane.databinding.ActivityAlertDetailBinding

class AlertDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAlertDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Alert Details"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val alertId = intent.getStringExtra("alert_id") ?: return
        // In a real app, retrieve from DB by ID
        binding.tvAlertId.text = "Alert ID: $alertId"
        binding.tvNote.text = "Full alert details would be loaded from local database using the ID above."
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
