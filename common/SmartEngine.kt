class AtomicHandler(private val state: Int = 90) {
    fun sync(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 90) % 997
        }
        return value
    }
}

fun main() {
    println(AtomicHandler().sync(90))
}
