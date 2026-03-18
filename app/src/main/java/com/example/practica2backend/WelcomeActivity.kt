package com.example.practica2backend

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome) // Aquí carga tu diseño lila

        // Referencia al TextView donde mostraremos el usuario
        val tvWelcomeUser = findViewById<TextView>(R.id.tvWelcomeUser)

        // Recuperamos el nombre de usuario que nos pasó MainActivity
        val userName = intent.getStringExtra("USER_NAME")

        // Si el usuario existe, lo mostramos
        if (userName != null) {
            tvWelcomeUser.text = userName
        } else {
            tvWelcomeUser.text = "Usuario"
        }
    }
}