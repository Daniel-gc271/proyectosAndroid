package com.example.ejem05_activities

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import com.example.ejem05_activities.databinding.ActivitySegundoBinding
import com.google.android.material.snackbar.Snackbar

class SegundoActivity : AppCompatActivity() {

    lateinit var binding: ActivitySegundoBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivitySegundoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //1º forma recibir datos: val datoPasado= intent.getStringExtra("datoEnviado")
        val datoPasado= intent.getBundleExtra("datosBundle")?.getString("datoEnviado")
        Snackbar.make(binding.root,"Dato recibido: $datoPasado",Snackbar.LENGTH_LONG).show()

        binding.bFinalizarActivity2.setOnClickListener {
            finish()
        }
        binding.btnRetornarValor.setOnClickListener {
            intent.putExtra("datoRetornado", binding.tietDatoDevolver.text.toString())
            setResult(RESULT_OK,intent)
            finish()
        }
    }
}