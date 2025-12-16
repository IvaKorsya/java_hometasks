class TryCatch {
    public static void main(String[] args) {
        try {
            // Это исключение будет перехвачено.
            int a = 10 / 5;
            if (a == 2) {
                throw new IllegalArgumentException("Первое исключение, будет перехвачено");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Исключение перехвачено: " + e.getMessage());
        }

        // Это исключение приведет к аварийной остановке
        throw new RuntimeException("Второе исключение, приведет к аварийной остановке");
    }
}
