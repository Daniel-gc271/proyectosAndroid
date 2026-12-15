package com.example.ejer08_repasocreacioncomponentesentiempodeejecucion

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.ejer08_repasocreacioncomponentesentiempodeejecucion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    var puntosLocal = 0
    var puntosVisitante = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        crearBotones(binding.llLocales, 4, 14, true)
        crearBotones(binding.llVisitantes, 4, 14, false)
    }

    fun crearBotones(fila: LinearLayout, primero: Int, ultimo: Int, esLocal: Boolean) {
        for (dorsal in primero..ultimo) {
            val boton = Button(this)
            boton.text = dorsal.toString()
            boton.minWidth = 0
            boton.minimumWidth = 0
            boton.setOnClickListener { sumarPuntos(esLocal) }
            fila.addView(boton)
        }
    }

    fun sumarPuntos(esLocal: Boolean) {
        val puntos = when (binding.rgPuntos.checkedRadioButtonId) {
            binding.rbTiroLibre.id -> 1
            binding.rbCanasta.id -> 2
            else -> 3
        }

        if (esLocal) {
            puntosLocal += puntos
        } else {
            puntosVisitante += puntos
        }

        binding.tvMarcador.text = "Local:${puntosLocal}Visitante:${puntosVisitante}"
    }
}
