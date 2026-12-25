package codecollection.snippets.json

import kotlinx.serialization.SerializationException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class HandleUnknownKeysTest {

    @Test
    fun `decodes known fields and skips extra properties`() {
        val input = """{"id":7,"author":{"name":"Ada"},"title":"Orbits","available":true}"""

        assertEquals(HandleUnknownKeys.Book(7, "Orbits"), HandleUnknownKeys.decodeBook(input))
    }

    @Test
    fun `still requires fields declared by the data class`() {
        assertFailsWith<SerializationException> {
            HandleUnknownKeys.decodeBook("""{"id":7,"name":"Orbits"}""")
        }
    }
}
