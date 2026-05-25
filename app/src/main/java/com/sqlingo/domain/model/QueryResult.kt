package com.sqlingo.domain.model

sealed class QueryResult {
    data class Success(
        val columns: List<String>,
        val rows: List<List<String?>>
    ) : QueryResult()

    data class Error(val message: String) : QueryResult()
}
