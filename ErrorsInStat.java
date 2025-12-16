public class App {
    final static int START_COUNTER;
    static {
        START_COUNTER = Integer.parseInt("Y-"); // Здесь произойдет исключение
    }
    public static void main(String[] args) {
        System.out.println("Hello"); // Этот код не выполнится
    }
}
// Что произойдет при выполнении данного кода:
// При загрузке класса App будет выполнен статический блок инициализации
// В строке Integer.parseInt("Y-") будет выброшено исключение NumberFormatException,
// так как строка "Y-" не может быть преобразована в целое число
// Поскольку исключение происходит в статическом блоке и не перехватывается,
// оно будет выброшено как ExceptionInInitializerError
// Метод main не будет выполнен, программа завершится с ошибкой
// Не будет выведено "Hello"
