//34.1
/**
 * 1. Throwable - корневой класс всей иерархии исключений в Java. Все исключения и ошибки наследуются от него.
 * Содержит методы для получения информации об исключении: getMessage(), printStackTrace(), getCause().
 *
 * 2. Error - представляет критические ошибки, которые обычно возникают на уровне JVM (Java Virtual Machine)
 * и не должны обрабатываться в прикладном коде. Примеры:
 * OutOfMemoryError - нехватка памяти
 * StackOverflowError - переполнение стека вызовов
 * VirtualMachineError - ошибки виртуальной машины
 *
 * 3. Exception - базовый класс для всех исключений, которые могут быть обработаны в программе. Имеет две категории:
 * Checked exceptions (проверяемые) - должны быть объявлены или обработаны
 * Unchecked exceptions (непроверяемые) - наследники RuntimeException
 *
 * 4. RuntimeException - подкласс Exception, представляющий непроверяемые исключения.
 * Эти исключения обычно возникают из-за ошибок в логике программы (деление на ноль, выход за границы массива, etc.).
 */

//34.2
import java.util.Scanner;

class ExceptionExamples {

    // Метод для демонстрации IllegalArgumentException
    public static void setAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 150 лет");
        }
        System.out.println("Возраст установлен: " + age);
    }

    // Метод для демонстрации NullPointerException
    public static int getStringLength(String text) {
        return text.length();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Демонстрация исключений в Java ===\n");

        // 1. ArithmeticException (деление на ноль)
        System.out.println("1. ArithmeticException:");
        try {
            int a = 10;
            int b = 0;
            int result = a / b; // Генерация ArithmeticException
            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Перехвачено ArithmeticException: " + e.getMessage());
            System.out.println("Ошибка: Деление на ноль невозможно!");
        }

        // 2. ArrayIndexOutOfBoundsException (выход за границы массива)
        System.out.println("\n2. ArrayIndexOutOfBoundsException:");
        try {
            int[] numbers = {1, 2, 3, 4, 5};
            System.out.println("Массив содержит " + numbers.length + " элементов");
            // Попытка доступа к несуществующему элементу
            int value = numbers[10]; // Генерация ArrayIndexOutOfBoundsException
            System.out.println("Значение: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Перехвачено ArrayIndexOutOfBoundsException: " + e.getMessage());
            System.out.println("Ошибка: Выход за границы массива!");
        }

        // 3. IllegalArgumentException (некорректный аргумент)
        System.out.println("\n3. IllegalArgumentException:");
        try {
            System.out.print("Введите возраст: ");
            int age = scanner.nextInt();
            setAge(age); // Может сгенерировать IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println("Перехвачено IllegalArgumentException: " + e.getMessage());
        }

        // 4. ClassCastException (неправильное приведение типов)
        System.out.println("\n4. ClassCastException:");
        try {
            Object obj = "Это строка";
            System.out.println("Тип объекта: " + obj.getClass().getName());
            // Неправильное приведение типа String к Integer
            Integer number = (Integer) obj; // Генерация ClassCastException
            System.out.println("Число: " + number);
        } catch (ClassCastException e) {
            System.out.println("Перехвачено ClassCastException: " + e.getMessage());
            System.out.println("Ошибка: Невозможно привести строку к типу Integer!");
        }

        // 5. NullPointerException (обращение к null-объекту)
        System.out.println("\n5. NullPointerException:");
        try {
            String text = null;
            System.out.println("Длина строки: " + getStringLength(text)); // Генерация NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Перехвачено NullPointerException: " + e.getMessage());
            System.out.println("Ошибка: Обращение к null-объекту!");
        }

        // Дополнительный пример: несколько исключений в одном блоке try
        System.out.println("\n6. Обработка нескольких исключений:");
        try {
            // Выберем случайное исключение для демонстрации
            int choice = (int) (Math.random() * 3);

            switch (choice) {
                case 0:
                    int x = 10 / 0; // ArithmeticException
                    break;
                case 1:
                    int[] arr = new int[3];
                    arr[5] = 10; // ArrayIndexOutOfBoundsException
                    break;
                case 2:
                    String s = null;
                    s.length(); // NullPointerException
                    break;
            }
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Перехвачено исключение: " + e.getClass().getSimpleName());
            System.out.println("Сообщение: " + e.getMessage());
        } finally {
            System.out.println("Блок finally выполнен всегда!");
            scanner.close();
        }

        System.out.println("\n=== Программа завершена успешно ===");
    }
}