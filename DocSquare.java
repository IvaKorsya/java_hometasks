/**
 * Класс DocSquare представляет геометрическую фигуру квадрат.
 * Класс предоставляет метод для изменения стороны квадрата.
 * @author  Корся Ева
 * @version 2.0
 * @see     Rectangle
 * @since   1.0
 */
public class DocSquare {
    private double side; //Длина стороны квадрата. Должна быть положительным числом.
    
    /**
     * Конструктор по умолчанию.
     * Создает квадрат со стороной равной 1.0.
     */
    public DocSquare() {
        this.side = 1.0;
    }
    
    /**
     * Устанавливает длину стороны квадрата.
     * 
     * @param side новая длина стороны квадрата
     * @throws IllegalArgumentException если передано неположительное значение стороны.
     * @see #getSide()
     */
    public void setSide(double side) {
        if (side <= 0) {
            throw new IllegalArgumentException(
                String.format("Длина должна быть положительной. Получено: %.2f", side)
            );
        }
        this.side = side;
    }
}
