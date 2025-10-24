package com.cibertec.es_melendezleonel.entidades

import java.util.Date

data class ControlMedico (
    val fechaRegistro : String,
    val horaRegistro : String,
    val nombrePaciente : String,
    val edad : Int,
    val peso : Double,
    val altura : Double,
    val presionArterial : String,
    val comentario : String,
    val imc : Double,
)