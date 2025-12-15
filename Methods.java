public class Methods {
    public static void main(String[] args) {
        // Пример перегрузки методов
        Square square1 = new Square(5);
        Square square2 = new Square();
        Circle circle1 = new Circle(3);
        Circle circle2 = new Circle();
        
        System.out.println("Площадь квадрата 1: " + square1.calculateArea());
        System.out.println("Площадь квадрата 2: " + square2.calculateArea());
        System.out.println("Площадь квадрата с множителем: " + square1.calculateArea(2));
        
        System.out.println(square1.getInfo());
        System.out.println("Площадь: " + square1.calculateArea());
        
        System.out.println(circle1.getInfo());
        System.out.println("Площадь: " + circle1.calculateArea());
        
        // Полиморфизм
        Figure[] figures = {square1, circle1, new Square(2), new Circle(1)};
        for (Figure figure : figures) {
            System.out.println(figure.getInfo() + ", Площадь: " + figure.calculateArea());
        }
    }
}

// Базовый класс
abstract class Figure {
    // Перегрузка методов в базовом классе
    public abstract double calculateArea();
    
    // Перегруженный метод
    public double calculateArea(double multiplier) {
        return calculateArea() * multiplier;
    }
    
    // Метод без возвращаемого значения
    public void printInfo() {
        System.out.println("Фигура");
    }
    
    // Абстрактный метод для переопределения
    public abstract String getInfo();
}

// Класс Квадрат
class Square extends Figure {
    private double side;
    
    // Перегрузка конструкторов
    public Square(double side) {
        this.side = side;
    }
    
    public Square() {
        this.side = 1.0; // Значение по умолчанию
    }
    
    // Переопределение абстрактного метода
    @Override
    public double calculateArea() {
        return side * side;
    }
    
    // Переопределение метода без возвращаемого значения
    @Override
    public void printInfo() {
        System.out.println("Квадрат со стороной: " + side);
    }
    
    // Переопределение метода getInfo
    @Override
    public String getInfo() {
        return "Квадрат [сторона = " + side + "]";
    }
    
    // Перегрузка метода
    public double calculatePerimeter() {
        return 4 * side;
    }
}

// Класс Круг
class Circle extends Figure {
    private double radius;
    
    // Перегрузка конструкторов
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public Circle() {
        this.radius = 1.0; // Значение по умолчанию
    }
    
    // Переопределение абстрактного метода
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    // Перегрузка метода calculateArea в подклассе
    public double calculateArea(boolean useHighPrecision) {
        if (useHighPrecision) {
            return Math.PI * radius * radius;
        }
        return 3.14 * radius * radius;
    }
    
    // Переопределение метода без возвращаемого значения
    @Override
    public void printInfo() {
        System.out.println("Круг с радиусом: " + radius);
    }
    
    // Переопределение метода getInfo
    @Override
    public String getInfo() {
        return "Круг [радиус = " + radius + "]";
    }
    
    // Специфичный метод для Circle
    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }
}
