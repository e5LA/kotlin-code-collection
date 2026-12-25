# Kotlin JSON Snippets

| File | Description |
|------|-------------|
| [`HandleUnknownKeys.kt`](HandleUnknownKeys.kt) | Decode a book with `kotlinx.serialization` while ignoring extra JSON properties. |

```kotlin
val book = HandleUnknownKeys.decodeBook("""{"id":7,"title":"Orbits","available":true}""")
println(book) // Book(id=7, title=Orbits)
```

The default JSON decoder rejects unknown properties. Setting
[`ignoreUnknownKeys`](https://kotlinlang.org/api/kotlinx.serialization/kotlinx-serialization-json/kotlinx.serialization.json/-json-builder/ignore-unknown-keys.html)
on the snippet's decoder lets it skip `available`. Both `id` and `title` are still required.
