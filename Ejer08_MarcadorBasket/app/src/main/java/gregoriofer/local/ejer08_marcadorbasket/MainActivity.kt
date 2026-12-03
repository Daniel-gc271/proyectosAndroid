package gregoriofer.local.ejer08_marcadorbasket

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TableRow
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import gregoriofer.local.ejer08_marcadorbasket.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    var dorsalAnotadorL: Int? = null
    var dorsalAnotadorV: Int? = null
    private var dorsalAnotador: Int? = null

    // Contadores para los puntos de cada equipo
    var puntosLocal: Int = 0
    var puntosVisitante: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Listener para el equipo Local: lee el texto del botón y lo suma
        val listenerLocal = View.OnClickListener { vista ->
            val boton = vista as Button
            val valor = boton.text.toString().toIntOrNull() ?: 0
            puntosLocal += valor
            // Ejemplo de uso: actualizar un TextView si lo tienes en tu XML
            // binding.tvPuntosLocal.text = puntosLocal.toString()
        }

        // 2. Listener para el equipo Visitante: lee el texto del botón y lo suma
        val listenerVisitante = View.OnClickListener { vista ->
            val boton = vista as Button
            val valor = boton.text.toString().toIntOrNull() ?: 0
            puntosVisitante += valor
            // binding.tvPuntosVisitante.text = puntosVisitante.toString()
        }

        // Generamos las dos listas de 14 botones
        val botonesLocal = ponerBotones(14, listenerLocal)
        val botonesVisitante = ponerBotones(14, listenerVisitante)

        // Construimos las 2 filas con 15 columnas (1 Label + 14 Botones)
        val filaLocal = crearFilaTabla("Local", botonesLocal)
        val filaVisitante = crearFilaTabla("Visitante", botonesVisitante)

        // Añadimos ambas filas al TableLayout de tu XML (asegúrate de darle el id 'tablaPuntos')
        binding.tablaPuntos.addView(filaLocal)
        binding.tablaPuntos.addView(filaVisitante)
    }

    private fun crearFilaTabla(etiqueta: String, botones: List<Button>): TableRow {
        val fila = TableRow(this)

        // Columna 1: Label del equipo
        val label = TextView(this).apply {
            text = etiqueta
            setPadding(16, 8, 16, 8)
        }
        fila.addView(label)

        // Columnas 2 a 15: Los 14 botones
        for (boton in botones) {
            fila.addView(boton)
        }

        return fila
    }

    fun ponerBotones(cantBtn: Int, listener: View.OnClickListener): MutableList<Button> {
        val listaBotones = mutableListOf<Button>()
        for (i in 1..cantBtn) {
            val boton = Button(this).apply {
                text = "$i"
                // Se pasa el listener directamente como parámetro, no dentro de { }
                setOnClickListener(listener)
            }
            // Es necesario añadir el botón creado a la lista antes de devolverla
            listaBotones.add(boton)
        }
        return listaBotones
    }
}
