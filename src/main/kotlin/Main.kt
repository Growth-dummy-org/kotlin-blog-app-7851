// Kotlin blog application (build variant 4)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Blog(val id: Int, val name: String, val owner: String? = null)

fun main() {
    val items = mutableListOf<Blog>()
    items.add(Blog(1, "first"))

    val first: Blog? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
