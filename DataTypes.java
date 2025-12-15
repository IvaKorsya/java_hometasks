public class DataTypes {
    
    // Практика #1: Примеры для всех типов данных с нулевыми значениями
    public static void practice1() {
        
        // Целочисленные типы
        byte byteVar = 100;           
        byte byteZero = 0;
        short shortVar = 1000;        
        short shortZero = 0;
        int intVar = 100000;          
        int intZero = 0;
        long longVar = 10000000000L;  
        long longZero = 0L;
        
        // Типы с плавающей точкой
        float floatVar = 3.14f;       
        float floatZero = 0.0f;
        double doubleVar = 3.141592653589793; 
        double doubleZero = 0.0;
        
        // Символьный тип
        char charVar = 'A';          
        char charZero = '\u0000';
        
        // Бул
        boolean boolVar = true;
        boolean boolFalse = false;
        
        System.out.println("byte: " + byteVar + ", нулевое значение: " + byteZero);
        System.out.println("short: " + shortVar + ", нулевое значение: " + shortZero);
        System.out.println("int: " + intVar + ", нулевое значение: " + intZero);
        System.out.println("long: " + longVar + ", нулевое значение: " + longZero);
        System.out.println("float: " + floatVar + ", нулевое значение: " + floatZero);
        System.out.println("double: " + doubleVar + ", нулевое значение: " + doubleZero);
        System.out.println("char: " + charVar + ", нулевое значение: " + (int)charZero);
        System.out.println("boolean: " + boolVar + ", ложное значение: " + boolFalse);
        System.out.println();
    }
    
    // Практика #2: Печать имени в Unicode
    public static void practice2() {        
        char eCyrillic = '\u0415'; // Е
        char vCyrillic = '\u0432'; // в
        char aCyrillic = '\u0430'; // а
        
        System.out.println(eCyrillic + vCyrillic + aCyrillic);
        System.out.println();
    }
    
    // Практика #3: Область видимости переменных
    public static void practice3() {
        int a = 1;
        {
            int b = 2;
        }
        // int c = a + b; // ошибка компиляции
        
        System.out.println("Код не скомпилируется, потому что после закрытия блока {}, где была объявленна переменная 'b', она уничтожается");
        System.out.println();
    }
    
    // Практика #4: Перегрузка оператора + для String
    public static void practice4() {        
        String str = "Результат: ";
        
        // С базовыми типами
        int intValue = 10;
        double doubleValue = 3.14;
        boolean boolValue = true;
        char charValue = 'A';
        
        // С объектами
        Integer integerObj = 20;
        Double doubleObj = 2.71;
        
        System.out.println("Примеры использования оператора +:");
        System.out.println(str + intValue);           // String + int
        System.out.println(str + doubleValue);        // String + double
        System.out.println(str + boolValue);          // String + boolean
        System.out.println(str + charValue);          // String + char
        System.out.println(str + integerObj);         // String + Integer
        System.out.println(str + doubleObj);          // String + Double
        
        System.out.println();
    }
    
    // Практика #5: Арифметические операции с разными типами
    public static void practice5() {
        int intVar = 10;
        double doubleVar = 3.5;
        float floatVar = 2.5f;
        long longVar = 100L;
        
        System.out.println("Примеры арифметических операций:");
        
        // int + double → double Любая операция с участием различных типов даст результат, тип которого будет соответствовать большему из типов операндов.
        double result1 = intVar + doubleVar;
        System.out.println("int + double = double: " + intVar + " + " + doubleVar + " = " + result1);
        
        // float + double → double
        double result2 = floatVar + doubleVar;
        System.out.println("float + double = double: " + floatVar + " + " + doubleVar + " = " + result2);
        
        // int + long → long
        long result3 = intVar + longVar;
        System.out.println("int + long = long: " + intVar + " + " + longVar + " = " + result3);
        
        // byte + int → int
        byte byteVar = 5;
        int result4 = byteVar + intVar;
        System.out.println("byte + int = int: " + byteVar + " + " + intVar + " = " + result4);
        
        // char + int → int
        char charVar = 'A'; // Unicode 65
        int result5 = charVar + intVar;
        System.out.println("char + int = int: '" + charVar + "' + " + intVar + " = " + result5);
        System.out.println();
    }
    
    // Практика #6: Сужающее преобразование типов
    public static void practice6() {        
        double doubleVar = 123.456;
        float floatVar = 456.789f;
        long longVar = 1000L;
        int intVar = 300;
        
        System.out.println("Примеры сужающего преобразования:");
        
        // double → float
        float fromDouble = (float) doubleVar;
        System.out.println("(float) " + doubleVar + " = " + fromDouble);
        
        // double → int (потеря дробной части)
        int doubleToInt = (int) doubleVar;
        System.out.println("(int) " + doubleVar + " = " + doubleToInt);
        
        // float → int
        int floatToInt = (int) floatVar;
        System.out.println("(int) " + floatVar + " = " + floatToInt);
        System.out.println();
    }
    
    // Практика #7: Преобразования типов
    public static void practice7() {
        int a = 120;
        
        // byte b = a + 10; // ошибка компиляции
        // результат выражения (a + 10) имеет тип int,а неявное преобразование int → byte запрещено
        
        byte c = (byte)(a + 10); // приведение типа, -126 из-за переполнения
        // byte d = a + 1; // ошибка компиляции та же причина
        
    }
    
    // Практика #8: Type inference с var
    public static void practice8() {
        // Type inference (вывод типа) с использованием var
        
        // Компилятор выводит тип из значения инициализации
        var name = "Ева"; // String
        var age = 20;      // int
        var height = 168.5; // double
        var isStudent = true; // boolean
        var initial = 'E'; // char
        var bigNumber = 10000000000L; // long
        
        System.out.println("var name = \"Ева\"; // тип: String, значение: " + name);
        System.out.println("var age = 25; // тип: int, значение: " + age);
        System.out.println("var height = 165.5; // тип: double, значение: " + height);
        System.out.println("var isStudent = true; // тип: boolean, значение: " + isStudent);
        System.out.println("var initial = 'E'; // тип: char, значение: " + initial);
        System.out.println("var bigNumber = 10000000000L; // тип: long, значение: " + bigNumber);
        
        // Пример с массивами
        var numbers = new int[]{1, 2, 3, 4, 5}; // int[]
        System.out.print("var numbers = new int[]{1, 2, 3, 4, 5}; // тип: int[], значения: ");
        for (var num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        practice1(); // Примеры всех типов данных
        practice2(); // Имя в Unicode
        practice3(); // Область видимости
        practice4(); // Перегрузка оператора +
        practice5(); // Арифметика с разными типами
        practice6(); // Сужающее преобразование
        practice7(); // Преобразования типов
        practice8(); // Type inference с var
    }
}
