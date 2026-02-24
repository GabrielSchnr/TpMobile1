package com.example.leideohm

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var resistencia: EditText
    lateinit var corrente: EditText
    lateinit var resultado: EditText
    lateinit var calcular: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resistencia = findViewById(R.id.idResistencia)
        corrente = findViewById(R.id.idCorrente)
        resultado = findViewById(R.id.idResultado)
        calcular = findViewById(R.id.idCalcular)

        calcular.setOnClickListener {

            val rTexto = resistencia.text.toString()
            val iTexto = corrente.text.toString()

            if (rTexto.isEmpty() || iTexto.isEmpty()) {
                resultado.setText("Preencha os campos")
                return@setOnClickListener
            }

            val r = rTexto.toDouble()
            val i = iTexto.toDouble()

            val v = r * i

            resultado.setText("$v V")
        }
    }
}