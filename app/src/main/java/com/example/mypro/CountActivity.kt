package com.example.mypro

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.NumberPicker
import android.widget.TextView
import android.widget.Toast

class CountActivity : AppCompatActivity() {
    private lateinit var numberPickerFlatType: NumberPicker
    private lateinit var etSquareMeters: EditText
    private lateinit var btnCalculate: Button
    private lateinit var back: Button

    private val flatTypes = arrayOf("1-комнатная", "2-комнатная", "3-комнатная", "Студия")
    private var selectedFlatTypeIndex = 0

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_count)

        numberPickerFlatType = findViewById(R.id.numberPicker)
        etSquareMeters = findViewById(R.id.etSquareMeters)
        btnCalculate = findViewById(R.id.btnCalculate)
        back = findViewById(R.id.back)

        setupNumberPicker()

        back.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        btnCalculate.setOnClickListener {
            val squareMetersStr = etSquareMeters.text.toString().trim()

            if (squareMetersStr.isEmpty()) {
                etSquareMeters.error = "Введите количество метров"
                return@setOnClickListener
            }

            try {
                val squareMeters = squareMetersStr.toDouble()
                val selectedType = flatTypes[selectedFlatTypeIndex]

                val intent = Intent(this, ResultActivity::class.java).apply {
                    putExtra("flatType", selectedType)
                    putExtra("squareMeters", squareMeters)
                }
                startActivity(intent)

            } catch (e: NumberFormatException) {
                etSquareMeters.error = "Введите корректное число"
            }
        }
    }

    private fun setupNumberPicker() {
        numberPickerFlatType.minValue = 0
        numberPickerFlatType.maxValue = flatTypes.size - 1
        numberPickerFlatType.displayedValues = flatTypes
        numberPickerFlatType.wrapSelectorWheel = false
        numberPickerFlatType.value = 0

        numberPickerFlatType.setOnValueChangedListener { _, _, newVal ->
            selectedFlatTypeIndex = newVal
        }
    }
}