package com.example.marcia.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.marcia.data.Movimiento
import com.example.marcia.data.Producto
import com.example.marcia.data.ProductoDao
import com.example.marcia.data.Servicio
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@Database(
    entities = [Servicio::class, Movimiento::class, Producto::class],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun servicioDao(): ServicioDao
    abstract fun movimientoDao(): MovimientoDao
    abstract fun productoDao(): ProductoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "marcia_salon_db"
                )
                    .fallbackToDestructiveMigration(true)
                    .addCallback(DatabaseCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class DatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            db.execSQL(
                "INSERT INTO servicios (nombre, precio, duracion, descripcion, categoria, personal) " +
                "VALUES ('Tratamiento Facial Glow', '28500', '60 minutos', 'Protocolo biorevitalizante con ácido hialurónico...', 'Faciales', 'Dra. Elena S., Mariana R.')"
            )
            db.execSQL(
                "INSERT INTO servicios (nombre, precio, duracion, descripcion, categoria, personal) " +
                "VALUES ('Drenaje Linfático Manual', '22000', '90 minutos', 'Técnica especializada Método Vodder...', 'Corporales', 'Lic. Sofía V.')"
            )
            db.execSQL(
                "INSERT INTO servicios (nombre, precio, duracion, descripcion, categoria, personal) " +
                "VALUES ('Peeling Químico Renovador', '25000', '50 minutos', 'Exfoliación profunda para atenuar manchas.', 'Faciales', 'Dra. Elena S.')"
            )

            val ahora = System.currentTimeMillis()
            val horaActual = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")) + " hs"

            db.execSQL(
                "INSERT INTO movimientos (tipo, monto, categoria, descripcion, fechaMillis, horaTexto) " +
                "VALUES ('INGRESO', 28500.0, 'Servicios en Salón', 'Limpieza Facial Profunda', $ahora, '$horaActual')"
            )
            db.execSQL(
                "INSERT INTO movimientos (tipo, monto, categoria, descripcion, fechaMillis, horaTexto) " +
                "VALUES ('INGRESO', 44000.0, 'Servicios en Salón', 'Drenaje Linfático (x2)', ${ahora - 3600_000}, '16:10 hs')"
            )
            db.execSQL(
                "INSERT INTO movimientos (tipo, monto, categoria, descripcion, fechaMillis, horaTexto) " +
                "VALUES ('GASTO', 32000.0, 'Insumos de estética y aparatología', 'Reposición Ampollas Hialurónico', ${ahora - 7200_000}, '15:40 hs')"
            )

            db.execSQL(
                "INSERT INTO productos (nombre, descripcion, precio, stock, imagenResId) " +
                "VALUES ('Shampoo Especial', 'Tratamiento capilar nutritivo de uso profesional', 12500.0, 10, 0)"
            )
            db.execSQL(
                "INSERT INTO productos (nombre, descripcion, precio, stock, imagenResId) " +
                "VALUES ('Acondicionador Brillo', 'Fórmula avanzada para suavidad extrema', 11000.0, 5, 0)"
            )
            db.execSQL(
                "INSERT INTO productos (nombre, descripcion, precio, stock, imagenResId) " +
                "VALUES ('Crema para peinar', 'Definición y control anti-frizz', 9500.0, 8, 0)"
            )
            db.execSQL(
                "INSERT INTO productos (nombre, descripcion, precio, stock, imagenResId) " +
                "VALUES ('Aceite de Argan', 'Reparación profunda de puntas', 15000.0, 3, 0)"
            )
        }
    }
}
