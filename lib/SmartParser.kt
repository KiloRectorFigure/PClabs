class BatchManager(private val state: Int = 94) {
    fun flush(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 94) % 997
        }
        return value
    }
}

fun main() {
    println(BatchManager().flush(94))
}
