import java.io.*;
import java.util.Date;
//33.1
class FormatExample {
    public static void main(String[] args) {
        // 1. %s - строковое представление
        System.out.printf("Имя: %s%n", "Анна");

        // 2. %d - десятичное целое
        System.out.printf("Возраст: %d%n", 25);

        // 3. %f - десятичное с плавающей точкой
        System.out.printf("Температура: %.1f°C%n", 36.6);

        // 4. %b - логическое значение
        System.out.printf("Ученик: %b%n", true);

        // 5. %% - вставка знака %
        System.out.printf("Скидка: 20%%%n");
    }
}

//33.2
class FlushExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("test.txt");

            writer.write("Привет, мир!");

            // flush() принудительно записывает данные из буфера в файл
            writer.flush();
            // или writer.close(); // close() тоже вызывает flush()

            System.out.println("Данные записаны в файл.");
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

/**
 * Метод flush() нужен для принудительной записи данных из буфера в поток вывода (файл, консоль, сеть).
 * Без него данные могут временно храниться в памяти, что может привести к их потере при сбое или если
 * программа завершится до автоматической записи.
 */

//33.3
class DateFormatExample {
    public static void main(String[] args) {
        Date currentDate = new Date(); // Текущая дата и время

        // 1. %tH - Час (00-23)
        System.out.printf("Текущий час: %tH%n", currentDate);

        // 2. %tM - Минуты (00-59)
        System.out.printf("Текущие минуты: %tM%n", currentDate);

        // 3. %tS - Секунды (00-59)
        System.out.printf("Текущие секунды: %tS%n", currentDate);

        // 4. %tY - Год в четырехзначном формате
        System.out.printf("Текущий год: %tY%n", currentDate);

        // 5. %tm - Месяц в двузначном формате (01-12)
        System.out.printf("Текущий месяц: %tm%n", currentDate);

        // Дополнительный пример с несколькими спецификаторами в одной строке
        System.out.printf("%nТекущее время: %tH:%tM:%tS%n", currentDate, currentDate, currentDate);
        System.out.printf("Текущая дата: %tm.%td.%tY%n", currentDate, currentDate, currentDate);
    }
}