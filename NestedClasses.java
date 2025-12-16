interface MyInterface {
    void interfaceMethod();
    
    // Вложенный класс внутри интерфейса автоматически static
    class NestedClassInInterface {
        public void nestedMethod() {
            System.out.println("Метод вложенного класса в интерфейсе");
        }
        
        public static void staticNestedMethod() {
            System.out.println("Статический метод вложенного класса в интерфейсе");
        }
    }
}

// Реализация интерфейса
class MyImplementation implements MyInterface {
    @Override
    public void interfaceMethod() {
        System.out.println("Реализация метода интерфейса");
    }
}

public class NestedClasses {
    public static void main(String[] args) {
        // 1 Прямой вызов через имя интерфейса
        MyInterface.NestedClassInInterface nested1 = new MyInterface.NestedClassInInterface();
        nested1.nestedMethod();
        
        // 2 Вызов статического метода
        MyInterface.NestedClassInInterface.staticNestedMethod();
        
        // 3 Создание объекта и вызов
        new MyInterface.NestedClassInInterface().nestedMethod();
    }
}
