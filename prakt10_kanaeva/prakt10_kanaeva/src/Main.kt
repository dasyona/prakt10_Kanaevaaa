fun main() {
    val demo = Demo()

    println("Базовые классы")
    val base1 = BaseComputer("Asus", 2400, 4096)
    val base2 = BaseComputer("LG", 3200, 8192)
    val base3 = BaseComputer("HONOr", 3600, 16384)
    demo.show(base1)
    demo.show(base2)
    demo.show(base3)
    println("Классы-потомки")
    val child1 = ChildComputer("Asus1", 3800, 32768, 512)
    val child2 = ChildComputer("LG2", 5000, 65536, 1024)
    val child3 = ChildComputer("Honor3", 4500, 131072, 2048)
    demo.show(child1)
    demo.show(child2)
    demo.show(child3)
}