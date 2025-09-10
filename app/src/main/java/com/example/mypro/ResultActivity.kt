package com.example.mypro

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class ResultActivity : AppCompatActivity() {

    private lateinit var tvFlatType: TextView
    private lateinit var tvSquareMeters: TextView
    private lateinit var tvResult: TextView
    private lateinit var btnRegister: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        tvFlatType = findViewById(R.id.tvFlatType)
        tvSquareMeters = findViewById(R.id.tvSquareMeters)
        tvResult = findViewById(R.id.tvResult)
        btnRegister = findViewById(R.id.btnRegister)

        val flatType = intent.getStringExtra("flatType") ?: ""
        val squareMeters = intent.getDoubleExtra("squareMeters", 0.0)

        val costPerMeter = 100000.0
        val totalCost = calculateCost(flatType, squareMeters, costPerMeter)

        tvFlatType.text = "Тип квартиры: $flatType"
        tvSquareMeters.text = "Площадь: ${squareMeters}м²"
        tvResult.text = "Стоимость: ${"%.2f".format(totalCost)} тыс. руб."

        btnRegister.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }


    }

    private fun calculateCost(flatType: String, squareMeters: Double, costPerMeter: Double): Double {
        val coefficient = when (flatType) {
            "1-комнатная" -> 1.4
            "2-комнатная" -> 1.0
            "3-комнатная" -> 0.8
            "Студия" -> 1.1
            else -> 1.0
        }
        return costPerMeter * squareMeters * coefficient
    }
}