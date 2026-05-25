package com.sqlingo.domain.repository

import com.sqlingo.data.local.practice.TableSchema
import com.sqlingo.domain.model.QueryResult
import com.sqlingo.domain.model.SqlExample

interface PlaygroundRepository {
    fun getTableSchemas(): List<TableSchema>
    fun executeQuery(sql: String): QueryResult
    fun getExamples(): List<SqlExample>
}
