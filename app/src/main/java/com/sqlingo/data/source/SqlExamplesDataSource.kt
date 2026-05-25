package com.sqlingo.data.source

import com.sqlingo.domain.model.SqlExample
import com.sqlingo.domain.model.SqlExampleCategory
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SqlExamplesDataSource @Inject constructor() {

    fun getExamples(): List<SqlExample> = listOf(
        SqlExample(
            id = 1,
            title = "El alumno con mayor edad",
            description = "Obtener el registro con el valor maximo de una columna numerica.",
            query = "SELECT nombre, edad\nFROM alumnos\nORDER BY edad DESC\nLIMIT 1",
            tableName = "alumnos",
            category = SqlExampleCategory.SORTING
        ),
        SqlExample(
            id = 2,
            title = "La venta de mayor monto",
            description = "Encontrar la transaccion con el total mas alto.",
            query = "SELECT id, total, fecha\nFROM ventas\nORDER BY total DESC\nLIMIT 1",
            tableName = "ventas",
            category = SqlExampleCategory.SORTING
        ),
        SqlExample(
            id = 3,
            title = "Promedio de salarios por departamento",
            description = "Agrupar empleados y calcular el promedio de su salario.",
            query = "SELECT d.nombre AS departamento,\n       AVG(e.salario) AS salario_promedio\nFROM empleados e\nJOIN departamentos d ON e.departamento_id = d.id\nGROUP BY d.nombre\nORDER BY salario_promedio DESC",
            tableName = "empleados",
            category = SqlExampleCategory.AGGREGATE
        ),
        SqlExample(
            id = 4,
            title = "Productos agotados",
            description = "Filtrar registros donde una columna tiene un valor especifico.",
            query = "SELECT nombre, categoria, precio\nFROM productos\nWHERE stock = 0",
            tableName = "productos",
            category = SqlExampleCategory.FILTER
        ),
        SqlExample(
            id = 5,
            title = "Top 3 productos mas vendidos",
            description = "Combinar tablas y rankear por cantidad acumulada.",
            query = "SELECT p.nombre,\n       SUM(v.cantidad) AS total_vendido\nFROM productos p\nJOIN ventas v ON p.id = v.producto_id\nGROUP BY p.id, p.nombre\nORDER BY total_vendido DESC\nLIMIT 3",
            tableName = "productos",
            category = SqlExampleCategory.JOIN
        ),
        SqlExample(
            id = 6,
            title = "Alumnos con promedio mayor al promedio general",
            description = "Usar una subconsulta para comparar contra un valor calculado.",
            query = "SELECT nombre, promedio\nFROM alumnos\nWHERE promedio > (SELECT AVG(promedio) FROM alumnos)\nORDER BY promedio DESC",
            tableName = "alumnos",
            category = SqlExampleCategory.SUBQUERY
        ),
        SqlExample(
            id = 7,
            title = "Ventas por mes",
            description = "Extraer el mes de una fecha y agrupar por el.",
            query = "SELECT strftime('%m', fecha) AS mes,\n       COUNT(*) AS num_ventas,\n       SUM(total) AS ingresos\nFROM ventas\nGROUP BY mes\nORDER BY mes",
            tableName = "ventas",
            category = SqlExampleCategory.AGGREGATE
        ),
        SqlExample(
            id = 8,
            title = "Empleados sin asignacion de departamento conocida",
            description = "LEFT JOIN para encontrar registros sin pareja en otra tabla.",
            query = "SELECT e.nombre, e.salario\nFROM empleados e\nLEFT JOIN departamentos d ON e.departamento_id = d.id\nWHERE d.id IS NULL",
            tableName = "empleados",
            category = SqlExampleCategory.JOIN
        ),
        SqlExample(
            id = 9,
            title = "Detectar calificaciones duplicadas",
            description = "Encontrar combinaciones repetidas usando GROUP BY y HAVING.",
            query = "SELECT alumno_id, materia_id,\n       COUNT(*) AS veces\nFROM calificaciones\nGROUP BY alumno_id, materia_id\nHAVING COUNT(*) > 1",
            tableName = "calificaciones",
            category = SqlExampleCategory.DUPLICATES
        ),
        SqlExample(
            id = 10,
            title = "Clientes que nunca han comprado",
            description = "LEFT JOIN + IS NULL para encontrar registros huerfanos.",
            query = "SELECT c.nombre, c.ciudad\nFROM clientes c\nLEFT JOIN ventas v ON c.id = v.cliente_id\nWHERE v.id IS NULL",
            tableName = "clientes",
            category = SqlExampleCategory.JOIN
        ),
        SqlExample(
            id = 11,
            title = "Materias con promedio de calificacion",
            description = "Calcular el promedio de calificaciones por materia.",
            query = "SELECT m.nombre AS materia,\n       AVG(c.calificacion) AS promedio_grupo\nFROM materias m\nJOIN calificaciones c ON m.id = c.materia_id\nGROUP BY m.id, m.nombre\nORDER BY promedio_grupo DESC",
            tableName = "calificaciones",
            category = SqlExampleCategory.AGGREGATE
        ),
        SqlExample(
            id = 12,
            title = "Empleados que ganan mas que el promedio",
            description = "Subconsulta en WHERE para filtrar por un agregado.",
            query = "SELECT nombre, salario\nFROM empleados\nWHERE salario > (SELECT AVG(salario) FROM empleados)\nORDER BY salario DESC",
            tableName = "empleados",
            category = SqlExampleCategory.SUBQUERY
        )
    )
}
