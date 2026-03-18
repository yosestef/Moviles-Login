package com.example.practica2backend

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import okhttp3.ResponseBody
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Referencias del XML
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        // Configurar Retrofit (IP mágica del emulador)
        val retrofit = Retrofit.Builder()
            .baseUrl("http://10.0.2.2:5000/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val apiService = retrofit.create(ApiService::class.java)

        // --- EJERCICIO 1: GET AL INICIAR ---
        apiService.checkStatus().enqueue(object : Callback<ResponseBody> {
            override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                if (response.isSuccessful) {
                    val texto = response.body()?.string()
                    tvStatus.text = "Ejercicio 1: $texto"
                }
            }
            override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                tvStatus.text = "Error de conexión: ${t.message}"
            }
        })

        // --- EJERCICIO 2: REGISTRO (POST) ---
        btnRegister.setOnClickListener {
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()

            if (user.isEmpty() || pass.isEmpty()) {
                tvStatus.text = "Error: Llena todos los campos"
                return@setOnClickListener
            }

            val nuevoUsuario = UserRequest(user, pass)
            apiService.register(nuevoUsuario).enqueue(object : Callback<ResponseBody> {
                override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                    if (response.isSuccessful) {
                        tvStatus.text = "Ejercicio 2: Registro exitoso para $user"
                    } else {
                        tvStatus.text = "Ejercicio 2: El usuario ya existe (Error ${response.code()})"
                    }
                }
                override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                    tvStatus.text = "Falla de red: ${t.message}"
                }
            })
        }

        // --- EJERCICIO 3: Login (POST) ---

        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {
            // 1. DEFINIR LAS VARIABLES (Esto es lo que te falta)
            val user = etUsername.text.toString()
            val pass = etPassword.text.toString()
            val loginData = UserRequest(user, pass) // Ahora sí existe 'loginData'

            apiService.login(loginData).enqueue(object : Callback<ResponseBody> {
                override fun onResponse(call: Call<ResponseBody>, response: Response<ResponseBody>) {
                    if (response.isSuccessful) {
                        tvStatus.text = "Ejercicio 3: ¡Login Exitoso!"

                        val intent = Intent(this@MainActivity, WelcomeActivity::class.java)
                        intent.putExtra("USER_NAME", user) // Ahora sí existe 'user'
                        startActivity(intent)
                    } else {
                        tvStatus.text = "Ejercicio 3: Credenciales incorrectas"
                    }
                }

                override fun onFailure(call: Call<ResponseBody>, t: Throwable) {
                    tvStatus.text = "Error: ${t.message}"
                }
            }) // <--- Asegúrate de cerrar bien el paréntesis y la llave
        }
    }
}