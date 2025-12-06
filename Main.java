//31.1
class StringMethodsExample {
    public static void main(String[] args) {
        String str1 = "Hello World";
        String str2 = "  Java Programming  ";
        String str3 = "apple,banana,orange";

        System.out.println("Исходная строка: \"" + str1 + "\"");
        System.out.println("----------------------------------");

        // 1. length() - возвращает длину строки
        System.out.println("1. length(): " + str1.length() + " символов");

        // 2. charAt() - возвращает символ по указанному индексу
        System.out.println("2. charAt(4): '" + str1.charAt(4) + "'");

        // 3. substring() - возвращает часть строки
        System.out.println("3. substring(0, 5): \"" + str1.substring(0, 5) + "\"");

        // 4. toUpperCase() / toLowerCase() - преобразует регистр
        System.out.println("4. toUpperCase(): \"" + str1.toUpperCase() + "\"");
        System.out.println("   toLowerCase(): \"" + str1.toLowerCase() + "\"");

        // 5. trim() - удаляет пробелы в начале и конце строки
        System.out.println("5. trim(): \"" + str2.trim() + "\" (было: \"" + str2 + "\")");

        // 6. replace() - заменяет символы или подстроки
        System.out.println("6. replace('l', 'L'): \"" + str1.replace('l', 'L') + "\"");

        // 7. split() - разделяет строку на массив по разделителю
        String[] fruits = str3.split(",");
        System.out.println("7. split(\",\"):");
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("   [" + i + "] = \"" + fruits[i] + "\"");
        }

        // 8. contains() - проверяет, содержит ли строка подстроку
        System.out.println("8. contains(\"World\"): " + str1.contains("World"));

        // 9. indexOf() - возвращает индекс первого вхождения подстроки
        System.out.println("9. indexOf(\"World\"): " + str1.indexOf("World"));

        // 10. equals() / equalsIgnoreCase() - сравнение строк
        String str4 = "hello world";
        System.out.println("10. equals(\"hello world\"): " + str1.equals("hello world"));
        System.out.println("    equalsIgnoreCase(\"hello world\"): " + str1.equalsIgnoreCase("hello world"));

        // Дополнительно: startsWith() и endsWith()
        System.out.println("\nДополнительные методы:");
        System.out.println("startsWith(\"Hello\"): " + str1.startsWith("Hello"));
        System.out.println("endsWith(\"World\"): " + str1.endsWith("World"));
    }
}

//31.2
class StringBuilderUsage {
    public static void main(String[] args) {
        // Пример 1: Построение сложной строки (оптимизация)
        System.out.println("=== Пример 1: Построение строки ===");
        StringBuilder sqlQuery = new StringBuilder();
        sqlQuery.append("SELECT * FROM users")
                .append(" WHERE age > ")
                .append(18)
                .append(" AND status = 'active'")
                .append(" ORDER BY name");
        System.out.println("SQL запрос: " + sqlQuery.toString());

        // Пример 2: Модификация строки
        System.out.println("\n=== Пример 2: Модификация строки ===");
        StringBuilder text = new StringBuilder("Привет, мир!");
        text.insert(8, "друг, "); // Вставляем "друг, " после "Привет, "
        text.replace(0, 7, "Здравствуй"); // Заменяем "Привет" на "Здравствуй"
        System.out.println("Модифицированный текст: " + text);

        // Пример 3: Эффективная конкатенация в цикле
        System.out.println("\n=== Пример 3: Конкатенация в цикле ===");
        StringBuilder numbers = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            numbers.append(i);
            if (i < 10) {
                numbers.append(", ");
            }
        }
        System.out.println("Числа: " + numbers);

        // Пример 4: Работа с CSV данными
        System.out.println("\n=== Пример 4: Форматирование CSV ===");
        StringBuilder csv = new StringBuilder();
        String[] headers = {"ID", "Name", "Age"};
        String[] data = {"1", "John", "25"};

        // Заголовки
        for (String header : headers) {
            csv.append(header).append(",");
        }
        csv.deleteCharAt(csv.length() - 1); // Удаляем последнюю запятую
        csv.append("\n");

        // Данные
        for (String value : data) {
            csv.append(value).append(",");
        }
        csv.deleteCharAt(csv.length() - 1);

        System.out.println("CSV данные:\n" + csv);

        // Пример 5: Реверс строки
        System.out.println("\n=== Пример 5: Реверс строки ===");
        StringBuilder palindrome = new StringBuilder("топот");
        System.out.println("Оригинал: " + palindrome);
        System.out.println("Перевернуто: " + palindrome.reverse());
        System.out.println("Является палиндромом: " +
                palindrome.toString().equals(palindrome.reverse().toString()));
    }
}

//31.3

/**
 * Зачем нужны три двойные кавычки? """текст"""
 *
 * Упрощают создание многострочных строк
 * Улучшают читаемость кода с длинными строками (JSON, XML, SQL, HTML)
 * Автоматически обрабатывают отступы и переносы строк
 * Уменьшают количество escape-символов
 */