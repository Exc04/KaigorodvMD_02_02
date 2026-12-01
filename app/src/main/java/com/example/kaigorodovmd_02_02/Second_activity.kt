package com.example.kaigorodovmd_02_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import kotlin.math.*

class Second_activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val spinner = findViewById<Spinner>(R.id.SpinnerFigure)
        val etInput = findViewById<EditText>(R.id.etInput)
        val btnCalc = findViewById<Button>(R.id.btncalcs)

        val figureList = arrayOf("Круг", "Равнобедренный треугольник")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, figureList)

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btnCalc.setOnClickListener {
            val selectedFigure= spinner.selectedItem.toString()
            val inputText = etInput.text.toString()

            if (inputText == "" || inputText == "") {
                Toast.makeText(this, "Введите число!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var inputValue: Double? = null
            try {
                inputValue = java.lang.Double.parseDouble(inputText)
            } catch (e: Exception) {

            }
            if (inputValue == null || inputValue <= 0) {
                Toast.makeText(this, "Введите корректное положительное число", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var resultText = ""
            when (selectedFigure) {
                "Круг" -> {
                    val r = inputValue / (2 * Math.PI)
                    val roundedR = Math.round(r * 100.0) / 100.0
                    resultText = "Радиус (R) = $roundedR"
                }
                "Равнобедренный треугольник" -> {
                    val p = 2 * inputValue + 5.0
                    val roundedP = Math.round(p * 100.0) / 100.0
                    resultText = "Периметр (P) = $roundedP"
                }
            }

            val intent = Intent(this, Class.forName("com.example.kaigorodovmd_02_02.ThirdActivity"))

            intent.putExtra("EXTRA_RESULT", resultText)
            startActivity(intent)
        }
    }
}