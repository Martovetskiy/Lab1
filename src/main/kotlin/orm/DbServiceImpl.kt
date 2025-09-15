package orm

import DbService
import User
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import orm.tables.Users

class DbServiceImpl(): DbService {
    init {
        Database.connect(
            url = "jdbc:sqlite:sample.db",
            driver = "org.sqlite.JDBC"
        )

        transaction {
            SchemaUtils.create(Users)
        }
    }

    override fun insertUser(user: User): Int {
        val exUser = getUserByUsername(user.username)
        if (exUser != null) {
            throw IllegalArgumentException("User with username ${user.username} already exists")
        }

        return transaction {
            val insertStatement = Users.insert {
                it[username] = user.username
                it[email] = user.email
                it[name] = user.name
            }
            insertStatement[Users.id].value
        }
    }

    override fun getUserByUsername(username: String): User? {
        return transaction {
            val result = Users.select { Users.username eq username }.firstOrNull()
            if (result != null) {
                User(
                    username = result[Users.username],
                    email = result[Users.email],
                    name = result[Users.name]
                )
            } else {
                null
            }
        }
    }

    override fun getUserByEmail(email: String): User? {
        return transaction {
            val result = Users.select { Users.email eq email }.firstOrNull()
            if (result != null) {
                User(
                    username = result[Users.username],
                    email = result[Users.email],
                    name = result[Users.name]
                )
            } else {
                null
            }
        }
    }
}