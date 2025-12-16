// Практика #1: Использование this и super в подклассах
class Parent1 {
    String name = "Parent";
    
    void show() {
        System.out.println("Метод родителя");
    }
}

class Child1 extends Parent1 {
    String name = "Child";
    
    void show() {
        System.out.println("this.name: " + this.name); // Ссылка на текущий класс
        System.out.println("super.name: " + super.name); // Ссылка на родительский класс
        super.show(); // Вызов метода родителя
    }
}

// Практика #2: Спецификаторы доступа при наследовании
class A {
    int a1;                // package-private
    public int a2;         // публичный
    protected int a3;      // защищенный
    private int a4;        // приватный
    
    void method1() {}      // package-private
    public void method2() {} // публичный
    protected void method3() {} // защищенный
    private void method4() {} // приватный
}

class B extends A {
    void testAccess() {
        a1 = 1;     // Доступно (наследуется)
        a2 = 2;     // Доступно (наследуется)
        a3 = 3;     // Доступно (наследуется)
        // a4 = 4;  // Ошибка: private не наследуется
        
        method1();  // Доступно (наследуется)
        method2();  // Доступно (наследуется)
        method3();  // Доступно (наследуется)
        // method4(); // Ошибка: private не наследуется
    }
}

class C extends B {
    void testAccess() {
        a1 = 1;     // Доступно (наследуется)
        a2 = 2;     // Доступно (наследуется)
        a3 = 3;     // Доступно (наследуется)
        // a4 = 4;  // Ошибка
        
        method1();  // Доступно (наследуется)
        method2();  // Доступно (наследуется)
        method3();  // Доступно (наследуется)
        // method4(); // Ошибка
    }
}

public class Extends {
    public static void main(String[] args) {
        Child1 child = new Child1();
        child.show();
    }
}
