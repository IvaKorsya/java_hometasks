public class OverloadStatic {
    // Родительский класс
    static class Parent {
        // Статический метод
        static void staticMethod() {
            System.out.println("Статический метод Parent");
        }
        
        // Обычный (нестатический) метод
        void instanceMethod() {
            System.out.println("Обычный метод Parent");
        }
    }
    
    // Дочерний класс
    static class Child extends Parent {
        // Это НЕ переопределение статического метода, а скрытие (method hiding)
        static void staticMethod() {
            System.out.println("Статический метод Child");
        }
        
        // Это настоящее переопределение (динамический полиморфизм)
        @Override
        void instanceMethod() {
            System.out.println("Обычный метод Child");
        }
    }
    
    public static void main(String[] args) {
        Parent parent = new Parent();
        Child child = new Child();
        Parent parentChild = new Child();
        
        parent.instanceMethod();        // Вывод: Обычный метод Parent
        child.instanceMethod();         // Вывод: Обычный метод Child
        parentChild.instanceMethod();   // Вывод: Обычный метод Child полиморфизм
        
        parent.staticMethod();          // Вывод: Статический метод Parent
        child.staticMethod();           // Вывод: Статический метод Child
        parentChild.staticMethod();     // Вывод: Статический метод Parent нет полиморфизма
        
        /*
         * статические методы связываются на этапе компиляции (early binding),
         * а обычные методы - на этапе выполнения (late binding).
         * 
         * Для parentChild.staticMethod():
         * Компилятор смотрит на тип переменной (Parent), вызывает Parent.staticMethod(), тип фактического объекта (Child) игнорируется
         * 
         * Для parentChild.instanceMethod():
         * JVM во время выполнения смотрит на тип объекта (Child), вызывает переопределенную версию из Child
         */
    }
}

