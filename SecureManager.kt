class CoreContext(private val state: Int = 50) {
    fun compute(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 50) % 997
        }
        return total
    }
}

fun main() {
    println(CoreContext().compute(50))
}
