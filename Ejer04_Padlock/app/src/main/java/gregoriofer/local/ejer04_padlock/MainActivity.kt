package gregoriofer.local.ejer04_padlock

import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.inputmethod.InputBinding
import android.widget.Button
import android.widget.TableLayout
import android.widget.TableRow
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import gregoriofer.local.ejer04_padlock.databinding.ActivityMainBinding
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    val arrayfotones = mutableListOf<Button>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        /**
         * ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
         *             val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
         *             v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
         *             insets
         *         }
         * */

        binding.checkBox.setOnCheckedChangeListener { _, bool ->
             binding.editTextTextPassword.transformationMethod = if (bool) {
                 HideReturnsTransformationMethod.getInstance()
            } else {
                 PasswordTransformationMethod.getInstance()
            }
            binding.editTextTextPassword.setSelection( binding.editTextTextPassword.text.length)
        }

        barajarBotones()

        val fila1 = TableRow(this).apply {
            layoutParams = TableLayout.LayoutParams(
                TableLayout.LayoutParams.MATCH_PARENT,
                TableLayout.LayoutParams.WRAP_CONTENT
            )
        }
        val fila2 = TableRow(this).apply {
            layoutParams = TableLayout.LayoutParams(
                TableLayout.LayoutParams.MATCH_PARENT,
                TableLayout.LayoutParams.WRAP_CONTENT
            )
        }

        val botonesPorFila = 5
        var contador = 0

        while (arrayfotones.isNotEmpty()) {
            val indiceAleatorio = Random.nextInt(arrayfotones.size)
            val botonElegido = arrayfotones.removeAt(indiceAleatorio)

            if (contador < botonesPorFila) {
                fila1.addView(botonElegido)
            } else {
                fila2.addView(botonElegido)
            }
            contador++
        }

        binding.TableBotonera.addView(fila1)
        binding.TableBotonera.addView(fila2)

    }
    
    fun appendearContraseña(numeroPulsado: String) {
        val contraseñaActual = binding.editTextTextPassword.text.toString() + numeroPulsado
        binding.editTextTextPassword.setText(contraseñaActual)
    }
    fun barajarBotones(): Unit {

        for (i in 0..9) {
            val boton = Button(this).apply {
                //Aplica esas propiedades
                text = i.toString()
                setOnClickListener {
                    appendearContraseña(text.toString())
                    barajarBotones()
                }
            }
            arrayfotones.add(boton)
        }
    }
}