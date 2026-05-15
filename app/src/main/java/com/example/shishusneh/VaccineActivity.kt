package com.example.shishusneh

import android.content.Context
import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class VaccineActivity : AppCompatActivity() {

    private lateinit var container: LinearLayout
    private lateinit var progressBar: ProgressBar
    private lateinit var tvProgress: TextView

    // List of standard vaccines
    private val vaccineNames = listOf(
        "BCG (At Birth)", "Hep B (At Birth)", "OPV (At Birth)",
        "DTP (6 Weeks)", "IPV (6 Weeks)", "Rotavirus (6 Weeks)",
        "DTP (10 Weeks)", "IPV (10 Weeks)", "Hib (10 Weeks)",
        "Measles (9 Months)", "Vitamin A (9 Months)"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vaccine)

        container = findViewById(R.id.vaccineListContainer)
        progressBar = findViewById(R.id.vaccineProgress)
        tvProgress = findViewById(R.id.tvProgressLabel)

        setupVaccineList()
    }

    private fun setupVaccineList() {
        val sharedPref = getSharedPreferences("VaccineData", Context.MODE_PRIVATE)
        var completedCount = 0

        vaccineNames.forEach { name ->
            val cb = CheckBox(this)
            cb.text = name
            cb.textSize = 18f
            cb.setPadding(0, 20, 0, 20)

            // Load saved status
            val isChecked = sharedPref.getBoolean(name, false)
            cb.isChecked = isChecked
            if (isChecked) completedCount++

            cb.setOnCheckedChangeListener { _, checked ->
                sharedPref.edit().putBoolean(name, checked).apply()
                updateProgress()
            }

            container.addView(cb)
        }
        updateProgress()
    }

    private fun updateProgress() {
        val sharedPref = getSharedPreferences("VaccineData", Context.MODE_PRIVATE)
        var count = 0
        vaccineNames.forEach { if (sharedPref.getBoolean(it, false)) count++ }

        val percent = (count.toFloat() / vaccineNames.size.toFloat() * 100).toInt()
        progressBar.progress = percent
        tvProgress.text = "Overall Protection: $percent%"
    }
}