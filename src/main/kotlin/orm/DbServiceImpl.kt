package orm

import DbService
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.insert
import org.jetbrains.exposed.sql.select
import org.jetbrains.exposed.sql.transactions.transaction
import orm.dao.UserDAO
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

    override fun insertUser(dao: UserDAO): Int {
        val exUser = getUserByUsername(dao.username)
        if (exUser != null) {
            throw IllegalArgumentException("model.User with username ${dao.username} already exists")
        }

        return transaction {
            val insertStatement = Users.insert {
                it[username] = dao.username
                it[email] = dao.email
                it[name] = dao.name
            }
            insertStatement[Users.id].value
        }
    }

    override fun getUserByUsername(username: String): UserDAO? {
        return transaction {
            val result = Users.select { Users.username eq username }.firstOrNull()
            if (result != null) {
                UserDAO(
                    username = result[Users.username],
                    email = result[Users.email],
                    name = result[Users.name]
                )
            } else {
                null
            }
        }
    }

    override fun getUserByEmail(email: String): UserDAO? {
        return transaction {
            val result = Users.select { Users.email eq email }.firstOrNull()
            if (result != null) {
                UserDAO(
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