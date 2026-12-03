package gregoriofer.local.ejem05_activities

import android.os.Bundle

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import gregoriofer.local.ejem05_activities.databinding.ActivityActividadSegundariaBinding


class ActividadSegundaria : AppCompatActivity() {
    lateinit var binding: ActivityActividadSegundariaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityActividadSegundariaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        */
        var  datoPasado = intent.getStringExtra("datoEnviado")
        val bundleRecibido = intent.getBundleExtra("datosBundle")
        datoPasado = bundleRecibido?.getString("datoEnviado")


        Snackbar.make(binding.root,"Dato recibido: ${datoPasado}", Snackbar.LENGTH_SHORT).show()
        binding.btnFinalizarActivity2.setOnClickListener {
            finish()
        }
    }
}