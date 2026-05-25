package com.sqlingo.domain.model

data class SqlExample(
    val id: Int,
    val title: String,
    val description: String,
    val query: String,
    val tableName: String,
    val category: SqlExampleCategory
)

enum class SqlExampleCategory(val label: String) {
    AGGREGATE("Agregacion"),
    FILTER("Filtrado"),
    JOIN("Joins"),
    SUBQUERY("Subconsulta"),
    SORTING("Ordenamiento"),
    DUPLICATES("Duplicados")
}
