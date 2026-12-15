package com.example.ejer11_listviewnopersonalizado

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejer11_listviewnopersonalizado.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val listaProd= mutableListOf<Producto>();
        listaProd.add(Producto("Producto 1", 10.0))
        listaProd.add(Producto("Producto 2", 13.5))
        val adaptador= ArrayAdapter(this, android.R.layout.simple_list_item_1,listaProd)
        binding.lvLista.adapter = adaptador

        binding.lvLista.onItemClickListener =
            AdapterView.OnItemClickListener { parent, view, position, id ->
                binding.produc=listaProd[position]
            }

        binding.bAnadir.setOnClickListener {
            val producto= Producto(binding.etNombre.text.toString(),binding.etPrecio.text.toString().toDouble())
            listaProd.add(producto)
            adaptador.notifyDataSetChanged()
            }
        binding.bBorrar.setOnClickListener {
            listaProd.removeAt(listaProd.size-1)
            adaptador.notifyDataSetChanged()
        }

        binding.bVisualizar.setOnClickListener {
            val intent= Intent(this, segundoActivity::class.java)
            val bundle = Bundle()
           // bundle.putSerializable("producto", listaProd)
            startActivity(intent)
        }

    }

    fun limpiar(){
        binding.etNombre.setText("")
        binding.etPrecio.setText("")
    }
}