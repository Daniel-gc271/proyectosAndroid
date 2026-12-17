package com.example.ejem05_activities

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejem05_activities.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bEnviar.setOnClickListener {
            val dato=binding.tietDatoEnviar.text.toString()
            Log.d("depurando",dato)

            intent= Intent(this, SegundoActivity::class.java)

            // 1º forma: intent.putExtra("datoEnviado",dato)
            // startActivity(intent)
            // 2º foma podemos meter información más compleja.
            val informacion= Bundle()
            informacion.putString("datoEnviado",dato)

            intent.putExtra("datosBundle",informacion)

            startActivity(intent)


            //Toast.makeText(this,"Dato enviado: $dato",Toast.LENGTH_LONG).show()
            //Snackbar.make(binding.root,"Dato enviado: $dato",Snackbar.LENGTH_LONG).show()
        }


        var launcher: ActivityResultLauncher<Intent> = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            //punto de retorno al recuperar el dato
            if (result.resultCode == RESULT_OK) {
                val datoRecuperado = result.data?.getStringExtra("datoRetornado")
                Snackbar.make(binding.root, "Dato recuperado: $datoRecuperado", Snackbar.LENGTH_LONG).show()
            }
        }

        binding.bRecuperarDatos.setOnClickListener {
            intent = Intent(this, SegundoActivity::class.java)
            launcher.launch(intent)
        }








    }
}