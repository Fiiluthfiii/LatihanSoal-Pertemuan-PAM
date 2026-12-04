package com.example.mobileappminggu1.data.local

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File
import java.util.Properties

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val file = File(System.getProperty("user.home"), ".mobileappminggu1-laporan.db")
        return JdbcSqliteDriver(
            url = "jdbc:sqlite:${file.absolutePath}",
            properties = Properties(),
            schema = LaporanDatabase.Schema,
        )
    }
}
