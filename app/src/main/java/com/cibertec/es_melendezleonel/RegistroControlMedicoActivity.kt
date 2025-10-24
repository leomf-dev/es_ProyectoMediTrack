package com.cibertec.es_melendezleonel

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cibertec.es_melendezleonel.data.AppDatabaseHelper
import com.cibertec.es_melendezleonel.entidades.ControlMedico
import com.google.android.material.button.MaterialButton
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class RegistroControlMedicoActivity : AppCompatActivity() {
    private lateinit var btnRegistrar : MaterialButton
    private lateinit var etNombre : EditText
    private lateinit var etEdad : EditText
    private lateinit var etPeso : EditText
    private lateinit var etAltura : EditText
    private lateinit var etPresion : EditText
    private lateinit var etComentario : EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro_control_medico)

        val btnRegistrar = findViewById<MaterialButton>(R.id.btnRegistrar)
        val db = AppDatabaseHelper(this)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etAltura = findViewById<EditText>(R.id.etAltura)
        val etPeso = findViewById<EditText>(R.id.etPeso)
        val etPresion = findViewById<EditText>(R.id.etPresionArterial)
        val etComentario = findViewById<EditText>(R.id.etComentario)

        btnRegistrar.setOnClickListener {
            try {
                val nombre = etNombre.text.toString()
                val edad = etEdad.text.toString().toInt()
                val altura = etAltura.text.toString().toDouble()
                val peso = etPeso.text.toString().toDouble()
                val presion = etPresion.text.toString()
                val comentario = etComentario.text.toString()

                val fecha = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                val hora = SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())

                val control = ControlMedico(
                    fechaRegistro = fecha,
                    horaRegistro = hora,
                    nombrePaciente = nombre,
                    edad = edad,
                    altura = altura,
                    peso = peso,
                    presionArterial = presion,
                    comentario = comentario,
                )

                val resultado = db.insertarControl(control)
                if (resultado > 0) dialogo()
                else Toast.makeText(this, "Error al registrar", Toast.LENGTH_SHORT).show()

            } catch (e: Exception) {
                Toast.makeText(this, "Complete todos los campos correctamente", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun dialogo() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_registro, null)
        val dialog = AlertDialog.Builder(this)
            .setView(dialogView)
            .setCancelable(false)
            .create()

        dialogView.findViewById<MaterialButton>(R.id.btnAceptar).setOnClickListener {
            dialog.dismiss()
        }

        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.show()
    }
}