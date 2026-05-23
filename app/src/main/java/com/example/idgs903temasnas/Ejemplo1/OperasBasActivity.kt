package com.example.idgs903temasnas.Ejemplo1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs903temasnas.R

class OperasBasActivity : AppCompatActivity() {

    private lateinit var editNumero1: EditText
    private lateinit var editNumero2: EditText
    private lateinit var btnCalcular: Button
    private lateinit var txtResultado: TextView

    private lateinit var rbSuma: RadioButton
    private lateinit var rbResta: RadioButton
    private lateinit var rbMultiplicacion: RadioButton
    private lateinit var rbDivision: RadioButton

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_operas_bas)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Referencias
        editNumero1 = findViewById(R.id.edt1)
        editNumero2 = findViewById(R.id.edt2)

        btnCalcular = findViewById(R.id.btnCalcular)

        txtResultado = findViewById(R.id.txtR)

        rbSuma = findViewById(R.id.rbSuma)
        rbResta = findViewById(R.id.rbResta)
        rbMultiplicacion = findViewById(R.id.rbMultiplicacion)
        rbDivision = findViewById(R.id.rbDivision)

        // Evento botón
        btnCalcular.setOnClickListener {

            val num1 = editNumero1.text.toString().toInt()
            val num2 = editNumero2.text.toString().toInt()

            var resultado = 0

            if (rbSuma.isChecked) {
                resultado = sumar(num1, num2)
            }

            if (rbResta.isChecked) {
                resultado = restar(num1, num2)
            }

            if (rbMultiplicacion.isChecked) {
                resultado = multiplicar(num1, num2)
            }

            if (rbDivision.isChecked) {
                resultado = dividir(num1, num2)
            }

            txtResultado.text = "Resultado: $resultado"
        }
    }

    // Funciones
    fun sumar(numero1: Int, numero2: Int): Int {
        return numero1 + numero2
    }

    fun restar(numero1: Int, numero2: Int): Int {
        return numero1 - numero2
    }

    fun multiplicar(numero1: Int, numero2: Int): Int {
        return numero1 * numero2
    }

    fun dividir(numero1: Int, numero2: Int): Int {
        return numero1 / numero2
    }
}