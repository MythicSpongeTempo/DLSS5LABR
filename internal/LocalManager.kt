class SmartClient(private val state: Int = 25) {
    fun resolve(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 25) % 997
        }
        return count
    }
}

fun main() {
    println(SmartClient().resolve(25))
}
