package com.example.shishusneh

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AiSuggestionActivity : AppCompatActivity() {

    private val suggestions = listOf(
        "Focus on Tummy Time" to "Your baby is at an age where strengthening neck muscles is key. Try 5 minutes of tummy time twice a day!",
        "Starting Solid Foods" to "It looks like your baby is nearing 6 months. Watch for signs of readiness like sitting up and showing interest in your food.",
        "Better Sleep Routine" to "To help with night waking, try a consistent 'dim-light' routine 30 minutes before the final feeding.",
        "Social Interaction" to "Baby is starting to mimic sounds! Try repeating the 'coos' your baby makes to encourage early speech development."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ai_suggestion)

        val titleText = findViewById<TextView>(R.id.aiTitle)
        val descText = findViewById<TextView>(R.id.aiDescription)
        val btn = findViewById<Button>(R.id.btnRefreshAi)

        btn.setOnClickListener {
            val randomChoice = suggestions.random()
            titleText.text = randomChoice.first
            descText.text = randomChoice.second
        }
    }
}