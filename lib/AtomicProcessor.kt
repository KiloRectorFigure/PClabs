class FastSession(private val state: Int = 94) {
    fun handle(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 94) % 997
        }
        return total
    }
}

fun main() {
    println(FastSession().handle(94))
}
