abstract class Computer(
    val processor: String,
    val frequency: Int,
    val memory: Int
) {
    abstract fun quality(): Int
}