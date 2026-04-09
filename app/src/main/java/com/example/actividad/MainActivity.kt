package com.example.actividad

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botón para Actividad 1
        val btnActividad1: Button = findViewById(R.id.btnActividad1)
        btnActividad1.setOnClickListener {
            val intent = Intent(this, Actividad1::class.java)
            startActivity(intent)
        }

        // Botón para Actividad 2
        val btnActividad2: Button = findViewById(R.id.btnActividad2)
        btnActividad2.setOnClickListener {
            val intent = Intent(this, Actividad2::class.java)
            startActivity(intent)
        }

        // Botón para Actividad 3
        val btnActividad3: Button = findViewById(R.id.btnActividad3)
        btnActividad3.setOnClickListener {
            val intent = Intent(this, Actividad3::class.java)
            startActivity(intent)
        }
    }
}