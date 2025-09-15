import network.RetrofitClient
import network.sources.GitHubApi
import orm.DbServiceImpl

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
            User
                .BuilderFromConsole(form)
                .build()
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
            "1" -> User.BuilderFromConsole(form).build()
            "2" -> User.BuilderFromDb(dbService, form.username!!).build()
            "3" -> User.BuilderFromGithub(api, form.username!!).build()
            else -> throw IllegalArgumentException("Invalid source selected")
        }
        println("User created: ${user.getInfo()}")
    } catch (e: Exception) {
        println("Error: ${e.message}")
    }

    // Демонстрация фабрики постов
    println("\nВыберите соцсеть для поста:")
    println("1. VK")
    println("2. Telegram")
    val postSource = readLine()
    println("Введите текст поста:")
    val postText = readLine() ?: ""

    val postFactory = when (postSource) {
        "1" -> posts.VkPostFactory()
        "2" -> posts.TelegramPostFactory()
        else -> null
    }
    if (postFactory != null) {
        val post = postFactory.createPost(postText)
        println("Пост создан: ${post.getContent()}")
    } else {
        println("Некорректный выбор соцсети")
    }
}
