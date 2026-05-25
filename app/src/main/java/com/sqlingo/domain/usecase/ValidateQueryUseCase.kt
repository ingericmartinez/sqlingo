package com.sqlingo.domain.usecase

import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import javax.inject.Inject

class ValidateQueryUseCase @Inject constructor() {

    fun execute(userQuery: String, expectedQuery: String, db: SQLiteDatabase): ValidationResult {
        return try {
            val userCursor = db.rawQuery(userQuery, null)
            val expectedCursor = db.rawQuery(expectedQuery, null)
            val userResults = cursorToList(userCursor)
            val expectedResults = cursorToList(expectedCursor)
            userCursor.close()
            expectedCursor.close()

            if (userResults == expectedResults) {
                ValidationResult.Correct
            } else {
                ValidationResult.Incorrect(
                    "Your query returned ${userResults.size} rows, expected ${expectedResults.size}"
                )
            }
        } catch (e: Exception) {
            ValidationResult.Error(e.message ?: "Invalid SQL syntax")
        }
    }

    private fun cursorToList(cursor: Cursor): List<Map<String, String?>> {
        val results = mutableListOf<Map<String, String?>>()
        while (cursor.moveToNext()) {
            val row = mutableMapOf<String, String?>()
            for (i in 0 until cursor.columnCount) {
                row[cursor.getColumnName(i)] = cursor.getString(i)
            }
            results.add(row)
        }
        return results
    }
}

sealed class ValidationResult {
    data object Correct : ValidationResult()
    data class Incorrect(val hint: String) : ValidationResult()
    data class Error(val message: String) : ValidationResult()
}
