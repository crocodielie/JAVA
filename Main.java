// 1. Пример проверяемого исключения (наследуем от Exception)
class MyFirstException extends Exception {
    // Конструктор по умолчанию
    public MyFirstException() {
        super();
    }

    // Конструктор с сообщением
    public MyFirstException(String message) {
        super(message);
    }

    // Конструктор с сообщением и причиной (для цепочки исключений)
    public MyFirstException(String message, Throwable cause) {
        super(message, cause);
    }
}

// 2. Пример непроверяемого исключения (наследуем от RuntimeException)
class MyRuntimeException extends RuntimeException {
    public MyRuntimeException() {
        super();
    }

    public MyRuntimeException(String message) {
        super(message);
    }

    public MyRuntimeException(String message, Throwable cause) {
        super(message, cause);
    }
}

// 3. Пример использования
class ExceptionDemo {
    public static void validateAge(int age) throws MyFirstException {
        if (age < 18) {
            throw new MyFirstException("Возраст должен быть не менее 18 лет");
        }
    }

    public static void main(String[] args) {
        try {
            validateAge(16);
        } catch (MyFirstException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }

        // Для непроверяемого исключения try-catch не обязателен
        throw new MyRuntimeException("Непроверяемое исключение!");
    }
}