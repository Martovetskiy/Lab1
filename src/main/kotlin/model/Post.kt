package model

abstract class Post {
    abstract val id: Int
    abstract val title: String
    abstract val content: String
}

data class VKPost(
    override val id: Int,
    override val title: String,
    override val content: String,
    val vkSpecificField: List<String>
) : Post()

data class TGPost(
    override val id: Int,
    override val title: String,
    override val content: String,
    val tgSpecificField: String
) : Post()

class VKPostBuilder {
    private var id: Int = 0
    private var title: String = ""
    private var content: String = ""
    private var vkSpecificField: List<String> = emptyList()

    fun setId(id: Int) = apply { this.id = id }
    fun setTitle(title: String) = apply { this.title = title }
    fun setContent(content: String) = apply { this.content = content }
    fun setVkSpecificField(vkSpecificField: List<String>) = apply { this.vkSpecificField = vkSpecificField }

    fun build(): VKPost {
        return VKPost(id, title, content, vkSpecificField)
    }
}

class TGPostBuilder {
    private var id: Int = 0
    private var title: String = ""
    private var content: String = ""
    private var tgSpecificField: String = ""

    fun setId(id: Int) = apply { this.id = id }
    fun setTitle(title: String) = apply { this.title = title }
    fun setContent(content: String) = apply { this.content = content }
    fun setTgSpecificField(tgSpecificField: String) = apply { this.tgSpecificField = tgSpecificField }

    fun build(): TGPost {
        return TGPost(id, title, content, tgSpecificField)
    }
}

interface PostFactory<T : Post> {
    fun build(builder: Any): T
}

class VKPostFactory : PostFactory<VKPost> {
    override fun build(builder: Any): VKPost {
        require(builder is VKPostBuilder) { "model.VKPostFactory требует model.VKPostBuilder" }
        return builder.build()
    }
}

class TGPostFactory : PostFactory<TGPost> {
    override fun build(builder: Any): TGPost {
        require(builder is TGPostBuilder) { "model.TGPostFactory требует model.TGPostBuilder" }
        return builder.build()
    }
}
