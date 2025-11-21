package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Timer
import java.util.TimerTask

class Cargar : AppCompatActivity() {

    private lateinit var progreso: ProgressBar
    private lateinit var texto: TextView
    private var contador = 0
    private var timer: Timer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_cargar)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        progreso = findViewById(R.id.progressBar)
        texto = findViewById(R.id.textView)

        iniciarTemporizador()
    }

    private fun iniciarTemporizador() {
        timer = Timer()


        timer?.schedule(object : TimerTask() {
            override fun run() {
                if (contador < 3) {
                    contador++
                    runOnUiThread {
                        progreso.progress = contador
                        texto.text = "Progreso: ${contador * 33}%"
                    }
                } else {
                    runOnUiThread {
                        texto.text = "Progreso Completado ✅"


                        val intent = Intent(this@Cargar, Login::class.java)
                        startActivity(intent)
                        finish()
                    }
                    timer?.cancel()
                }
            }
        }, 0, 1000)
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}