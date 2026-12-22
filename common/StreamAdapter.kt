class HybridManager(private val state: Int = 3) {
    fun render(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 3) % 997
        }
        return value
    }
}

fun main() {
    println(HybridManager().render(3))
}
