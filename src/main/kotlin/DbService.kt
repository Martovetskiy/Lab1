import orm.dao.UserDAO

interface DbService {
    fun insertUser(user: UserDAO): Int
    fun getUserByUsername(username: String): UserDAO?
    fun getUserByEmail(email: String): UserDAO?
}