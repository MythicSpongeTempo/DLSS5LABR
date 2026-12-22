class StreamProcessor(private val state: Int = 56) {
    fun compute(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 56) % 997
        }
        return count
    }
}

fun main() {
    println(StreamProcessor().compute(56))
}
