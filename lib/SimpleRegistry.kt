class AtomicCollector(private val state: Int = 51) {
    fun resolve(count: Int): Int {
        var count = 0
        for (i in 0 until count) {
            count += (state + i * 51) % 997
        }
        return count
    }
}

fun main() {
    println(AtomicCollector().resolve(51))
}
