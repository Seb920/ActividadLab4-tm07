package com.example.actividad

import android.os.Bundle
import android.view.View
import android.widget.TimePicker
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Actividad2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad2)

        val timePicker = findViewById<TimePicker>(R.id.timePicker)
        timePicker.setIs24HourView(true)

        val button = findViewById<View>(R.id.btnConfigurar)
        button.setOnClickListener {
            val hour = timePicker.currentHour
            val minute = timePicker.currentMinute
            Toast.makeText(this, "Hora seleccionada: $hour:$minute", Toast.LENGTH_SHORT).show()
        }
    }
}