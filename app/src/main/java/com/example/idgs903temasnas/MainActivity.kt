package com.example.idgs903temasnas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.idgs903temasnas.Ejemplo1.OperasBasActivity
import com.example.idgs903temasnas.Ejemplo2.SaludoActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Referencia al botón
        val btnOperasBas = findViewById<Button>(R.id.button)
        val btnSaludo = findViewById<Button>(R.id.btn2)

        // Evento click
        btnOperasBas.setOnClickListener {
            navigateToOperasBas()
        }
        btnSaludo.setOnClickListener {
            navigateToSaludo()
        }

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
    }

    private fun navigateToOperasBas() {
        val intent = Intent(this, OperasBasActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToSaludo() {
        val intent = Intent(this, SaludoActivity::class.java)
        startActivity(intent)
    }
}