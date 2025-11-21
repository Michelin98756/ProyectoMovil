package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MenuInicio : AppCompatActivity() {
    @SuppressLint("WrongViewCast", "MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_inicio)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val buscar: LinearLayout= findViewById(R.id.botonBuscar)
        val agregarReceta: LinearLayout = findViewById(R.id.botonAgregarReceta)
        val cuenta: LinearLayout = findViewById(R.id.botonCuenta)
        val textBuscador: EditText = findViewById(R.id.textBuscador)


        buscar.setOnClickListener {
            val destino: Intent = Intent(this, Buscador::class.java)
            startActivity(destino)
        }
        agregarReceta.setOnClickListener {
            val destino: Intent = Intent(this, AgregarComida::class.java)
            startActivity(destino)
        }
        cuenta.setOnClickListener {
            val destino: Intent = Intent(this, Cuenta::class.java)
            startActivity(destino)
        }
        textBuscador.setOnClickListener {
            val destino: Intent = Intent(this, Buscador::class.java)
            startActivity(destino)
        }


    }
}