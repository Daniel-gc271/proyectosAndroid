package com.example.ejer06_cafetera

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejer06_cafetera.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*val lista = mutableListOf<Cafe>()

        lista.add(Cafe("solo"))
        lista.add(Cafe("con leche"))
        lista.add(Cafe("cortado"))

        val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, lista)

        binding.spTipo.adapter = adaptador*/

        var azucar = false
        binding.cbAzucar.setOnCheckedChangeListener { button, bool ->
            Log.d("depurando", "El check esta activado? "+bool.toString())
            azucar = bool
        }
        binding.swEncendida.setOnCheckedChangeListener { button, bool ->
            Log.d("depurando", "El interruptor esta en la posicion: "+bool.toString())
            binding.bIniciar.isEnabled = bool
        }

        var tipo = ""

        binding.spTipo.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                tipo = (view as TextView).text.toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                TODO("Not yet implemented")
            }
        }

        var precio: Double = 0.0

        binding.bIniciar.setOnClickListener {
            precio += 1.0
            if (azucar){
                precio += 0.5
                binding.tvSeleccion.text = "Servido cafe "+tipo+" con extra de azucar."
            }else{
                binding.tvSeleccion.text = "Servido cafe "+tipo+" sin extra de azucar."
            }
            binding.tvPrecio.text = "Llega recaudado: "+precio.toString()+"€"
        }
    }
}