package com.example.kaigorodovmd_02_02

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val BtnStart = findViewById<Button>(R.id.BtnStart)

        BtnStart.setOnClickListener {
            val intent = Intent(this, Class.forName("com.example.kaigorodovmd_02_02.Second_activity"))
            startActivity(intent)
        }
    }
}