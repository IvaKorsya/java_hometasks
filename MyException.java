class MyException1 extends Exception {
    public MyException1() {
        super();
    }

    public MyException1(String message) {
        super(message);
    }

    public MyException1(String message, Throwable cause) {
        super(message, cause);
    }
}

class MyException {
    public static void main(String[] args) {
        // Пример использования собственного исключения
        try {
            throw new MyException1("234567890-=");
        } catch (MyException1 e) {
            System.out.println(e.getMessage());
        }
    }
}
