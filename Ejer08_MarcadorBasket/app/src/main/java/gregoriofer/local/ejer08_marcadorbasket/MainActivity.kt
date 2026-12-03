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
    var dorsalAnotadorL: Int?= null
    var dorsalAnotadorV: Int?= null
    private var dorsalAnotador : Int? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
        

    }

    fun ponerBotones(cantBtn: Int,listener: View.OnClickListener): MutableList<Button> {
        val listaBotones = mutableListOf<Button>()
        for (i in 1..14) {
            val boton = Button(this)
            boton.apply {
                text="${i}"
                setOnClickListener { listener }
            }
        }

            return listaBotones
    }
}