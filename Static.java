public class Static {
    public static void main(String[] args) {
        // Все 4 варианта вызова
        A.printVars();           // 1. Через класс
        new A().printVars();     // 2. Через анонимный объект
        A obj = new A();         // 3. Через именованный объект
        obj.printVars();
        B.printVars();           // 4. Через наследник
    }
}

class A {
    public static int a = 1;
    public static int b;

    public static void printVars() {
        System.out.println(a);
        System.out.println(b);
    }
}

class B extends A {}
