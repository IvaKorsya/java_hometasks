// @Deprecated - пометить устаревший элемент
class OldClass {
    @Deprecated
    public static void oldMethod() {
        System.out.println("Этот метод устарел");
    }
    
    @Deprecated(since = "2.0", forRemoval = true)
    public void veryOldMethod() {
        System.out.println("Этот метод будет удален");
    }
    
    public void newMethod() {
        System.out.println("Используйте этот метод вместо oldMethod");
    }
}

// @Override - указание на переопределение метода
class Parent {
    public void display() {
        System.out.println("Метод родителя");
    }
    
    public Object getValue() {
        return "Родитель";
    }
}

class Child extends Parent {
    @Override
    public void display() {
        System.out.println("Переопределенный метод");
    }
    
    @Override
    public String getValue() { // Ковариантный возвращаемый тип
        return "Ребенок";
    }
}

// @SuppressWarnings - подавление предупреждений компилятора
class WarningExample {
    @SuppressWarnings("deprecation")
    public void useDeprecatedMethod() {
        OldClass.oldMethod(); // Предупреждение о deprecated подавлено
    }
    
    @SuppressWarnings({"unchecked", "rawtypes"})
    public void uncheckedOperation() {
        java.util.List list = new java.util.ArrayList(); // Raw type
        list.add("строка"); // Непроверяемое преобразование
    }
    
    @SuppressWarnings("unused")
    public void unusedVariable() {
        int x = 1223; // Переменная не используется - предупреждение подавлено
        System.out.println("Метод с неиспользуемой переменной");
    }
}


public class Annotations {
    public static void main(String[] args) {
        // Использование @Deprecated метода (с предупреждением)
        OldClass.oldMethod();
        
        // Использование @SuppressWarnings для подавления предупреждения
        WarningExample example = new WarningExample();
        example.useDeprecatedMethod();
        
        // Проверка @Override
        Child child = new Child();
        child.display();
        System.out.println(child.getValue());
    }
}
