package com.example.shishusneh

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class DailyLogActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daily_log)

        val etNote = findViewById<EditText>(R.id.etLogNote)
        val btnSave = findViewById<Button>(R.id.btnSaveLog)
        val tvLastLog = findViewById<TextView>(R.id.tvLastLog)

        btnSave.setOnClickListener {
            val note = etNote.text.toString()
            if (note.isNotEmpty()) {
                val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
                val finalEntry = "[$currentTime] $note"

                // For now, let's just show it on the screen
                tvLastLog.text = "Latest Activity: \n$finalEntry"

                etNote.text.clear()
                Toast.makeText(this, "Logged successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}