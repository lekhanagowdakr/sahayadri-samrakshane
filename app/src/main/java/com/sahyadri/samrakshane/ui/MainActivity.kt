package com.sahyadri.samrakshane.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sahyadri.samrakshane.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnReportAlert.setOnClickListener {
            startActivity(Intent(this, ReportAlertActivity::class.java))
        }

        binding.btnViewAlerts.setOnClickListener {
            startActivity(Intent(this, AlertListActivity::class.java))
        }

        binding.btnEducation.setOnClickListener {
            startActivity(Intent(this, EducationActivity::class.java))
        }
    }
}
