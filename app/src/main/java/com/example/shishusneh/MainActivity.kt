package com.example.shishusneh

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Enable Edge-to-Edge for a modern look
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 2. Fix padding for system bars
        val mainView = findViewById<android.view.View>(R.id.main_layout_id)
        mainView?.let {
            ViewCompat.setOnApplyWindowInsetsListener(it) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }

        // 3. Setup the Growth Card Click
        val growthCard = findViewById<CardView>(R.id.cardGrowth)
        growthCard?.setOnClickListener {
            val intent = Intent(this, GrowthTrackerActivity::class.java)
            startActivity(intent)
        }

        // 4. Setup the Vaccine Card Click
        val vaccineCard = findViewById<CardView>(R.id.cardVaccine)
        vaccineCard?.setOnClickListener {
            val intent = Intent(this, VaccineActivity::class.java)
            startActivity(intent)
        }

        // 5. Setup the Daily Log Card Click
        val logCard = findViewById<CardView>(R.id.cardDailyLog)
        logCard?.setOnClickListener {
            val intent = Intent(this, DailyLogActivity::class.java)
            startActivity(intent)
        }

        // 6. Setup the Milestones Card Click
        val milestoneCard = findViewById<CardView>(R.id.cardMilestones)
        milestoneCard?.setOnClickListener {
            val intent = Intent(this, MilestonesFinalActivity::class.java)
            startActivity(intent)
        }

        // 7. NEW: Setup the AI Suggestion Card Click
        val aiCard = findViewById<CardView>(R.id.cardAi)
        aiCard?.setOnClickListener {
            val intent = Intent(this, AiSuggestionActivity::class.java)
            startActivity(intent)
        }
    }
}