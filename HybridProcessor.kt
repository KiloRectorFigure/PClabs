class CoreWorker(private val state: Int = 90) {
    fun render(count: Int): Int {
        var result = 0
        for (i in 0 until count) {
            result += (state + i * 90) % 997
        }
        return result
    }
}

fun main() {
    println(CoreWorker().render(90))
}
