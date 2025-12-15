public class SwitchTypes {
    public static void main(String[] args) {    
        //Практика #1
        // 1. Примитивные целочисленные типы
        System.out.println("1. Примитивные целочисленные типы:");
        int intVal = 1;
        switch(intVal) {
            case 1: System.out.println("   int - работает"); break;
        }
        
        byte byteVal = 1;
        switch(byteVal) {
            case 1: System.out.println("   byte - работает"); break;
        }
        
        short shortVal = 1;
        switch(shortVal) {
            case 1: System.out.println("   short - работает"); break;
        }
        
        // 2. char
        System.out.println("\n2. Тип char:");
        char charVal = 'A';
        switch(charVal) {
            case 'A': System.out.println("   char - работает"); break;
        }
        
        // 3. String (Java 7+)
        System.out.println("\n3. Тип String:");
        String stringVal = "test";
        switch(stringVal) {
            case "test": System.out.println("   String - работает"); break;
        }
        
        // 4. Обертки 
        System.out.println("\n5. Обертки примитивных типов:");
        Integer integerVal = 1;
        switch(integerVal) {
            case 1: System.out.println("   Integer - работает"); break;
        }
        
        Character characterVal = 'A';
        switch(characterVal) {
            case 'A': System.out.println("   Character - работает"); break;
        }
        
        // 5. var 
        System.out.println("\n6. Тип var:");
        var varInt = 1;
        switch(varInt) {
            case 1: System.out.println("   var (int) - работает"); break;
        }
        
        var varString = "test";
        switch(varString) {
            case "test": System.out.println("   var (String) - работает"); break;
        }
        
        //Практика #2
        //Объяснение: При отсутствии break выполнение 'проваливается' в следующий case.
        int value = 2;
        int result = 0;
        
        switch(value) {
            case 1:
                result = 1;
                break;
            case 2:
                result = 2; //Нет break → переходит к case 3 (result = 3)
            case 3:
                result = 3;
                break;//Встречается break → выход из switch
            default:
                result = -1;
        }
        //result = 3, хотя value = 2"
    }
}
