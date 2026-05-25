package com.sqlingo.data.repository

import com.sqlingo.data.local.practice.PracticeDbHelper
import com.sqlingo.data.local.practice.TableSchema
import com.sqlingo.data.source.SqlExamplesDataSource
import com.sqlingo.domain.model.QueryResult
import com.sqlingo.domain.model.SqlExample
import com.sqlingo.domain.repository.PlaygroundRepository
import javax.inject.Inject

class PlaygroundRepositoryImpl @Inject constructor(
    private val dbHelper: PracticeDbHelper,
    private val examplesDataSource: SqlExamplesDataSource
) : PlaygroundRepository {

    override fun getTableSchemas(): List<TableSchema> = dbHelper.getTableSchemas()

    override fun executeQuery(sql: String): QueryResult = dbHelper.executeQuery(sql)

    override fun getExamples(): List<SqlExample> = examplesDataSource.getExamples()
}
