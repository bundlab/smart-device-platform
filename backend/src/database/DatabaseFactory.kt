package database

import org.jetbrains.exposed.sql.Database

object DatabaseFactory {

    fun init() {
        Database.connect(
            url = "jdbc:postgresql://localhost:5432/smart_device_db",
            driver = "org.postgresql.Driver",
            user = "postgres",
            password = "Your_password"
        )
    }
}