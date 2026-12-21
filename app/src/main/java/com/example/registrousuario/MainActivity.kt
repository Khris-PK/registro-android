package com.example.registrousuario

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtNombre: EditText
    private lateinit var edtEdad: EditText
    private lateinit var chkJava: CheckBox
    private lateinit var chkKotlin: CheckBox
    private lateinit var radioGroupTurno: RadioGroup
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initComponents()
        setupListeners()
    }

    private fun initComponents() {
        edtNombre = findViewById(R.id.edtNombre)
        edtEdad = findViewById(R.id.edtEdad)
        chkJava = findViewById(R.id.chkJava)
        chkKotlin = findViewById(R.id.chkKotlin)
        radioGroupTurno = findViewById(R.id.radioGroupTurno)
        btnEnviar = findViewById(R.id.btnEnviar)
    }

    private fun setupListeners() {
        btnEnviar.setOnClickListener {

            val nombre = edtNombre.text.toString().trim()
            val edad = edtEdad.text.toString().trim()

            if (nombre.isEmpty() || edad.isEmpty()) {
                Toast.makeText(
                    this,
                    "Debes rellenar el nombre y la edad",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val cursos = mutableListOf<String>()

            if (chkJava.isChecked) {
                cursos.add("Java")
            }

            if (chkKotlin.isChecked) {
                cursos.add("Kotlin")
            }

            val turno = when (radioGroupTurno.checkedRadioButtonId) {
                R.id.radioManana -> "Mañana"
                R.id.radioTarde -> "Tarde"
                else -> "No seleccionado"
            }

            val intent = Intent(this, ResultadoActivity::class.java)

            intent.putExtra("nombre", nombre)
            intent.putExtra("edad", edad)
            intent.putExtra("cursos", cursos.joinToString(", "))
            intent.putExtra("turno", turno)

            startActivity(intent)
        }
    }
}
