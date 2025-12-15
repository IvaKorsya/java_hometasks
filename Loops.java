public class Loops {
    public static void main(String[] args) {
        // Практика #1
        
        // while - бесконечный цикл
        int i = 0;
        while (true) {
            i++;
            if (i >= 5) break; // выход после 5 итераций
        }
        
        // do-while - бесконечный цикл
        int j = 0;
        do {
            j++;
            if (j >= 5) break; // выход после 5 итераций
        } while (true);
        
        // Практика #2
        
        // Пример break - выход при нахождении нужного элемента
        for (int k = 0; k < 10; k++) {
            if (k == 5) {
                System.out.println("Нашли 5, выходим");
                break;
            }
            System.out.print(k + " ");
        }
        
        System.out.println();
        
        // Пример continue - пропуск четных чисел
        for (int k = 0; k < 10; k++) {
            if (k % 2 == 0) {
                continue;
            }
            System.out.print(k + " ");
        }
    }
}
