import network.sources.GitHubApi

class Form{
    var username : String? = null
    var email : String? = null
    var name: String? = null
}

class User constructor(
    val username: String,
    val email: String,
    val name: String? = null
){

    fun getInfo(): String = "User info: username = $username, email = $email, name = $name"


    class BuilderFromConsole(val form: Form) {
        fun build() = User(
            username = form.username!!,
            email = form.email!!,
            name = form.name
        )
    }

    class BuilderFromDb(val dbService: DbService, val username: String) {
        fun build() = dbService.getUserByUsername(this.username) ?: throw IllegalArgumentException("User not found")
    }

    class BuilderFromGithub(val api: GitHubApi, val username: String) {
        fun build() : User {
            val response = api.getUserByLogin(username).execute()
            if (!response.isSuccessful) {
                throw IllegalArgumentException("GitHub user not found or error: ${response.code()}")
            }
            val dto = response.body() ?: throw IllegalArgumentException("GitHub user response is empty")
            return User(
                username = dto.username,
                email = dto.email ?: "",
                name = dto.name
            )
        }
    }
}