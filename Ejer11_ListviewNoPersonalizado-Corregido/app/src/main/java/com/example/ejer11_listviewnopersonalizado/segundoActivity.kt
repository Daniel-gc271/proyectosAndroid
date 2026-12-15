package com.example.ejer11_listviewnopersonalizado

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.ejer11_listviewnopersonalizado.databinding.ActivityMainBinding
import com.example.ejer11_listviewnopersonalizado.databinding.ActivitySegundoBinding
class segundoActivity : AppCompatActivity() {

    lateinit var binding: ActivitySegundoBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySegundoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val lista = intent.getStringArrayListExtra("Lista")?:arrayListOf()

        val adaptador= ArrayAdapter(this, android.R.layout.simple_list_item_1, lista)

        binding.gvListaProd.adapter= adaptador
    }
}