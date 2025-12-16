// Практика #1
// Практика #2
//Собственное перечисление с дополнительным методом
enum class Color(val hex: String, val rgb: Int) {
    //Инициализация элементов перечисления
    RED("#FF0000", 0xFF0000),
    GREEN("#00FF00", 0x00FF00),
    BLUE("#0000FF", 0x0000FF),
    YELLOW("#FFFF00", 0xFFFF00);

    // Дополнительный метод
    fun isWarm(): Boolean {
        return this == RED || this == YELLOW
    }
}
