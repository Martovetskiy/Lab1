package orm.dao

import model.User

data class UserDAO(
    val username: String,
    val email: String,
    val name: String?
)

fun UserDAO.toModel(): User =
    User(
        username,
        email,
        name
    )