package com.sqlingo.data.local.database

import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.sqlingo.data.local.dao.ExerciseDao
import com.sqlingo.data.local.dao.LessonDao
import com.sqlingo.data.local.dao.TrophyDao
import com.sqlingo.data.local.dao.UserProfileDao
import com.sqlingo.data.local.dao.WorldDao
import com.sqlingo.data.local.entity.ExerciseEntity
import com.sqlingo.data.local.entity.LessonEntity
import com.sqlingo.data.local.entity.TrophyEntity
import com.sqlingo.data.local.entity.UserProfileEntity
import com.sqlingo.data.local.entity.WorldEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Provider

class DatabaseCallback(
    private val worldDaoProvider: Provider<WorldDao>,
    private val lessonDaoProvider: Provider<LessonDao>,
    private val exerciseDaoProvider: Provider<ExerciseDao>,
    private val userProfileDaoProvider: Provider<UserProfileDao>,
    private val trophyDaoProvider: Provider<TrophyDao>
) : RoomDatabase.Callback() {

    override fun onCreate(db: SupportSQLiteDatabase) {
        super.onCreate(db)
        CoroutineScope(Dispatchers.IO).launch { populateDatabase() }
    }

    private suspend fun populateDatabase() {
        seedWorlds()
        seedLessons()
        seedExercises()
        seedUserProfile()
        seedTrophies()
    }

    private suspend fun seedWorlds() {
        worldDaoProvider.get().insertAll(
            listOf(
                WorldEntity(1, 0, "Mundo 0 — El terreno", "Antes de escribir una sola linea", "\uD83D\uDDFA\uFE0F", "Entiende que estas consultando antes de consultarlo."),
                WorldEntity(2, 1, "Mundo 1 — Tu primera consulta", "SELECT, WHERE, ORDER BY", "\uD83D\uDD0D", "Aprende a pedirle datos a una BD como si le hablaras."),
                WorldEntity(3, 2, "Mundo 2 — Cuenta y resume", "Funciones de agregacion", "\uD83E\uDDEE", "Aqui empieza el SQL de reportes de verdad."),
                WorldEntity(4, 3, "Mundo 3 — Fechas y texto", "Funciones para reportes del dia a dia", "\uD83D\uDCC5", "El 80% de los reportes reales involucran fechas o texto."),
                WorldEntity(5, 4, "Mundo 4 — Une tablas", "JOINs para reportes multi-tabla", "\uD83D\uDD17", "Los datos reales siempre estan en mas de una tabla."),
                WorldEntity(6, 5, "Mundo 5 — Reportes avanzados", "Subconsultas, CTEs y CASE anidado", "\uD83D\uDE80", "Aqui ya puedes hacer el 90% de los reportes que te piden en el trabajo."),
                WorldEntity(7, 6, "Mundo 6 — SQL en el trabajo real", "Lo que nadie te ensena en un curso", "\uD83D\uDCBC", "La diferencia entre saber SQL y saber usarlo en un equipo.")
            )
        )
    }

    private suspend fun seedLessons() {
        lessonDaoProvider.get().insertAll(
            listOf(
                // Mundo 0 — done
                LessonEntity(1, 1, "BD vs Excel: cual es la diferencia?", "La analogia que todo principiante necesita", "DONE", stars = 3, order = 1),
                LessonEntity(2, 1, "Tablas, filas y columnas", "El ABC del modelo relacional en 5 minutos", "DONE", stars = 3, order = 2),
                LessonEntity(3, 1, "Que hace un motor de BD?", "MySQL, PostgreSQL y SQLite explicados sin tecnicismos", "DONE", stars = 2, order = 3),
                LessonEntity(4, 1, "Instala tu herramienta", "Guia paso a paso para tu sistema operativo", "DONE", stars = 3, order = 4),

                // Mundo 1 — done
                LessonEntity(5, 2, "SELECT y FROM", "Como pedirle columnas especificas a una tabla", "DONE", stars = 3, order = 1),
                LessonEntity(6, 2, "WHERE: el filtro magico", "Condiciones simples para acotar tus resultados", "DONE", stars = 3, order = 2),
                LessonEntity(7, 2, "AND, OR y NOT", "Combina condiciones sin enredarte", "DONE", stars = 3, order = 3),
                LessonEntity(8, 2, "ORDER BY y LIMIT", "Ordena y limita cuantos resultados ves", "DONE", stars = 2, order = 4),
                LessonEntity(9, 2, "NULL: el valor misterioso", "IS NULL, IS NOT NULL y por que importa", "DONE", stars = 2, order = 5),

                // Mundo 2 — active (1 done, 1 active, 4 locked)
                LessonEntity(10, 3, "COUNT: cuantos hay", "La funcion mas usada en cualquier reporte", "DONE", stars = 3, order = 1),
                LessonEntity(11, 3, "SUM y AVG", "Totales y promedios en una linea", "ACTIVE", progressPct = 60, order = 2),
                LessonEntity(12, 3, "MIN, MAX y DISTINCT", "Extremos y valores unicos", "LOCKED", order = 3),
                LessonEntity(13, 3, "GROUP BY: agrupa por categoria", "El corazon de los reportes agrupados", "LOCKED", order = 4),
                LessonEntity(14, 3, "HAVING: filtra tus grupos", "Como WHERE pero para grupos", "LOCKED", order = 5),
                LessonEntity(15, 3, "Proyecto: reporte de ventas", "Un reporte real con datos de una tiendita", "LOCKED", isProject = true, xpReward = 30, order = 6),

                // Mundo 3 — locked
                LessonEntity(16, 4, "Tipos de datos: VARCHAR, INT, DATE", "Entiende que tipo de dato vive en cada columna", "LOCKED", order = 1),
                LessonEntity(17, 4, "Formatear fechas", "DATE_FORMAT, YEAR(), MONTH(), DAY()", "LOCKED", order = 2),
                LessonEntity(18, 4, "Filtrar por rango de fechas", "Reportes por semana, mes y ano", "LOCKED", order = 3),
                LessonEntity(19, 4, "CONCAT y TRIM", "Limpiar y combinar texto en tus resultados", "LOCKED", order = 4),
                LessonEntity(20, 4, "CASE WHEN: semaforos en reportes", "Clasifica resultados con logica condicional", "LOCKED", order = 5),
                LessonEntity(21, 4, "Proyecto: reporte mensual", "Ventas por mes con etiquetas personalizadas", "LOCKED", isProject = true, xpReward = 30, order = 6),

                // Mundo 4 — locked
                LessonEntity(22, 5, "Por que existen los JOINs?", "El problema que resuelven, con un ejemplo visual", "LOCKED", order = 1),
                LessonEntity(23, 5, "INNER JOIN", "Solo los registros que hacen match en ambas tablas", "LOCKED", order = 2),
                LessonEntity(24, 5, "LEFT JOIN", "Todos los de la izquierda, aunque no tengan pareja", "LOCKED", order = 3),
                LessonEntity(25, 5, "JOIN con mas de dos tablas", "Clientes + pedidos + productos en una query", "LOCKED", order = 4),
                LessonEntity(26, 5, "Aliases en JOINs", "Codigo limpio cuando trabajas con varias tablas", "LOCKED", order = 5),
                LessonEntity(27, 5, "Proyecto: reporte de clientes", "Quien compro que y cuando, con nombres reales", "LOCKED", isProject = true, xpReward = 30, order = 6),

                // Mundo 5 — locked
                LessonEntity(28, 6, "Subconsultas basicas", "Una query dentro de otra para filtros complejos", "LOCKED", order = 1),
                LessonEntity(29, 6, "WITH (CTE): queries legibles", "Organiza queries largas sin volverte loco", "LOCKED", order = 2),
                LessonEntity(30, 6, "CASE WHEN anidado", "Logica multiple dentro de una sola columna", "LOCKED", order = 3),
                LessonEntity(31, 6, "TOP N por categoria", "Los 3 mejores vendedores por region, por ejemplo", "LOCKED", order = 4),
                LessonEntity(32, 6, "Detectar duplicados", "Encuentra registros repetidos en tu tabla", "LOCKED", order = 5),
                LessonEntity(33, 6, "Proyecto final: dashboard en SQL", "5 queries que alimentan un dashboard real", "LOCKED", isProject = true, xpReward = 50, order = 6),

                // Mundo 6 — locked
                LessonEntity(34, 7, "Como leer un error de SQL", "Descodifica mensajes de error sin panico", "LOCKED", order = 1),
                LessonEntity(35, 7, "Convenciones de nombres", "snake_case, prefijos y buenas practicas de equipo", "LOCKED", order = 2),
                LessonEntity(36, 7, "SQL Injection en 5 minutos", "Por que no debes construir queries con strings", "LOCKED", order = 3),
                LessonEntity(37, 7, "MySQL vs PostgreSQL: diferencias clave", "Lo que cambia entre motores en la practica diaria", "LOCKED", order = 4),
                LessonEntity(38, 7, "Como documentar tus queries", "Comentarios que ayudan, no que estorban", "LOCKED", order = 5)
            )
        )
    }

    private suspend fun seedExercises() {
        val schema = "Tabla: employees (id, name, department, salary, hire_date)\nTabla: departments (id, name, budget, manager_id)"
        exerciseDaoProvider.get().insertAll(
            listOf(
                ExerciseEntity(1, 5, "Selecciona todas las columnas de employees", "Usa * para seleccionar todo", "SELECT * FROM employees", schema, 1, "BLOCK_ASSEMBLY"),
                ExerciseEntity(2, 5, "Selecciona solo name y salary de employees", "Lista los nombres separados por comas", "SELECT name , salary FROM employees", schema, 2, "BLOCK_ASSEMBLY"),
                ExerciseEntity(3, 6, "Encuentra empleados del departamento Engineering", "Usa WHERE department = '...'", "SELECT * FROM employees WHERE department = 'Engineering'", schema, 1, "BLOCK_ASSEMBLY"),
                ExerciseEntity(4, 6, "Empleados con salario mayor a 50000", "Usa el operador >", "SELECT * FROM employees WHERE salary > 50000", schema, 2, "BLOCK_ASSEMBLY"),
                ExerciseEntity(5, 8, "Lista empleados de mayor a menor salario", "Usa ORDER BY con DESC", "SELECT * FROM employees ORDER BY salary DESC", schema, 1, "BLOCK_ASSEMBLY"),
                ExerciseEntity(6, 10, "Cuenta el total de empleados", "Usa COUNT(*)", "SELECT COUNT(*) FROM employees", schema, 1),
                ExerciseEntity(7, 10, "Encuentra el salario promedio", "Usa AVG(nombre_columna)", "SELECT AVG(salary) FROM employees", schema, 2),
                ExerciseEntity(8, 13, "Cuenta empleados por departamento", "Usa GROUP BY department", "SELECT department , COUNT(*) FROM employees GROUP BY department", schema, 1),
                ExerciseEntity(9, 23, "Combina employees con sus departamentos via JOIN", "Usa INNER JOIN ... ON ...", "SELECT e.name , d.name FROM employees e INNER JOIN departments d ON e.department = d.name", schema, 1)
            )
        )
    }

    private suspend fun seedUserProfile() {
        userProfileDaoProvider.get().insertDefault(
            UserProfileEntity(
                id = 1,
                displayName = "",
                level = 1,
                xp = 0,
                xpToNextLevel = 100,
                streak = 0,
                coins = 0,
                hearts = 5,
                exercisesSolved = 0,
                worldsCompleted = 0
            )
        )
    }

    private suspend fun seedTrophies() {
        trophyDaoProvider.get().insertAll(
            listOf(
                TrophyEntity(1, 0, "\uD83D\uDDFA\uFE0F", "Ya entendi que es!", isUnlocked = true),
                TrophyEntity(2, 1, "\uD83D\uDD0D", "Rey del SELECT", isUnlocked = true),
                TrophyEntity(3, 2, "\uD83E\uDDEE", "Contador nato", isUnlocked = false),
                TrophyEntity(4, 3, "\uD83D\uDCC5", "Maestro de fechas", isUnlocked = false),
                TrophyEntity(5, 4, "\uD83D\uDD17", "JOIN master", isUnlocked = false),
                TrophyEntity(6, 5, "\uD83D\uDE80", "Reportero SQL", isUnlocked = false),
                TrophyEntity(7, 6, "\uD83D\uDCBC", "SQL pro", isUnlocked = false)
            )
        )
    }
}
