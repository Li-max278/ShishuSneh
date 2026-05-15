package com.example.shishusneh

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet

class GrowthTrackerActivity : AppCompatActivity() {

    private lateinit var chart: LineChart
    private val weightList = mutableListOf<Entry>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_growth_tracker)

        chart = findViewById(R.id.growthChart)
        val etWeight = findViewById<EditText>(R.id.etWeight)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // 1. Load any previously saved data immediately
        loadData()

        // 2. Set up the button click
        btnSave.setOnClickListener {
            val weightStr = etWeight.text.toString()

            if (weightStr.isNotEmpty()) {
                val weight = weightStr.toFloat()

                // Add new point (X = next month, Y = weight)
                val nextMonth = (weightList.size + 1).toFloat()
                weightList.add(Entry(nextMonth, weight))

                // Update the chart and Save to memory
                updateChart()
                saveData()

                etWeight.text.clear() // Clear input box
                Toast.makeText(this, "Weight Saved!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter weight", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateChart() {
        if (weightList.isEmpty()) return

        val dataSet = LineDataSet(weightList, "Baby Weight (kg)")
        dataSet.color = Color.parseColor("#4CAF50") // Matching your green button
        dataSet.setCircleColor(Color.parseColor("#4CAF50"))
        dataSet.lineWidth = 3f
        dataSet.valueTextSize = 10f
        dataSet.setDrawFilled(true) // Makes it look professional
        dataSet.fillColor = Color.parseColor("#E8F5E9")

        chart.data = LineData(dataSet)
        chart.animateX(500)
        chart.invalidate() // Refresh
    }

    private fun saveData() {
        val sharedPref = getSharedPreferences("BabyData", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()

        // We save the weights as a string separated by commas (e.g., "3.5,4.2,5.1")
        val weightString = weightList.joinToString(",") { it.y.toString() }
        editor.putString("weight_history", weightString)
        editor.apply()
    }

    private fun loadData() {
        val sharedPref = getSharedPreferences("BabyData", Context.MODE_PRIVATE)
        val savedWeights = sharedPref.getString("weight_history", "")

        if (!savedWeights.isNullOrEmpty()) {
            val weights = savedWeights.split(",")
            weights.forEachIndexed { index, s ->
                weightList.add(Entry((index + 1).toFloat(), s.toFloat()))
            }
            updateChart()
        } else {
            chart.setNoDataText("No growth data recorded yet")
        }
    }
}