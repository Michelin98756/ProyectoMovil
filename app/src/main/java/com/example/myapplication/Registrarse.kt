package com.example.myapplication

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

class Registrarse : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registrarse)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //INICIO
        val campoNick: EditText = findViewById(R.id.et_full_name)
        val campoEmail: EditText = findViewById(R.id.et_email_register)
        val campoPassword: EditText = findViewById(R.id.et_password_register)
        val botonRegister: Button = findViewById(R.id.btn_register)

        val url = "http://172.16.85.55/Proyectito/insertFact.php"
        val queue = Volley.newRequestQueue(this)

        botonRegister.setOnClickListener {

            val textNick = campoNick.text.toString().trim()
            val textEmail = campoEmail.text.toString().trim()
            val textPassword = campoPassword.text.toString().trim()

            if(textNick.isEmpty()){
                campoNick.error = "Error: El campo nombre no puede estar vacio"
                Toast.makeText(this,"Ingrese un nombre", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if(textEmail.isEmpty()){
                campoNick.error = "Error: El campo email no puede estar vacio"
                Toast.makeText(this,"Ingrese un email", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if(textPassword.isEmpty()){
                campoNick.error = "Error: El campo contraseña no puede estar vacio"
                Toast.makeText(this,"Ingrese una contraseña", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val stringRequest = object : StringRequest(Request.Method.POST, url,
                { response ->
                    try {
                        val json = JSONObject(response)
                        Toast.makeText(this, json.optString("message"), Toast.LENGTH_LONG).show()

                        if(json.getBoolean("success")){
                            val intent = Intent(this, Cargar::class.java)
                            startActivity(intent)
                        }

                    } catch (e: Exception) {
                        Toast.makeText(this,"Error: error al intentar convertir el JSON", Toast.LENGTH_LONG).show()
                    }
                },
                { error ->
                    Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                }
            ) {
                override fun getParams(): MutableMap<String, String> {
                    val params = HashMap<String, String>()
                    params["email_usuario"] = textEmail
                    params["nombre_usuario"] = textNick
                    params["contrasena_usuario"] = textPassword
                    return params
                }
            }

            queue.add(stringRequest)


        }

    }
}