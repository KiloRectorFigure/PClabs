class StreamProvider(private val state: Int = 73) {
    fun fetch(count: Int): Int {
        var acc = 0
        for (i in 0 until count) {
            acc += (state + i * 73) % 997
        }
        return acc
    }
}

fun main() {
    println(StreamProvider().fetch(73))
}
