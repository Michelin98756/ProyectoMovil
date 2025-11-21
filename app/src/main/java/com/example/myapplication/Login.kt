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

class Login : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_login_layout)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val url = "http://172.16.85.55/Proyectito/validationLogin.php"
        val queue = Volley.newRequestQueue(this)

        val registrarseGoogle: Button = findViewById (R.id.btn_google_login)
        val registrarseFacebook: Button = findViewById(R.id.btn_facebook_login)
        val registrarseApple: Button = findViewById(R.id.btn_apple_login)
        val ingresar: Button = findViewById(R.id.btn_login)



        val campoEmail: EditText = findViewById(R.id.et_email)
        val campoPassword: EditText = findViewById(R.id.et_password)


        registrarseGoogle.setOnClickListener{
            val destino:Intent = Intent(this, Registrarse::class.java)
            startActivity(destino)
        }
        registrarseFacebook.setOnClickListener{
            val destino:Intent = Intent(this, Registrarse::class.java)
            startActivity(destino)
        }
        registrarseApple.setOnClickListener{
            val destino:Intent = Intent(this, Registrarse::class.java)
            startActivity(destino)
        }

        ingresar.setOnClickListener {
            val textEmail = campoEmail.text.toString().trim()
            val textPass = campoPassword.text.toString().trim()

            if (textEmail.isEmpty()) {
                campoEmail.error = "Error: El campo email no puede estar vacio"
                Toast.makeText(this,"Ingrese un email", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (textPass.isEmpty()) {
                campoPassword.error = "Error: El campo contraseña no puede estar vacio"
                Toast.makeText(this,"Ingrese una contraseña", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val stringRequest = object : StringRequest(Request.Method.POST, url,
                { response ->
                    try {
                        val json = JSONObject(response)
                        Toast.makeText(this, json.getString("message"), Toast.LENGTH_LONG).show()

                        if (json.getBoolean("success")) {
                            val loginExitoso = Intent(this, MenuInicio::class.java)
                            startActivity(loginExitoso)
                        }
                    } catch (e: Exception) {
                        Toast.makeText(this,"Usuario no encontradoz", Toast.LENGTH_LONG).show()
                    }
                },
                { error ->
                    Toast.makeText(this, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                }
            ) {
                override fun getParams(): MutableMap<String, String> {
                    val params = HashMap<String, String>()
                    params["email"] = textEmail
                    params["contrasenia"] = textPass
                    return params
                }
            }
            queue.add(stringRequest)




        }

    }


    }
