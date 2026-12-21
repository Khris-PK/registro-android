package com.example.registrousuario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val nombre = intent.getStringExtra("nombre")
        val edad = intent.getStringExtra("edad")
        val cursos = intent.getStringExtra("cursos")
        val turno = intent.getStringExtra("turno")

        txtResultado.text = """
            Nombre: $nombre
            Edad: $edad
            Cursos: $cursos
            Turno: $turno
        """.trimIndent()

        btnVolver.setOnClickListener {
            finish()
        }
    }
}
