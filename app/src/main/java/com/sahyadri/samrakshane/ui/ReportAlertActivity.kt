package com.sahyadri.samrakshane.ui

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.net.Uri
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.*
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.sahyadri.samrakshane.R
import com.sahyadri.samrakshane.databinding.ActivityReportAlertBinding
import com.sahyadri.samrakshane.model.Alert
import com.sahyadri.samrakshane.model.AlertType
import java.io.File
import java.util.UUID
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class ReportAlertActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportAlertBinding
    private val viewModel: AlertViewModel by viewModels()
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var cameraExecutor: ExecutorService

    private var imageCapture: ImageCapture? = null
    private var capturedPhotoPath: String? = null
    private var currentLatitude: Double = 0.0
    private var currentLongitude: Double = 0.0

    private val requestPermissionsLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val cameraGranted = permissions[Manifest.permission.CAMERA] ?: false
            val locationGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] ?: false
            if (cameraGranted) startCamera()
            if (locationGranted) fetchLocation()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportAlertBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Report Ecological Alert"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        cameraExecutor = Executors.newSingleThreadExecutor()
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        setupAlertTypeSpinner()
        checkAndRequestPermissions()

        binding.btnCapturePhoto.setOnClickListener { takePhoto() }
        binding.btnSubmitAlert.setOnClickListener { submitAlert() }
    }

    private fun setupAlertTypeSpinner() {
        val alertTypes = listOf("Forest Fire", "Landslide", "Illegal Tree Cutting", "Wildlife Sighting")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, alertTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerAlertType.adapter = adapter
    }

    private fun checkAndRequestPermissions() {
        val permissions = mutableListOf<String>()
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {
            permissions.add(Manifest.permission.CAMERA)
        } else {
            startCamera()
        }
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {
            permissions.add(Manifest.permission.ACCESS_FINE_LOCATION)
        } else {
            fetchLocation()
        }
        if (permissions.isNotEmpty()) {
            requestPermissionsLauncher.launch(permissions.toTypedArray())
        }
    }

    private fun startCamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)
        cameraProviderFuture.addListener({
            val cameraProvider = cameraProviderFuture.get()
            val preview = Preview.Builder().build().also {
                it.setSurfaceProvider(binding.viewFinder.surfaceProvider)
            }
            imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MAXIMIZE_QUALITY)
                .build()
            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            try {
                cameraProvider.unbindAll()
                cameraProvider.bindToLifecycle(this, cameraSelector, preview, imageCapture)
            } catch (e: Exception) {
                Toast.makeText(this, "Camera failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }, ContextCompat.getMainExecutor(this))
    }

    private fun fetchLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            == PackageManager.PERMISSION_GRANTED) {
            fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, null)
                .addOnSuccessListener { location: Location? ->
                    location?.let {
                        currentLatitude = it.latitude
                        currentLongitude = it.longitude
                        binding.tvGpsCoordinates.text =
                            "GPS: %.6f, %.6f".format(it.latitude, it.longitude)
                    }
                }
        }
    }

    private fun takePhoto() {
        val imageCapture = imageCapture ?: return
        val photoFile = File(cacheDir, "alert_${UUID.randomUUID()}.jpg")
        val outputOptions = ImageCapture.OutputFileOptions.Builder(photoFile).build()

        imageCapture.takePicture(outputOptions, ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    capturedPhotoPath = photoFile.absolutePath
                    binding.tvPhotoStatus.text = "✓ Photo captured"
                    Toast.makeText(this@ReportAlertActivity, "Photo captured!", Toast.LENGTH_SHORT).show()
                    fetchLocation() // Refresh GPS on capture
                }
                override fun onError(exception: ImageCaptureException) {
                    Toast.makeText(this@ReportAlertActivity,
                        "Photo capture failed: ${exception.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun submitAlert() {
        val alertTypeIndex = binding.spinnerAlertType.selectedItemPosition
        val alertType = AlertType.values()[alertTypeIndex]
        val description = binding.etDescription.text.toString().trim()
        val reporterName = binding.etReporterName.text.toString().trim().ifEmpty { "Anonymous" }

        if (description.isEmpty()) {
            binding.etDescription.error = "Please describe the alert"
            return
        }

        if (currentLatitude == 0.0 && currentLongitude == 0.0) {
            Toast.makeText(this, "Fetching GPS coordinates, please wait...", Toast.LENGTH_SHORT).show()
            fetchLocation()
            return
        }

        val alert = Alert(
            alertType = alertType,
            latitude = currentLatitude,
            longitude = currentLongitude,
            photoPath = capturedPhotoPath,
            description = description,
            reporterName = reporterName
        )

        viewModel.insertAlert(alert)
        Toast.makeText(this, "Alert reported! Will sync when connected.", Toast.LENGTH_LONG).show()
        finish()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
        cameraExecutor.shutdown()
    }
}
