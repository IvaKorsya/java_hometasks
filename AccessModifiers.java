public class AccessModifiers {
    public static void main(String[] args) {
        Square square = new Square(5.0);
        
        // Доступ к public методу
        System.out.println("Площадь квадрата: " + square.getArea());
        
        // Доступ к protected методу
        square.displayInfo(); // работает, так как в одном пакете
        
        // Доступ к методу с доступом по умолчанию
        square.printDefault(); // работает, так как в одном пакете
        
        // Приватные члены недоступны
        // square.side = 10.0; // Ошибка компиляции
        // square.calculateArea(); // Ошибка компиляции
    }
}

class Square {
    private double side; // private доступ - только внутри класса
    double defaultValue = 1.0; // доступ по умолчанию
    protected String name = "Квадрат"; // protected доступ
    public int id = 1; // public доступ - везде
    
    public Square(double side) {
        this.side = side;
    }
    
    private double calculateArea() { // private метод
        return side * side;
    }
    
    double printDefault() { // метод с доступом по умолчанию
        System.out.println("Метод с доступом по умолчанию: " + defaultValue);
        return defaultValue;
    }
    
    protected void displayInfo() { // protected метод
        System.out.println("Protected метод: " + name);
    }
    
    public double getArea() { // public метод
        return calculateArea(); // вызов private метода внутри класса
    }
}
