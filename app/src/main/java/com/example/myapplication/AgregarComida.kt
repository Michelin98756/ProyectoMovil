package com.example.myapplication

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.android.volley.Request
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject




class AgregarComida : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_agregar_comida)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val campoTitle: EditText = findViewById(R.id.et_food_title)
        val campoIngredients: EditText = findViewById(R.id.text_ingredients)
        val campoPasos: EditText = findViewById(R.id.text_steps)

        val url = "http://172.16.83.112/Proyectito/insertRecipe.php"
        val queue = Volley.newRequestQueue(this)

        val botonGuardar: Button = findViewById(R.id.boton_guardar)

        botonGuardar.setOnClickListener {
            val textTitle = campoTitle.text.toString().trim()
            val textIngredientes = campoIngredients.text.toString().trim()
            val textPasos = campoPasos.text.toString().trim()

            if(textTitle.isEmpty()){
                campoTitle.error = "Error: El campo titulo no puede estar vacio"
                Toast.makeText(this,"Ingrese un titulo de receta", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if(textIngredientes.isEmpty()){
                campoIngredients.error = "Error: El campo ingredientes no puede estar vacio"
                Toast.makeText(this,"Ingrese los ingredientes de la receta", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if(textPasos.isEmpty()){
                campoPasos.error = "Error: El campo pasos no puede estar vacio"
                Toast.makeText(this,"Ingrese los pasos de la receta", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val stringRequest = object : StringRequest(Request.Method.POST, url,
                { response ->
                    try {
                        val json = JSONObject(response)
                        Toast.makeText(this, json.optString("message"), Toast.LENGTH_LONG).show()


                    } catch (e: Exception) {
                        val intent = Intent(this, Login::class.java)
                        startActivity(intent)
                    }
                },
                { error ->
                    Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                }
            ) {
                override fun getParams(): MutableMap<String, String> {
                    val params = HashMap<String, String>()
                    params["title_recipe"] = textTitle
                    params["ingredients"] = textIngredientes
                    params["steps"] = textPasos
                    return params
                }
            }

            queue.add(stringRequest)
        }

    }
}