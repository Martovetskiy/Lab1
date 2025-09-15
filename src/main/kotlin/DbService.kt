interface DbService {
    fun insertUser(user: User): Int
    fun getUserByUsername(username: String): User?
    fun getUserByEmail(email: String): User?
}