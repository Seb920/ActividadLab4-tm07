package com.example.actividad

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import androidx.appcompat.app.AppCompatActivity

class Actividad1 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividad1)

        // Datos de ejemplo para el AutoCompleteTextView
        val presidents = arrayOf(
            "José Luis Bustamante", "Zenón Noriega", "Manuel Odriá", "Manuel Prado",
            "Fco Morales Bermúdez", "Fernando Belaunde", "Alberto Fujimori",
            "Valentín Paniagua", "Alejandro Toledo", "Alan García", "Pedro Pablo Kuczynski",
            "Martín Alberto Vizcarra", "Pedro Castillo Terrones", "Dina Boluarte Zegarra", "Jose Jeri Ore"
        )

        // Configuración del AutoCompleteTextView
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, presidents)
        val textView = findViewById<AutoCompleteTextView>(R.id.txtPresidentes)
        textView.threshold = 3
        textView.setAdapter(adapter)
    }
}