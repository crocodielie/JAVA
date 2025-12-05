//36.1
import java.io.IOException;
import java.nio.file.AccessDeniedException;

// Пример иерархии исключений
class Ex1 extends Exception {}
class Ex2 extends Ex1 {}
class Ex3 extends Ex2 {}

class ExceptionHandlingExamples {

    // 1. Обработка нескольких исключений абсолютно одинаковым образом (с Java 7+)
    public static void handleMultipleExceptions() {
        try {
            // Код, который может выбросить разные исключения
            throw new IOException("Ошибка ввода-вывода");
        } catch (IOException | IllegalArgumentException e) {
            // Одинаковая обработка для разных типов исключений
            System.out.println("Произошла ошибка: " + e.getMessage());
            // e = new IOException(); // Ошибка! e - effectively final
        }
    }

    // 2. Исключения, образующие иерархию
    public static void handleHierarchy() {
        try {
            // Бросаем самое конкретное исключение
            throw new Ex3();
        } catch (Ex3 e) {
            System.out.println("Поймано Ex3");
        } catch (Ex2 e) {
            System.out.println("Поймано Ex2");
        } catch (Ex1 e) {
            System.out.println("Поймано Ex1");
        }

        // Неправильно - будет ошибка компиляции
        /*
        try {
            throw new Ex3();
        } catch (Ex1 | Ex2 | Ex3 e) { // Ошибка: Ex2 и Ex3 подклассы Ex1
            System.out.println("Обработка");
        }
        */
    }

    // 3. Вложенные try-catch блоки
    public static void nestedTryCatch() {
        try {
            System.out.println("Внешний блок try");

            try {
                System.out.println("Внутренний блок try");
                throw new IOException("Внутренняя ошибка");
            } catch (IOException e) {
                System.out.println("Обработана внутренняя ошибка: " + e.getMessage());
                // Можно снова бросить исключение для внешнего блока
                throw new RuntimeException("Преобразованная ошибка", e);
            }

        } catch (RuntimeException e) {
            System.out.println("Обработана внешняя ошибка: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Пример 1: Одинаковая обработка ===");
        handleMultipleExceptions();

        System.out.println("\n=== Пример 2: Иерархия исключений ===");
        handleHierarchy();

        System.out.println("\n=== Пример 3: Вложенные блоки ===");
        nestedTryCatch();
    }
}

//36.2
/*
1. Переменная e не может быть переприсвоена внутри блока catch.
2. Для анонимных классов — можно использовать e внутри анонимного класс
 */