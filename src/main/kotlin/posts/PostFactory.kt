package posts

interface PostFactory {
    fun createPost(text: String): Post
}

class VkPostFactory : PostFactory {
    override fun createPost(text: String): Post = VkPost(text)
}

class TelegramPostFactory : PostFactory {
    override fun createPost(text: String): Post = TelegramPost(text)
}

