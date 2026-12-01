package com.example.kaigorodovmd_02_02

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class ThirdActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        val tvFinalResult = findViewById<TextView>(R.id.tvFinalResult)
        val btnBack = findViewById<Button>(R.id.BtnBack)

        val resultText = intent.getStringExtra("EXTRA_RESULT")
        if (resultText != null) {
            tvFinalResult.text = resultText
        }

        btnBack.setOnClickListener{
            finish()
        }
    }
}