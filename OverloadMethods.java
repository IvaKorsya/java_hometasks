public class A {
    public void printNum(Integer i)
    {
        System.out.printf("Integer = %d%n", i);
    }
    public void printNum(int i)
    {
        System.out.printf("int = %d%n", i);
    }
    public void printNum(Float f)
    {
        System.out.printf("Float = %.4f%n", f);
    }
    public void printNum(Number n)
    {
        System.out.println("Number=" + n);
    }
}

public class OverloadMethods {
    public static void main(String[] args) {
        A a = new A();
        
        // Массив типа Number[] содержит разные числовые объекты
        Number[] num = {new Integer(1),11,1.11f,11.11};
        
        // На этапе компиляции компилятор видит, что тип переменной 'n' - Number
        // и выбирает метод printNum(Number n), так как это наиболее специфичный из доступных методов для типа Number.
        for (Number n : num) {
            a.printNum(n);  // всегда вызывает printNum(Number n)
        }
        
        // Компилятор анализирует каждый вызов отдельно и выбирает наиболее специфичный метод для типа аргумента
        a.printNum(new Integer(1));  // Вызывает printNum(Integer i)
        
        a.printNum(11);  // Вызывает printNum(int i)
        
        a.printNum(1.11f);  // Вызывает printNum(Float f)
        
        a.printNum(11.11);  
        // Вызывает printNum(Number n), потому что:
        // Нет метода printNum(double d) и Double упаковывается в Number (Double extends Number)
    }
}

