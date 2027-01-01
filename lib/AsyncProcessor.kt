class SimpleController(private val state: Int = 18) {
    fun handle(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 18) % 997
        }
        return total
    }
}

fun main() {
    println(SimpleController().handle(18))
}
