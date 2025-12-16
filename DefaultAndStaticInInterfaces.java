// Практика #1: default и static методы в интерфейсе
interface MyInterface {
    // default метод
    default void defaultMethod() {
        System.out.println("Default method in interface");
    }
    
    // static метод
    static void staticMethod() {
        System.out.println("Static method in interface");
    }
    
    void abstractMethod();
}

// Класс, реализующий интерфейс
class MyClass implements MyInterface {
    @Override
    public void abstractMethod() {
        System.out.println("Implemented abstract method");
    }
    
    // Можно переопределить default метод (необязательно)
    @Override
    public void defaultMethod() {
        System.out.println("Overridden default method");
    }
}

// Практика #2: Конфликт default методов
interface InterfaceA {
    default void show() {
        System.out.println("InterfaceA default method");
    }
}

interface InterfaceB {
    default void show() {
        System.out.println("InterfaceB default method");
    }
}

// Ошибка компиляции: класс должен явно разрешить конфликт
// class ConflictClass implements InterfaceA, InterfaceB { }

// Решение 1 Переопределить конфликтующий метод
class Solution1 implements InterfaceA, InterfaceB {
    @Override
    public void show() {
        System.out.println("Class's own implementation");
    }
}

// Решение 2 Выбрать реализацию одного из интерфейсов
class Solution2 implements InterfaceA, InterfaceB {
    @Override
    public void show() {
        InterfaceA.super.show(); // Явно вызываем метод InterfaceA
    }
}

// Решение 3 Выбрать реализацию другого интерфейса
class Solution3 implements InterfaceA, InterfaceB {
    @Override
    public void show() {
        InterfaceB.super.show(); // Явно вызываем метод InterfaceB
    }
}


public class DefaultAndStaticInInterfaces {
    public static void main(String[] args) {
        // Практика #1        
        // Вызов static метода интерфейса
        MyInterface.staticMethod();
        
        // Вызов методов через объект класса
        MyClass obj = new MyClass();
        obj.abstractMethod();    // Абстрактный метод
        obj.defaultMethod();     // Default метод (переопределенный)
        
        // Вызов default метода через интерфейсную ссылку
        MyInterface ref = new MyClass();
        ref.defaultMethod();     // Вызовет переопределенную версию
        
        // Решение 1
        Solution1 sol1 = new Solution1();
        sol1.show(); // Собственная реализация
        
        // Решение 2
        Solution2 sol2 = new Solution2();
        sol2.show(); // Реализация InterfaceA
        
        // Решение 3
        Solution3 sol3 = new Solution3();
        sol3.show(); // Реализация InterfaceB
    }
}
