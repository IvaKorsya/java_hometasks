// Практика #1: final метод нельзя переопределить

class ParentFinalMethod {
    public final void display() {
        System.out.println("Это final метод. его нельзя переопределить");
    }
}

class ChildFinalMethod extends ParentFinalMethod {
    // Ошибка компиляции при раскомментировании
    // @Override
    // public void display() {
    //     System.out.println("Попытка переопределить final метод");
    // }
    
    // Можно создать метод с таким же именем, но это будет новый метод
    void display(int x) {
        System.out.println("Перегрузка метода (другой параметр): " + x);
    }
}

// Практика #2: final класс нельзя наследовать

final class FinalParentClass {
    public void show() {
        System.out.println("Метод final класса");
    }
}

// Ошибка компиляции при раскомментировании
// class ChildOfFinal extends FinalParentClass {
//     @Override
//     public void show() {
//         System.out.println("Нельзя наследовать final класс");
//     }
// }

public class FinalClass {
    public static void main(String[] args) {
        // Пример #1
        ParentFinalMethod parent = new ParentFinalMethod();
        parent.display();
        
        ChildFinalMethod child = new ChildFinalMethod();
        child.display(); // Вызов final метода родителя
        child.display(10); // Вызов перегруженного метода
        
        // Пример #2
        FinalParentClass finalObj = new FinalParentClass();
        finalObj.show();
    }
}
