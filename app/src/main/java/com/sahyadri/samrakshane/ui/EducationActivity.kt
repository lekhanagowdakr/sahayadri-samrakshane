package com.sahyadri.samrakshane.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.sahyadri.samrakshane.databinding.ActivityEducationBinding

class EducationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEducationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEducationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.title = "Eco-Sensitive Zone Tips"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val tips = """
            🌿 ECO-SENSITIVE ZONE GUIDELINES

            1. 🔥 Forest Fire Prevention
               • Never light campfires during dry season
               • Report smoke immediately using this app
               • Keep a 50m safety distance from fire

            2. 🌊 Landslide Safety
               • Avoid steep slopes during monsoon
               • Watch for cracks in hillsides
               • Evacuate immediately if ground moves

            3. 🪓 Stop Illegal Logging
               • Document with photos and GPS
               • Do not confront loggers directly
               • Report via this app immediately

            4. 🐾 Wildlife Sighting Protocol
               • Maintain safe distance (>50m)
               • Do not feed wild animals
               • Use this app to track movement

            5. 🌱 General Rules
               • Take only photographs, leave only footprints
               • Carry out all waste
               • Stay on marked trails only
               • No plastic in forest zones

            ℹ️ The Western Ghats are India's "Water Tower" -
            home to 5,000+ flowering plants, 139 mammal species,
            and source of rivers for 245 million people.
            PROTECT IT!
        """.trimIndent()

        binding.tvEducationContent.text = tips
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
