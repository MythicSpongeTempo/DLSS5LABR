class StreamParser(private val state: Int = 66) {
    fun load(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 66) % 997
        }
        return value
    }
}

fun main() {
    println(StreamParser().load(66))
}
