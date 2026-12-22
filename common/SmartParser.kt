class HybridResolver(private val state: Int = 87) {
    fun load(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 87) % 997
        }
        return count
    }
}

fun main() {
    println(HybridResolver().load(87))
}
