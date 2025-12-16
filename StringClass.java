//Практика #1
public class StringClass {
    public static void main(String[] args) {
        System.out.println("=== Практика #1: Методы класса String ===\n");
        
        String text = "  Hello, Java World!  ";
        String anotherText = "HELLO, JAVA WORLD!";
        
        // 1. length() - возвращает длину строки
        System.out.println("1. length(): " + text.length() + " символов");
        
        // 2. trim() - удаляет пробелы в начале и конце строки
        System.out.println("2. trim(): '" + text.trim() + "'");
        
        // 3. toUpperCase() - преобразует строку в верхний регистр
        System.out.println("3. toUpperCase(): " + text.toUpperCase());
        
        // 4. toLowerCase() - преобразует строку в нижний регистр
        System.out.println("4. toLowerCase(): " + text.toLowerCase());
        
        // 5. substring() - возвращает часть строки
        System.out.println("5. substring(7, 11): '" + text.substring(7, 11) + "'");
        
        // 6. replace() - заменяет символы в строке
        System.out.println("6. replace('a', 'o'): " + text.replace('a', 'o'));
        
        // 7. equals() - сравнивает строки с учетом регистра
        System.out.println("7. equals(): " + text.equals(anotherText));
        
        // 8. equalsIgnoreCase() - сравнивает строки без учета регистра
        System.out.println("8. equalsIgnoreCase(): " + text.equalsIgnoreCase(anotherText));
        
        // 9. contains() - проверяет, содержит ли строка подстроку
        System.out.println("9. contains(\"Java\"): " + text.contains("Java"));
        
        // 10. split() - разбивает строку на массив по разделителю
        String[] words = text.trim().split(" ");
        System.out.println("10. split(): Первое слово - '" + words[0] + "'");
        
        // Практика #2
        System.out.println("\n=== Практика #2: Класс StringJoiner ===\n");
        
        // Пример 1: Простое объединение с разделителем
        java.util.StringJoiner joiner1 = new java.util.StringJoiner(", ");
        joiner1.add("E");
        joiner1.add("V");
        joiner1.add("A");
        System.out.println(joiner1.toString());
        
        // Пример 2: С префиксом и суффиксом
        java.util.StringJoiner joiner2 = new java.util.StringJoiner(", ", "[", "]");
        joiner2.add("E");
        joiner2.add("V");
        joiner2.add("A");
        System.out.println(joiner2.toString());
        
        // Пример 3: Объединение нескольких StringJoiner
        java.util.StringJoiner joiner3 = new java.util.StringJoiner("; ");
        joiner3.add("EVA");
        joiner3.add("eva");
        
        java.util.StringJoiner joiner4 = new java.util.StringJoiner(" | ");
        joiner4.add("IVA");
        joiner4.add("iva");
        
        joiner3.merge(joiner4);
        System.out.println(joiner3.toString());
        
        // Практика #3
        // Текст блока (text blocks)
        String multiLineText = """
            Это многострочный текст,
            который сохраняет все переносы строк
            и отступы без экранирования.
            """;
        System.out.println("Многострочный текст:\n" + multiLineText);
        
        System.out.println("Преимущества text blocks:");
        System.out.println("1. Сохраняют форматирование");
        System.out.println("2. Не нужны символы конкатенации (+)");
        System.out.println("3. Удобны для SQL, JSON, HTML, многострочных строк");
    }
}
