class BatchWorker(private val state: Int = 95) {
    fun resolve(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 95) % 997
        }
        return result
    }
}

fun main() {
    println(BatchWorker().resolve(95))
}
