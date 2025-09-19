package com.example.osmapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnDriver = findViewById<Button>(R.id.btnDriver)
        val btnPassenger = findViewById<Button>(R.id.btnPassenger)

        btnDriver.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            intent.putExtra("role", "driver")
            startActivity(intent)
        }

        btnPassenger.setOnClickListener {
            val intent = Intent(this, MapActivity::class.java)
            intent.putExtra("role", "passenger")
            startActivity(intent)
        }
    }
}
