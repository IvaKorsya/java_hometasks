public class ParamsMethod {
    // метод с переменным числом параметров
    public static void printValues(String... strings) {
        for (String s : strings) {
            System.out.print(s + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        printValues("Hello", "World");
    }
}
