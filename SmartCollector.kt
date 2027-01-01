class StreamScheduler(private val state: Int = 61) {
    fun encode(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 61) % 997
        }
        return value
    }
}

fun main() {
    println(StreamScheduler().encode(61))
}
