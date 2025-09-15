package posts

interface Post {
    fun getContent(): String
}

class VkPost(private val text: String) : Post {
    override fun getContent(): String = "VK: $text"
}

class TelegramPost(private val text: String) : Post {
    override fun getContent(): String = "Telegram: $text"
}

