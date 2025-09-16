import model.Form
import model.TGPostBuilder
import model.TGPostFactory
import model.User
import model.VKPostBuilder
import model.VKPostFactory
import network.RetrofitClient
import network.services.UserService
import network.sources.GitHubApi
import orm.DbServiceImpl
import orm.dao.UserDAO

fun main() {
    val dbService = DbServiceImpl()
    val retrofit = RetrofitClient.getClient()
    val api = retrofit.create(GitHubApi::class.java)
    val form = Form()

    form.username = "Martovetskiy"
    form.email = "stepan.bodnar43@gmail.com"
    form.name = "Stepan Bodnar"

    try {
        dbService.insertUser(
            UserDAO(
                form.username!!,
                form.email!!,
                form.name
            )
        )
    }
    catch (e: Exception) {
        println(e.message)
    }

    println("Select user source:")
    println("1. Console")
    println("2. Database")
    println("3. GitHub")
    val source = readLine()
    try {
        val user = when (source) {
            "1" -> User.Builder().useForm(form).build()
            "2" -> User.Builder().useDb(dbService, form.username!!).build()
            "3" -> User.Builder().useGitHub(UserService(api), form.username!!).build()
            else -> throw IllegalArgumentException("Invalid source selected")
        }
        println("model.User created: ${user.getInfo()}")
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }

    val vkBuilder = VKPostBuilder()
        .setTitle("Title VK")
        .setContent("Content VK")
        .setVkSpecificField(listOf("field1", "field2"))

    val vkPost = List(10) { index ->
        VKPostFactory().build(
            vkBuilder.setId(index+1)
        )
    }

    for (post in vkPost) {
        println("model.VKPost create: id=${post.id}, title=${post.title}, content=${post.content}, tgSpecificField=${post.vkSpecificField}")
    }

    val tgBuilder = TGPostBuilder()
        .setTitle("Title TG")
        .setContent("Content TG")
        .setTgSpecificField("tgField")

    val tgPosts = List(10) { index ->
        TGPostFactory().build(
            tgBuilder.setId(index + 1)
        )
    }

    for (post in tgPosts) {
        println("model.TGPost create: id=${post.id}, title=${post.title}, content=${post.content}, tgSpecificField=${post.tgSpecificField}")
    }

}
