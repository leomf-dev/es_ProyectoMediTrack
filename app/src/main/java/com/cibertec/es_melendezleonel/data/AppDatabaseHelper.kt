package com.cibertec.es_melendezleonel.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.cibertec.es_melendezleonel.entidades.ControlMedico

class AppDatabaseHelper(context : Context) : SQLiteOpenHelper(context, "controlmedico.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            create table ControlMedico(
                fecha_registro date,
                hora_registro text,
                nombre_paciente text,
                edad int,
                altura double,
                peso double,
                presion_arterial text,
                comentario text,
                imc double
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("drop table if exists ControlMedico")
        onCreate(db)
    }

    fun insertarControl(cm: ControlMedico): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put("fecha_registro", cm.fechaRegistro)
            put("hora_registro", cm.horaRegistro)
            put("nombre_paciente", cm.nombrePaciente)
            put("edad", cm.edad)
            put("altura", cm.altura)
            put("peso", cm.peso)
            put("presion_arterial", cm.presionArterial)
            put("comentario", cm.comentario)
            put("imc", cm.imc)
        }
        val result = db.insert("ControlMedico", null, values)
        db.close()
        return result
    }

    fun obtenerControlPorCodigo(codigo: Int): ControlMedico? {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM ControlMedico WHERE codigo = ?", arrayOf(codigo.toString()))

        return if (cursor.moveToFirst()) {
            val control = ControlMedico(
                fechaRegistro = cursor.getString(cursor.getColumnIndexOrThrow("fecha_registro")),
                horaRegistro = cursor.getString(cursor.getColumnIndexOrThrow("hora_registro")),
                nombrePaciente = cursor.getString(cursor.getColumnIndexOrThrow("nombre_paciente")),
                edad = cursor.getInt(cursor.getColumnIndexOrThrow("edad")),
                altura = cursor.getDouble(cursor.getColumnIndexOrThrow("altura")),
                peso = cursor.getDouble(cursor.getColumnIndexOrThrow("peso")),
                presionArterial = cursor.getString(cursor.getColumnIndexOrThrow("presion_arterial")),
                comentario = cursor.getString(cursor.getColumnIndexOrThrow("comentario")),
                imc = cursor.getDouble(cursor.getColumnIndexOrThrow("imc"))
            )
            cursor.close()
            control
        } else {
            cursor.close()
            null
        }
    }
}