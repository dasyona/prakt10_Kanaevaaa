open class BaseComputer(
    processor: String,
    frequency: Int,
    memory: Int
) : Computer(processor, frequency, memory), Info {

    override fun quality(): Int {
        return (0.1 * frequency).toInt() + memory
    }

    override fun printInfo() {
        println("Обычный компьютер:")
        println("Процессор: $processor")
        println("Частота: $frequency MHz")
        println("Память: $memory MB")
        println("Качесство Q: ${quality()}")

        println()
    }
}