package com.example.actividad

import android.os.Bundle
import android.view.View
import android.widget.DatePicker
import android.widget.TimePicker
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Actividad3 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad3)

        val datePicker = findViewById<DatePicker>(R.id.datePicker)
        val timePicker = findViewById<TimePicker>(R.id.timePicker)

        val button = findViewById<View>(R.id.btnConfigurar)
        button.setOnClickListener {
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year
            val hour = timePicker.currentHour
            val minute = timePicker.currentMinute

            Toast.makeText(
                this,
                "Fecha seleccionada: $day/$month/$year, Hora: $hour:$minute",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}