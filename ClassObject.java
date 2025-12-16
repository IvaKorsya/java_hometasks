public class ClassObject {
    public static void main(String[] args) {
        Square square1 = new Square(5.0);
        Square square2 = new Square(5.0);
        Square square3 = new Square(10.0);
        Square square4 = square1;

        // Сравнение объектов
        System.out.println("square1.equals(square2): " + square1.equals(square2)); // true - одинаковые стороны
        System.out.println("square1.equals(square3): " + square1.equals(square3)); // false - разные стороны
        System.out.println("square1.equals(square4): " + square1.equals(square4)); // true - одна и та же ссылка
        System.out.println("square1.equals(null): " + square1.equals(null)); // false
        System.out.println();
    }
}

class Square {
    private double side;
    
    public Square(double side) {
        this.side = side;
    }
    
    @Override
    public boolean equals(Object obj) {
        // 1. Проверка на ссылочное равенство
        if (this == obj) {
            return true;
        }
        
        // 2. Проверка на null
        if (obj == null) {
            return false;
        }
        
        // 3. Проверка на совместимость типов
        if (getClass() != obj.getClass()) {
            return false;
        }
        
        // 4. Приведение типа и сравнение полей
        Square other = (Square) obj;
        
        //для корректного сравнения double значений
        return Double.compare(this.side, other.side) == 0;
    }
}
