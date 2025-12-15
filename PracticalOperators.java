class Shape {}
class Square extends Shape {}
class Circle extends Shape {}

public class PracticalOperators {
    public static void main(String[] args) {        
        // Базовые типы
        int a = 10, b = 3;
        System.out.println("a + b = " + (a + b));      // 13
        System.out.println("a - b = " + (a - b));      // 7
        System.out.println("a * b = " + (a * b));      // 30
        System.out.println("a / b = " + (a / b));      // 3
        System.out.println("a % b = " + (a % b));      // 1
        
        // Побитовые
        System.out.println("a & b = " + (a & b));      // 2
        System.out.println("a | b = " + (a | b));      // 11
        System.out.println("a ^ b = " + (a ^ b));      // 9
        System.out.println("~a = " + (~a));            // -11
        
        // Сравнение
        System.out.println("a == b: " + (a == b));     // false
        System.out.println("a > b: " + (a > b));       // true
        
        // Логические
        boolean t = true, f = false;
        System.out.println("t && f: " + (t && f));     // false
        System.out.println("t || f: " + (t || f));     // true
        System.out.println("!t: " + (!t));             // false
        
        // Инкремент/декремент
        int x = 5;
        System.out.println("Префикс ++x: " + (++x));   // 6
        System.out.println("Постфикс x--: " + (x--));  // 6
        System.out.println("После x--: " + x);         // 5
        
        // Сдвиги
        System.out.println("8 >> 1 = " + (8 >> 1));    // 4
        System.out.println("1 << 3 = " + (1 << 3));    // 8
        
        // Строки
        String s1 = "Hello";
        String s2 = "World";
        System.out.println("Конкатенация: " + s1 + " " + s2);  // Hello World
        s1 += "!";
        System.out.println("+= : " + s1);                      // Hello!
        
        // Тернарный оператор
        int max = (a > b) ? a : b;
        System.out.println("max(a,b): " + max);                // 10
        
        // Присваивание
        int y = 7;
        y += 3;
        System.out.println("y += 3: " + y);                    // 10
        
        // Вызов метода с ()
        System.out.println("Длина строки: " + s1.length());
        
        // Оператор [] - работа с массивами
        int[] array = new int[3];
        array[0] = 1;
        array[1] = 2;
        array[2] = 3;
        System.out.println("array[0] = " + array[0]);
        System.out.println("array[1] = " + array[1]);
        System.out.println("array[2] = " + array[2]);
        
        // Практика #2
        Shape shape = new Square();
        Shape circle = new Circle();
        Shape nullShape = null;
        
        // Проверка типа
        System.out.println("shape instanceof Square: " + (shape instanceof Square));    // true
        System.out.println("shape instanceof Shape: " + (shape instanceof Shape));      // true
        System.out.println("circle instanceof Square: " + (circle instanceof Square));  // false
        
        // С null
        System.out.println("nullShape instanceof Shape: " + (nullShape instanceof Shape));  // false
        System.out.println("null instanceof Object: " + (null instanceof Object));          // false
    }
}
