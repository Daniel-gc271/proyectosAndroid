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

    var puntosLocal: Int = 0
    var puntosVisitante: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Listener Local: guarda dorsal y suma 1, 2 o 3 según el RadioButton activo
        val listenerLocal = View.OnClickListener { vista ->
            val boton = vista as Button
            dorsalAnotadorL = boton.text.toString().toIntOrNull()
            dorsalAnotador = dorsalAnotadorL

            puntosLocal += obtenerPuntosSeleccionados()
            binding.tvPuntosLocal.text = "Puntos Local: $puntosLocal"
        }

        // Listener Visitante: guarda dorsal y suma 1, 2 o 3 según el RadioButton activo
        val listenerVisitante = View.OnClickListener { vista ->
            val boton = vista as Button
            dorsalAnotadorV = boton.text.toString().toIntOrNull()
            dorsalAnotador = dorsalAnotadorV

            puntosVisitante += obtenerPuntosSeleccionados()
            binding.tvPuntosVisitante.text = "Puntos Visitante: $puntosVisitante"
        }

        // Creación de los 14 botones por equipo
        val botonesLocal = ponerBotones(14, listenerLocal)
        val botonesVisitante = ponerBotones(14, listenerVisitante)

        // Creación de las 2 filas con 15 columnas (1 Label + 14 Botones)
        binding.tablaPuntos.addView(crearFilaTabla("Local", botonesLocal))
        binding.tablaPuntos.addView(crearFilaTabla("Visitante", botonesVisitante))
    }

    private fun obtenerPuntosSeleccionados(): Int {
        return when (binding.rgTipoPunto.checkedRadioButtonId) {
            R.id.rbTiroLibre -> 1
            R.id.rbCanasta -> 2
            R.id.rbTriple -> 3
            else -> 0
        }
    }

    private fun crearFilaTabla(etiqueta: String, botones: List<Button>): TableRow {
        val fila = TableRow(this)

        // Columna 1: Label
        val label = TextView(this).apply {
            text = etiqueta
            setPadding(16, 8, 16, 8)
        }
        fila.addView(label)

        // Columnas 2 a 15: Botones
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
                setOnClickListener(listener)
            }
            listaBotones.add(boton)
        }
        return listaBotones
    }
}
