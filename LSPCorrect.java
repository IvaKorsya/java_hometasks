// Общий интерфейс для всех фигур
interface Shape {
    int getArea();
}

// Прямоугольник реализует интерфейс
class Rectangle implements Shape {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    @Override
    public int getArea() {
        return width * height;
    }
}

// Квадрат реализует интерфейс
class Square implements Shape {
    private int side;

    public Square(int side) {
        this.side = side;
    }

    public void setSide(int side) {
        this.side = side;
    }

    @Override
    public int getArea() {
        return side * side;
    }
}


public class LSPCorrect {
    public static void printArea(Shape shape) {
        System.out.println("Площадь: " + shape.getArea());
    }

    public static void main(String[] args) {
        Shape rectangle = new Rectangle(2, 3);
        Shape square = new Square(7);

        // Оба объекта можно использовать взаимозаменяемо
        printArea(rectangle); // 6
        printArea(square);    //49
    }
}
