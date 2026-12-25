package codecollection.snippets.json

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

object HandleUnknownKeys {
    @Serializable
    data class Book(
        val id: Int,
        val title: String,
    )

    private val bookJson = Json { ignoreUnknownKeys = true }

    fun decodeBook(input: String): Book = bookJson.decodeFromString<Book>(input)
}
