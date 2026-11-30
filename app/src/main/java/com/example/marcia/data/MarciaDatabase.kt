package com.example.marcia.data

import android.content.Context
import com.example.marcia.data.local.AppDatabase

/**
 * Delegado de la base de datos local de Room para la aplicación Marcia.
 * Redirige a [AppDatabase] para consolidar la base de datos de la app.
 */
object MarciaDatabase {
    fun obtenerInstancia(context: Context): AppDatabase {
        return AppDatabase.getDatabase(context)
    }
}
