package com.cibertec.es_melendezleonel

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cibertec.es_melendezleonel.data.AppDatabaseHelper
import com.google.android.material.button.MaterialButton

class DetalleMedicoActivity : AppCompatActivity() {
    private lateinit var dbhelper : AppDatabaseHelper
    private var codigo : Int = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_medico)

        dbhelper = AppDatabaseHelper(this)

        val tvFecha = findViewById<TextView>(R.id.tvFechaRegistro)
        val tvHora = findViewById<TextView>(R.id.tvHora)
        val tvNombre = findViewById<TextView>(R.id.tvPaciente)
        val tvEdad = findViewById<TextView>(R.id.tvEdad)
        val tvAltura = findViewById<TextView>(R.id.tvAltura)
        val tvPresion = findViewById<TextView>(R.id.tvPresion)
        val tvComentario = findViewById<TextView>(R.id.tvComentarios)
        val tvIMC = findViewById<TextView>(R.id.tvIMC)
        val btnEliminar = findViewById<MaterialButton>(R.id.btnEliminar)

        codigo = intent.getIntExtra("codigo", 0)

        val control = dbhelper.obtenerControlPorCodigo(codigo)

        if (control != null) {
            tvFecha.text = control.fechaRegistro
            tvHora.text = control.horaRegistro
            tvNombre.text = control.nombrePaciente
            tvEdad.text = control.edad.toString()
            tvAltura.text = "${control.altura} m"
            tvPresion.text = control.presionArterial
            tvComentario.text = control.comentario
            tvIMC.text = obtenerClasificacionIMC(control.imc)
        } else {
            Toast.makeText(this, "No se encontró el registro", Toast.LENGTH_SHORT).show()
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun obtenerClasificacionIMC(imc: Double): String {
        return when {
            imc < 18.5 -> "Bajo peso"
            imc < 25 -> "Peso normal"
            imc < 30 -> "Sobrepeso"
            else -> "Obesidad"
        }
    }
}