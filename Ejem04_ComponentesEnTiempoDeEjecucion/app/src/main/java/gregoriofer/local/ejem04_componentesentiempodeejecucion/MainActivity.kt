package gregoriofer.local.ejem04_componentesentiempodeejecucion

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import gregoriofer.local.ejem04_componentesentiempodeejecucion.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val textView: TextView = TextView(this)
        textView.text="Hola en ejecucion"
        binding.llPrincipal.addView(textView)

        val boton: Button = Button(this)
        boton.text="aprieta esta"
        binding.llPrincipal.addView(boton)

        val editText: EditText = EditText(this)
        editText.hint ="Editame"
        binding.llPrincipal.addView(editText)

        /*
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        */

    }
}