class AtomicAdapter(private val state: Int = 92) {
    fun dispatch(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 92) % 997
        }
        return value
    }
}

fun main() {
    println(AtomicAdapter().dispatch(92))
}
