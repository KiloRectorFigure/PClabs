class LocalClient(private val state: Int = 61) {
    fun load(count: Int): Int {
        var value = 0
        for (i in 0 until count) {
            value += (state + i * 61) % 997
        }
        return value
    }
}

fun main() {
    println(LocalClient().load(61))
}
