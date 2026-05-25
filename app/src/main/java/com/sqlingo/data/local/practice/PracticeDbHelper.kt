package com.sqlingo.data.local.practice

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.sqlingo.domain.model.QueryResult
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PracticeDbHelper @Inject constructor(
    @ApplicationContext context: Context
) : SQLiteOpenHelper(context, "sqlingo_practice.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        createTables(db)
        seedData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, old: Int, new: Int) {
        db.execSQL("DROP TABLE IF EXISTS ventas")
        db.execSQL("DROP TABLE IF EXISTS productos")
        db.execSQL("DROP TABLE IF EXISTS clientes")
        db.execSQL("DROP TABLE IF EXISTS empleados")
        db.execSQL("DROP TABLE IF EXISTS departamentos")
        db.execSQL("DROP TABLE IF EXISTS calificaciones")
        db.execSQL("DROP TABLE IF EXISTS alumnos")
        db.execSQL("DROP TABLE IF EXISTS materias")
        onCreate(db)
    }

    fun getTableSchemas(): List<TableSchema> = listOf(
        TableSchema("productos",   "id, nombre, categoria, precio, stock"),
        TableSchema("clientes",    "id, nombre, ciudad, email"),
        TableSchema("ventas",      "id, producto_id, cliente_id, cantidad, total, fecha"),
        TableSchema("empleados",   "id, nombre, departamento_id, salario, fecha_ingreso"),
        TableSchema("departamentos","id, nombre, presupuesto"),
        TableSchema("alumnos",     "id, nombre, edad, grado, promedio"),
        TableSchema("materias",    "id, nombre, profesor"),
        TableSchema("calificaciones","id, alumno_id, materia_id, calificacion, periodo")
    )

    fun executeQuery(sql: String): QueryResult {
        return try {
            val db = readableDatabase
            val cursor = db.rawQuery(sql, null)
            val columns = cursor.columnNames.toList()
            val rows = mutableListOf<List<String?>>()
            while (cursor.moveToNext()) {
                rows.add((0 until cursor.columnCount).map { cursor.getString(it) })
            }
            cursor.close()
            QueryResult.Success(columns, rows)
        } catch (e: Exception) {
            QueryResult.Error(e.message ?: "Error al ejecutar la consulta")
        }
    }

    // ── Schema ──────────────────────────────────────────────────────────────

    private fun createTables(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE productos (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                categoria TEXT NOT NULL,
                precio REAL NOT NULL,
                stock INTEGER NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE clientes (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                ciudad TEXT NOT NULL,
                email TEXT
            )""")
        db.execSQL("""
            CREATE TABLE ventas (
                id INTEGER PRIMARY KEY,
                producto_id INTEGER NOT NULL,
                cliente_id INTEGER NOT NULL,
                cantidad INTEGER NOT NULL,
                total REAL NOT NULL,
                fecha TEXT NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE departamentos (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                presupuesto REAL NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE empleados (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                departamento_id INTEGER NOT NULL,
                salario REAL NOT NULL,
                fecha_ingreso TEXT NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE materias (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                profesor TEXT NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE alumnos (
                id INTEGER PRIMARY KEY,
                nombre TEXT NOT NULL,
                edad INTEGER NOT NULL,
                grado TEXT NOT NULL,
                promedio REAL NOT NULL
            )""")
        db.execSQL("""
            CREATE TABLE calificaciones (
                id INTEGER PRIMARY KEY,
                alumno_id INTEGER NOT NULL,
                materia_id INTEGER NOT NULL,
                calificacion REAL NOT NULL,
                periodo TEXT NOT NULL
            )""")
    }

    // ── Seed data ────────────────────────────────────────────────────────────

    private fun seedData(db: SQLiteDatabase) {
        // Tiendita — productos
        val productos = listOf(
            "(1,'Coca-Cola 600ml','Bebidas',18.00,150)",
            "(2,'Pan Bimbo Blanco','Panaderia',45.00,80)",
            "(3,'Leche Lala 1L','Lacteos',28.50,60)",
            "(4,'Sabritas Original','Botanas',22.00,200)",
            "(5,'Jabon Zote','Limpieza',15.00,45)",
            "(6,'Arroz El Toro 1kg','Abarrotes',32.00,120)",
            "(7,'Aceite Cristal 1L','Abarrotes',48.00,35)",
            "(8,'Frijol Peruano 1kg','Abarrotes',38.00,0)",
            "(9,'Agua Ciel 1.5L','Bebidas',14.00,300)",
            "(10,'Chicles Trident','Dulces',8.00,500)"
        )
        productos.forEach { db.execSQL("INSERT INTO productos VALUES $it") }

        // Tiendita — clientes
        val clientes = listOf(
            "(1,'Maria Garcia','Ciudad de Mexico','maria.garcia@gmail.com')",
            "(2,'Juan Hernandez','Guadalajara','juan.h@hotmail.com')",
            "(3,'Ana Lopez','Monterrey','ana.lopez@yahoo.com')",
            "(4,'Carlos Ruiz','Ciudad de Mexico','carlos.ruiz@gmail.com')",
            "(5,'Sofia Mendez','Puebla','sofia.m@outlook.com')",
            "(6,'Luis Torres','Tijuana',NULL)",
            "(7,'Elena Vargas','Merida','elena.v@gmail.com')",
            "(8,'Roberto Soto','Guadalajara','roberto.s@hotmail.com')"
        )
        clientes.forEach { db.execSQL("INSERT INTO clientes VALUES $it") }

        // Tiendita — ventas
        val ventas = listOf(
            "(1,3,1,2,57.00,'2024-01-15')",
            "(2,1,2,5,90.00,'2024-01-16')",
            "(3,9,1,3,42.00,'2024-01-17')",
            "(4,4,3,10,220.00,'2024-01-18')",
            "(5,2,4,1,45.00,'2024-01-19')",
            "(6,6,5,2,64.00,'2024-01-20')",
            "(7,1,6,12,216.00,'2024-02-01')",
            "(8,10,2,20,160.00,'2024-02-03')",
            "(9,7,1,1,48.00,'2024-02-05')",
            "(10,3,7,5,142.50,'2024-02-10')",
            "(11,9,8,8,112.00,'2024-02-12')",
            "(12,4,3,4,88.00,'2024-02-15')",
            "(13,1,4,3,54.00,'2024-03-01')",
            "(14,6,6,1,32.00,'2024-03-05')",
            "(15,2,5,2,90.00,'2024-03-10')"
        )
        ventas.forEach { db.execSQL("INSERT INTO ventas VALUES $it") }

        // Empresa — departamentos
        val deptos = listOf(
            "(1,'Ventas',350000.00)",
            "(2,'Contabilidad',200000.00)",
            "(3,'Sistemas',280000.00)",
            "(4,'Recursos Humanos',150000.00)"
        )
        deptos.forEach { db.execSQL("INSERT INTO departamentos VALUES $it") }

        // Empresa — empleados
        val empleados = listOf(
            "(1,'Carlos Mendoza',1,18000.00,'2020-03-15')",
            "(2,'Sofia Reyes',2,22000.00,'2019-06-01')",
            "(3,'Luis Torres',1,15000.00,'2021-08-10')",
            "(4,'Ana Jimenez',3,28000.00,'2018-01-20')",
            "(5,'Pedro Castillo',1,17500.00,'2022-04-05')",
            "(6,'Laura Vega',4,19000.00,'2020-11-30')",
            "(7,'Miguel Flores',3,31000.00,'2017-07-15')",
            "(8,'Carmen Ortiz',2,20500.00,'2021-03-22')",
            "(9,'Roberto Diaz',4,16000.00,'2023-01-10')",
            "(10,'Patricia Luna',1,16500.00,'2022-09-01')"
        )
        empleados.forEach { db.execSQL("INSERT INTO empleados VALUES $it") }

        // Escuela — materias
        val materias = listOf(
            "(1,'Matematicas','Prof. Hernandez')",
            "(2,'Espanol','Prof. Garcia')",
            "(3,'Historia','Prof. Martinez')",
            "(4,'Ciencias','Prof. Ramirez')",
            "(5,'Ingles','Prof. Smith')"
        )
        materias.forEach { db.execSQL("INSERT INTO materias VALUES $it") }

        // Escuela — alumnos
        val alumnos = listOf(
            "(1,'Valentina Cruz',16,'3ro Sec',9.2)",
            "(2,'Diego Morales',15,'2do Sec',8.5)",
            "(3,'Isabella Ramirez',17,'3ro Sec',7.8)",
            "(4,'Sebastian Lopez',14,'1ro Sec',9.6)",
            "(5,'Camila Torres',16,'2do Sec',6.4)",
            "(6,'Mateo Garcia',17,'3ro Sec',8.1)",
            "(7,'Lucia Mendez',15,'1ro Sec',9.0)",
            "(8,'Daniel Reyes',16,'2do Sec',7.2)",
            "(9,'Sofia Vargas',18,'3ro Sec',8.8)",
            "(10,'Andres Castillo',14,'1ro Sec',9.4)"
        )
        alumnos.forEach { db.execSQL("INSERT INTO alumnos VALUES $it") }

        // Escuela — calificaciones
        val califs = listOf(
            "(1,1,1,9.5,'2024-1')", "(2,1,2,8.8,'2024-1')", "(3,1,3,9.0,'2024-1')",
            "(4,2,1,7.5,'2024-1')", "(5,2,4,8.0,'2024-1')", "(6,2,5,9.0,'2024-1')",
            "(7,3,1,6.5,'2024-1')", "(8,3,2,7.8,'2024-1')", "(9,3,3,8.2,'2024-1')",
            "(10,4,1,10.0,'2024-1')", "(11,4,5,9.8,'2024-1')",
            "(12,5,2,5.0,'2024-1')", "(13,5,4,6.5,'2024-1')",
            "(14,6,1,8.5,'2024-1')", "(15,6,3,7.5,'2024-1')",
            "(16,7,1,9.2,'2024-1')", "(17,7,5,8.7,'2024-1')",
            "(18,8,2,7.0,'2024-1')", "(19,9,1,9.1,'2024-1')",
            "(20,10,4,9.6,'2024-1')"
        )
        califs.forEach { db.execSQL("INSERT INTO calificaciones VALUES $it") }
    }
}

data class TableSchema(val tableName: String, val columns: String)
