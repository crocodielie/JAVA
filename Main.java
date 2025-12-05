//3.1
class PrimitiveTypesExamples {
    public static void main(String[] args) {
        // 1. Целочисленные типы (знаковые)
        byte byteExample = 100;         // 8 бит, диапазон: -128..127
        byte byteZero = 0;              // нулевое значение

        short shortExample = 30000;     // 16 бит, диапазон: -32768..32767
        short shortZero = 0;            // нулевое значение

        int intExample = 2000000000;    // 32 бита, диапазон: -2^31..2^31-1
        int intZero = 0;                // нулевое значение

        long longExample = 9000000000000000000L;  // 64 бита, диапазон: -2^63..2^63-1
        long longZero = 0L;             // нулевое значение

        // 2. Типы с плавающей точкой
        float floatExample = 3.14f;     // 32 бита
        float floatZero = 0.0f;         // нулевое значение

        double doubleExample = 2.718281828459045;  // 64 бита
        double doubleZero = 0.0;        // нулевое значение

        // 3. Символьный тип
        char charExample = 'A';         // 16 бит, UTF-16 символ
        char charZero = '\u0000';       // нулевое значение (символ с кодом 0)

        // 4. Булевский тип
        boolean boolExample = true;     // размер не определен точно (обычно 1 байт)
        boolean boolZero = false;       // нулевое значение для boolean

        // Вывод всех значений
        System.out.println("byte: пример = " + byteExample + ", нулевое = " + byteZero);
        System.out.println("short: пример = " + shortExample + ", нулевое = " + shortZero);
        System.out.println("int: пример = " + intExample + ", нулевое = " + intZero);
        System.out.println("long: пример = " + longExample + ", нулевое = " + longZero);
        System.out.println("float: пример = " + floatExample + ", нулевое = " + floatZero);
        System.out.println("double: пример = " + doubleExample + ", нулевое = " + doubleZero);
        System.out.println("char: пример = '" + charExample + "', нулевое = '" + charZero + "' (невидимый)");
        System.out.println("boolean: пример = " + boolExample + ", нулевое = " + boolZero);
    }
}

//3.2
class PrintNameUnicode {
    public static void main(String[] args) {
        // Пример для имени "Анна" (Anna)
        // Кириллические символы в Unicode
        char letterA = '\u0410';  // А
        char letterN = '\u043D';  // н
        char letterA2 = '\u0430'; // а (строчная)

        // Собираем имя из символов Unicode
        String name = "" + letterA + letterN + letterN + letterA2;

        // Альтернативный способ - сразу в строке
        String nameDirect = "\u0410\u043D\u043D\u0430";

        System.out.println("Имя, собранное из символов Unicode: " + name);
        System.out.println("Имя, записанное напрямую в строке: " + nameDirect);

        // Пример для английского имени "John"
        String englishName = "\u004A\u006F\u0068\u006E"; // J o h n
        System.out.println("Английское имя: " + englishName);

        // Пример для имени "Иван"
        String nameIvan = "\u0418\u0432\u0430\u043D"; // И в а н
        System.out.println("Имя Иван: " + nameIvan);

        // Более компактный способ - использовать строковый литерал
        System.out.println("\nМоё имя в Unicode: \u0410\u043D\u043D\u0430"); // Замените на своё имя
    }
}

//3.3
//Данный код не скомпилируется и выдаст ошибку компиляции
//Её область видимости ограничена этим блоком
// и за пределами этого блока переменная b не существует
//Правильный вариант кода
/*
int a = 1;
int b;  // объявляем b в той же области видимости, что и a
{
    b = 2;  // инициализируем b внутри блока
        }
int c = a + b;  // теперь работает, c = 3
*/

//3.4
class StringConcatenation {
    public void main(String[] args) {
        // 1. Конкатенация строк с примитивными типами
        System.out.println("=== С примитивными типами ===");

        // С целочисленными типами
        String name = "Анна";
        int age = 25;
        String info1 = name + " - " + age + " лет";
        System.out.println(info1);  // "Анна - 25 лет"

        // С плавающей точкой
        double price = 99.99;
        String priceInfo = "Цена: " + price + " руб.";
        System.out.println(priceInfo);  // "Цена: 99.99 руб."

        // С логическим типом
        boolean isStudent = true;
        String status = "Студент: " + isStudent;
        System.out.println(status);  // "Студент: true"

        // С символьным типом
        char grade = 'A';
        String result = "Оценка: " + grade;
        System.out.println(result);  // "Оценка: A"

        // 2. Конкатенация строк с объектами
        System.out.println("\n=== С объектами ===");

        // С объектом Integer
        Integer score = 95;
        String scoreInfo = "Баллы: " + score;
        System.out.println(scoreInfo);  // "Баллы: 95"

        // С собственным объектом (автоматически вызывается toString())
        Person person = new Person("Иван", 30);
        String personInfo = "Информация: " + person;
        System.out.println(personInfo);  // "Информация: Person{name='Иван', age=30}"

        // 3. Комбинированные примеры
        System.out.println("\n=== Комбинированные примеры ===");

        // Математическое выражение внутри конкатенации
        int x = 10, y = 20;
        String math = x + " + " + y + " = " + (x + y);
        System.out.println(math);  // "10 + 20 = 30"

        // Конкатенация в цепочке
        String chain = "Результат: " + x + " * " + y + " = " + x * y;
        System.out.println(chain);  // "Результат: 10 * 20 = 200"

        // 4. Особые случаи
        System.out.println("\n=== Особые случаи ===");

        // Порядок имеет значение!
        String example1 = 10 + 20 + " = сумма";    // Сначала сложение чисел
        System.out.println(example1);  // "30 = сумма"

        String example2 = "сумма = " + 10 + 20;    // Сначала конкатенация
        System.out.println(example2);  // "сумма = 1020"

        String example3 = "сумма = " + (10 + 20);  // Скобки меняют приоритет
        System.out.println(example3);  // "сумма = 30"

        // 5. Конкатенация с null
        String nullString = null;
        String withNull = "Значение: " + nullString;
        System.out.println(withNull);  // "Значение: null"

        // 6. Многострочная конкатенация
        String multiLine = "Имя: " + name + "\n" +
                "Возраст: " + age + "\n" +
                "Статус: " + (isStudent ? "студент" : "не студент");
        System.out.println("\n" + multiLine);
    }
}

// Вспомогательный класс для демонстрации
class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}

//3.5
class TypePromotionExamples {
    public static void main(String[] args) {
        System.out.println("=== Примеры расширяющих преобразований ===");

        // 1. byte -> short -> int -> long -> float -> double
        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 40L;
        float f = 50.5f;
        double d = 60.6;

        // 2. Примеры операций с разными типами
        System.out.println("\n1. byte + short → int:");
        byte byteVal = 100;
        short shortVal = 200;
        int result1 = byteVal + shortVal;  // byte → int, short → int
        System.out.println("   byte(100) + short(200) = int(" + result1 + ")");

        System.out.println("\n2. int + long → long:");
        int intVal = 1000;
        long longVal = 2000L;
        long result2 = intVal + longVal;  // int → long
        System.out.println("   int(1000) + long(2000) = long(" + result2 + ")");

        System.out.println("\n3. long + float → float:");
        long longVal2 = 3000L;
        float floatVal = 4000.5f;
        float result3 = longVal2 + floatVal;  // long → float
        System.out.println("   long(3000) + float(4000.5) = float(" + result3 + ")");

        System.out.println("\n4. float + double → double:");
        float floatVal2 = 5000.25f;
        double doubleVal = 6000.75;
        double result4 = floatVal2 + doubleVal;  // float → double
        System.out.println("   float(5000.25) + double(6000.75) = double(" + result4 + ")");

        System.out.println("\n5. byte + int → int:");
        byte byteVal2 = 50;
        int intVal2 = 1000;
        int result5 = byteVal2 + intVal2;  // byte → int
        System.out.println("   byte(50) + int(1000) = int(" + result5 + ")");

        System.out.println("\n6. short + float → float:");
        short shortVal2 = 150;
        float floatVal3 = 250.75f;
        float result6 = shortVal2 + floatVal3;  // short → int → float
        System.out.println("   short(150) + float(250.75) = float(" + result6 + ")");

        System.out.println("\n7. int + double → double:");
        int intVal3 = 10000;
        double doubleVal2 = 20000.99;
        double result7 = intVal3 + doubleVal2;  // int → double
        System.out.println("   int(10000) + double(20000.99) = double(" + result7 + ")");

        // 3. Деление с разными типами
        System.out.println("\n=== Деление с разными типами ===");

        int a = 7;
        int b2 = 2;
        System.out.println("int(7) / int(2) = int(" + (a / b2) + ")");  // целочисленное деление

        int a2 = 7;
        double b3 = 2.0;
        System.out.println("int(7) / double(2.0) = double(" + (a2 / b3) + ")");  // int → double

        // 4. Смешанные выражения
        System.out.println("\n=== Смешанные выражения ===");

        byte x = 10;
        short y = 20;
        int z = 30;
        long w = 40L;
        float v = 50.0f;

        double complexResult = x + y + z + w + v;  // все преобразуются к double
        System.out.println("byte(10) + short(20) + int(30) + long(40) + float(50.0) = double(" + complexResult + ")");

        // 5. Потеря точности при преобразовании
        System.out.println("\n=== Потеря точности ===");

        long bigLong = 9_000_000_000_000_000_000L;  // 9 квинтиллионов
        float fromLong = bigLong;  // long → float
        System.out.println("long: " + bigLong);
        System.out.println("long → float: " + fromLong);
        System.out.println("Разница: " + (bigLong - (long)fromLong) + " (потеря точности!)");

        // 6. Явное приведение типов (каст)
        System.out.println("\n=== Явное приведение (каст) ===");

        double precise = 123.456;
        int truncated = (int) precise;  // явное приведение double → int
        System.out.println("double(123.456) → int = " + truncated + " (дробная часть отброшена)");

        // 7. Особый случай: char участвует как целое число
        System.out.println("\n=== char в арифметике ===");

        char charA = 'A';  // Unicode 65
        int charPlusInt = charA + 1;  // char → int
        System.out.println("char('A' = 65) + int(1) = int(" + charPlusInt + ")");
        System.out.println("Результат как char: " + (char)charPlusInt);  // 'B'
    }
}

//3.6
class NarrowingConversionExamples {
    public static void main(String[] args) {
        System.out.println("=== Примеры явного (сужающего) преобразования ===");

        // 1. double → float (потеря точности)
        System.out.println("\n1. double → float:");
        double bigDouble = 123456789.123456789;
        float fromDouble = (float) bigDouble;
        System.out.println("   double: " + bigDouble);
        System.out.println("   (float)double: " + fromDouble);
        System.out.println("   Разница: " + (bigDouble - fromDouble));

        // 2. float → int (потеря дробной части)
        System.out.println("\n2. float → int:");
        float floatVal = 123.456f;
        int fromFloat = (int) floatVal;
        System.out.println("   float: " + floatVal);
        System.out.println("   (int)float: " + fromFloat);
        System.out.println("   Дробная часть отброшена: " + (floatVal - fromFloat));

        // 3. long → int (возможна потеря данных)
        System.out.println("\n3. long → int:");
        long bigLong = 3_000_000_000L; // 3 миллиарда (больше чем int может хранить)
        int fromLong = (int) bigLong;
        System.out.println("   long: " + bigLong);
        System.out.println("   (int)long: " + fromLong);
        System.out.println("   Произошло переполнение! Максимальное int: " + Integer.MAX_VALUE);

        // 4. int → short
        System.out.println("\n4. int → short:");
        int mediumInt = 35000; // больше чем short может хранить (max 32767)
        short fromInt = (short) mediumInt;
        System.out.println("   int: " + mediumInt);
        System.out.println("   (short)int: " + fromInt);
        System.out.println("   Произошло переполнение: 35000 - 32768 = " + (35000 - 32768));

        // 5. int → byte
        System.out.println("\n5. int → byte:");
        int normalInt = 200; // больше чем byte может хранить (max 127)
        byte fromInt2 = (byte) normalInt;
        System.out.println("   int: " + normalInt);
        System.out.println("   (byte)int: " + fromInt2);
        System.out.println("   200 в двоичном: 11001000");
        System.out.println("   как byte со знаком: -56 (первый бит 1 = отрицательный)");

        // 6. double → int
        System.out.println("\n6. double → int:");
        double precise = 999.999;
        int truncated = (int) precise;
        System.out.println("   double: " + precise);
        System.out.println("   (int)double: " + truncated);
        System.out.println("   Округление ВНИЗ (не по математическим правилам!)");

        // 7. char → byte (особый случай)
        System.out.println("\n7. char → byte:");
        char letter = 'Я'; // кириллическая Я, Unicode 1071
        byte charToByte = (byte) letter;
        System.out.println("   char 'Я': Unicode " + (int) letter);
        System.out.println("   (byte)char: " + charToByte);
        System.out.println("   Произошло усечение (сохранились только младшие 8 бит)");

        // 8. Правильные (безопасные) преобразования
        System.out.println("\n=== Безопасные преобразования ===");

        int safeInt = 100;
        byte safeByte = (byte) safeInt;
        System.out.println("   int(100) → byte: " + safeByte + " (безопасно, 100 в диапазоне byte)");

        double smallDouble = 50.0;
        int safeFromDouble = (int) smallDouble;
        System.out.println("   double(50.0) → int: " + safeFromDouble + " (безопасно)");

        // 9. Преобразование с проверкой диапазона
        System.out.println("\n=== Преобразование с проверкой ===");

        int valueToConvert = 200;
        if (valueToConvert >= Byte.MIN_VALUE && valueToConvert <= Byte.MAX_VALUE) {
            byte checkedByte = (byte) valueToConvert;
            System.out.println("   int(" + valueToConvert + ") → byte: безопасно");
        } else {
            System.out.println("   int(" + valueToConvert + ") → byte: ОПАСНО! Выход за диапазон byte");
        }

        // 10. Множественные преобразования
        System.out.println("\n=== Цепочка преобразований ===");

        double start = 1234.5678;
        byte finalByte = (byte) ((int) (float) start);
        System.out.println("   double(1234.5678) → float → int → byte:");
        System.out.println("   Шаг 1: double → float: " + (float) start);
        System.out.println("   Шаг 2: float → int: " + (int) (float) start);
        System.out.println("   Шаг 3: int → byte: " + finalByte);

        // 11. Особый случай: отрицательные числа
        System.out.println("\n=== Отрицательные числа ===");

        int negativeInt = -100;
        byte negativeByte = (byte) negativeInt;
        System.out.println("   int(-100) → byte: " + negativeByte + " (корректно)");

        double negativeDouble = -123.456;
        int negativeToInt = (int) negativeDouble;
        System.out.println("   double(-123.456) → int: " + negativeToInt + " (округление ВНИЗ к -124)");

        // 12. Потеря информации при арифметике с последующим приведением
        System.out.println("\n=== Арифметика + приведение ===");

        byte b1 = 100;
        byte b2 = 50;
        // byte sum = b1 + b2; // Ошибка компиляции! b1 и b2 продвигаются к int
        byte sum = (byte) (b1 + b2); // Явное приведение необходимо
        System.out.println("   byte(100) + byte(50) = int(150) → byte: " + sum);

        // 13. Переполнение в цикле
        System.out.println("\n=== Переполнение в цикле ===");

        System.out.println("   Пример с byte в цикле:");
        for (byte i = 120; i < 130; i++) {
            System.out.println("   i = " + i + " (переполнение после 127!)");
            if (i == 127) {
                System.out.println("   Достигнут максимум byte (127)");
            }
            if (i < 120 && i > 0) { // Это предотвратит бесконечный цикл
                break;
            }
        }
    }
}

//3.7
/*
int a = 120;
byte b = a + 10;        // ОШИБКА компиляции!
byte c = (byte)(a + 10); // Безопасно: 130 → -126 (переполнение)
byte d = a + 1;         // ОШИБКА компиляции!
*/
//Правильно:
/*
int a = 120;
// byte b = a + 10; // Ошибка компиляции
byte b = (byte)(a + 10); // Можно так исправить
byte c = (byte)(a + 10); // c = -126
// byte d = a + 1; // Ошибка компиляции
byte d = (byte)(a + 1); // d = 121
 */

//3.8
public class VarForBeginners {
    public static void main(String[] args) {
        // Пример 1: Простые типы
        var num = 10;          // автоматически становится int
        var price = 99.99;        // автоматически становится double
        var name = "Иван";        // автоматически становится String
        var answer = true;        // автоматически становится boolean
        var letter = 'А';         // автоматически становится char

        System.out.println(num + " - это int");
        System.out.println(name + " - это double");
        System.out.println(name + " - это String");

        // Пример 2: Массивы
        var evals = new int[]{5, 4, 3, 5, 4}; // int[]
        var names = new String[]{"Аня", "Вова", "Петя"}; // String[]

        // Пример 3: Список (коллекция)
        var LISTik = new ArrayList<String>();
        LISTik.add("Хлеб");
        LISTik.add("Молоко");
        LISTik.add("Яблоки");

        System.out.println("\nСписок покупок: " + LISTik);

        // Пример 4: Цикл с var
        System.out.println("\nПеребор списка:");
        for (var prod : LISTik) {
            System.out.println(" - " + prod);
        }

        // Пример 5: Простой счетчик
        var count = 0;
        for (var i = 0; i < 5; i++) {
            count = count + 1;
        }
        System.out.println("\nСчетчик: " + count);
    }
}