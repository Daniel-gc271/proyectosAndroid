package gregoriofer.local.ejem05_activities

import android.R
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import gregoriofer.local.ejem05_activities.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        */
        binding.button2.setOnClickListener {
            val texto: String = binding.tietTextoEnviar.text.toString()
            // Toast.makeText(this, "Dato enviado: $texto", Toast.LENGTH_SHORT).show()
            // Snackbar.make(binding.root, "Dato enviado: $texto", Toast.LENGTH_SHORT).show()
            Log.d("Depurando", texto)
            intent= Intent(this, ActividadSegundaria::class.java)

            val intent1 = Intent(this, ActividadSegundaria::class.java)
            intent1.putExtra("datoEnviado", texto) // Clave: "datoEnviado", Valor: texto
            startActivity(intent1)


            val intent2 = Intent(this, ActividadSegundaria::class.java)
            val informacion = Bundle()

            informacion.putString("datoEnviado", texto) // Se guarda el dato en el Bundle
            intent2.putExtra("datosBundle", informacion) // Se mete el Bundle en el Intent

            startActivity(intent2)


        }
    }
}