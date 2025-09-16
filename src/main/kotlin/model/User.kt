package model

import DbService
import network.dto.toModel
import network.services.UserService
import orm.dao.toModel

class Form{
    var username : String? = null
    var email : String? = null
    var name: String? = null
}

class User(
    val username: String,
    val email: String,
    val name: String? = null
){
    fun getInfo(): String = "model.User info: username = $username, email = $email, name = $name"

    companion object {
        fun create(block: Builder.() -> Unit) = Builder().apply(block).build()
    }

    class Builder {
        var username: String? = null
        var email: String? = null
        var name: String? = null

        fun useDb(db: DbService, username: String) = apply {
            val user = (db.getUserByUsername(username)
                ?: throw IllegalArgumentException("model.User with username $username not found in database"))
                .toModel()

            this.username = username
            this.email = user.email
            this.name = user.name
        }

        fun useForm(form: Form) = apply {
            this.username = form.username
            this.email = form.email
            this.name = form.name
        }

        fun useGitHub(serviceApi: UserService, username: String) = apply {
            val response = serviceApi.getUserByLogin(username).execute()
            val user = (response.body() ?:
                throw IllegalArgumentException("GitHub user with username $username not found"))
                .toModel()
            this.username = user.username
            this.email = user.email
            this.name = user.name
        }

        fun build() = User(
            username = username ?: throw IllegalArgumentException("Username is required"),
            email = email ?: throw IllegalArgumentException("Email is required"),
            name = name
        )
    }

//    class BuilderFromConsole(val form: model.Form) {
//        fun build() = model.User(
//            username = form.username!!,
//            email = form.email!!,
//            name = form.name
//        )
//    }
//
//    class BuilderFromDb(val dbService: DbService, val username: String) {
//        fun build(): model.User {
//            val userDAO = dbService.getUserByUsername(this.username)
//                ?: throw IllegalArgumentException("model.User not found")
//            return model.User(
//                username = userDAO.username,
//                email = userDAO.email,
//                name = userDAO.name
//            )
//        }
//    }
//
//    class BuilderFromGithub(val api: GitHubApi, val username: String) {
//        fun build() : model.User {
//            val response = api.getUserByLogin(username).execute()
//            if (!response.isSuccessful) {
//                throw IllegalArgumentException("GitHub user not found or error: ${response.code()}")
//            }
//            val dto = response.body() ?: throw IllegalArgumentException("GitHub user response is empty")
//            return model.User(
//                username = dto.username,
//                email = dto.email ?: "",
//                name = dto.name
//            )
//        }
//    }
}