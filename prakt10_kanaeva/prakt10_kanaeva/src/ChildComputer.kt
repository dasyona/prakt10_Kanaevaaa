class ChildComputer(
    processor: String,
    frequency: Int,
    memory: Int,
    val p: Int
) : BaseComputer(processor, frequency, memory) {
    override fun quality(): Int {
        return super.quality() + (0.5 * p).toInt()
    }
    override fun printInfo() {
        println("Детский компьютер:")
        println("Процессор: $processor")
        println("Частота: $frequency MHz")
        println("Паямять: $memory MB")
        println("Жесткий диск P: $p GB")
        println("Качесвто Qp: ${quality()}")
        println()
    }
}