package gregoriofer.local.ejer14_contadormultipantalla

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.snackbar.Snackbar
import gregoriofer.local.ejer14_contadormultipantalla.databinding.ActivityMainBinding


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
        var contador:Int =0
        binding.btnReiniciar.setOnClickListener {
            contador= 0
            binding.textView.setText("Cuenta actual: $contador")
        }
        val intent: Intent = Intent(this, ActividadContador::class.java)
        val launcher: ActivityResultLauncher<Intent> = registerForActivityResult(
            ActivityResultContracts.StartActivityForResult()
        ) { result ->
            //punto de retorno al recuperar el dato
            if (result.resultCode == RESULT_OK) {
                contador =  result.data?.getIntExtra("contador",0) ?:0

                Snackbar.make(binding.root, "Contador recuperado: $contador", Snackbar.LENGTH_LONG).show()
            }
        }
        binding.btnIrAContar.setOnClickListener {
            intent.putExtra("contador", contador)
            launcher.launch(intent)


        }

    }
}