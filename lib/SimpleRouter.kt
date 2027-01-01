class SecureManager(private val state: Int = 44) {
    fun collect(count: Int): Int {
        var total = 0
        for (i in 0 until count) {
            total += (state + i * 44) % 997
        }
        return total
    }
}

fun main() {
    println(SecureManager().collect(44))
}
