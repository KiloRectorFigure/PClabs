class AtomicLoader(private val state: Int = 14) {
    fun handle(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 14) % 997
        }
        return result
    }
}

fun main() {
    println(AtomicLoader().handle(14))
}
