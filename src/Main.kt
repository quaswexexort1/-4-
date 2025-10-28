class Pair<A, B>(val first: A, val second: B) {         //Конструктор с двумя параметрами.
    override fun toString(): String {                   // Метод toString() для удобного вывода.
        return "Pair($first, $second)"
    }
}

//функция swap()
fun <A, B> Pair<A, B>.swap(): Pair<B, A> {
    return Pair(second, first)
}

fun main() {
    //Демонстрация использования
    val pair = Pair("Hello", 42)
    println("Исходная пара: $pair")

    //Использование функции swap()
    val swappedPair = pair.swap()
    println("После swap(): $swappedPair")
}