package com.example.shishusneh

import android.content.Context
import android.os.Bundle
import android.widget.CheckBox
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MilestonesFinalActivity : AppCompatActivity() {

    private val milestones = listOf(
        "First Social Smile (2 Months)",
        "Holding Head Up (4 Months)",
        "Sitting Without Support (6 Months)",
        "Responding to Name (9 Months)",
        "First Steps (12 Months)",
        "Saying First Word (12 Months)"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mile_stones)

        val container = findViewById<LinearLayout>(R.id.milestoneContainer)
        val sharedPref = getSharedPreferences("MilestonePrefs", Context.MODE_PRIVATE)

        container?.let { layout ->
            milestones.forEach { name ->
                val cb = CheckBox(this)
                cb.text = name
                cb.textSize = 18f
                cb.setPadding(16, 24, 16, 24)
                cb.isChecked = sharedPref.getBoolean(name, false)
                cb.setOnCheckedChangeListener { _, isChecked ->
                    sharedPref.edit().putBoolean(name, isChecked).apply()
                }
                layout.addView(cb)
            }
        }
    }
}