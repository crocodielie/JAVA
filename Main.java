//6.1
class DecodeExample {
    public static void main(String[] args) {
        // Пример 1: Десятичное число
        String decimalStr = "123";
        Integer int1 = Integer.decode(decimalStr);
        System.out.println(int1); // 123

        // Пример 2: Шестнадцатеричное число (начинается с 0x или #)
        String hexStr = "0x1A";
        Integer int2 = Integer.decode(hexStr);
        System.out.println(int2); // 26

        // Пример 3: Восьмеричное число (начинается с 0)
        String octalStr = "0123";
        Integer int3 = Integer.decode(octalStr);
        System.out.println(int3); // 83

        // Пример 4: Отрицательное шестнадцатеричное число
        String negativeHex = "-0xFF";
        Integer int4 = Integer.decode(negativeHex);
        System.out.println(int4); // -255

        // Пример 5: Для Long
        String longStr = "0x100000000";
        Long long1 = Long.decode(longStr);
        System.out.println(long1); // 4294967296
    }
}

//6.2
class BooleanExample {
    public static void main(String[] args) {
        // Способ 1: Литералы (примитивный тип)
        boolean primitive1 = true;
        boolean primitive2 = false;

        // Способ 2: Конструктор Boolean(boolean value)
        Boolean bool1 = new Boolean(true);
        Boolean bool2 = new Boolean(false);

        // Способ 3: Конструктор Boolean(String s)
        Boolean bool3 = new Boolean("true");
        Boolean bool4 = new Boolean("false");
        Boolean bool5 = new Boolean("TRUE"); // нечувствителен к регистру
        Boolean bool6 = new Boolean("anything"); // false

        // Способ 4: Статический метод Boolean.valueOf(boolean)
        Boolean bool7 = Boolean.valueOf(true);
        Boolean bool8 = Boolean.valueOf(false);

        // Способ 5: Статический метод Boolean.valueOf(String)
        Boolean bool9 = Boolean.valueOf("true");
        Boolean bool10 = Boolean.valueOf("false");

        // Способ 6: Автоупаковка (autoboxing)
        Boolean bool11 = true;
        Boolean bool12 = false;

        // Способ 7: Результат сравнения или логической операции
        Boolean bool13 = (5 > 3); // true
        Boolean bool14 = (5 == 3); // false
        Boolean bool15 = !true; // false
        Boolean bool16 = true && false; // false
        Boolean bool17 = true || false; // true

        // Вывод значений
        System.out.println(primitive1 + " " + primitive2);
        System.out.println(bool1 + " " + bool2 + " " + bool3 + " " + bool4);
        System.out.println(bool5 + " " + bool6 + " " + bool7 + " " + bool8);
        System.out.println(bool9 + " " + bool10 + " " + bool11 + " " + bool12);
        System.out.println(bool13 + " " + bool14 + " " + bool15 + " " + bool16 + " " + bool17);
    }
}

//6.3
class AutoboxingNullExample {
    public static void main(String[] args) {
        // Создаем null ссылку на Integer
        Integer nullableInteger = null;

        try {
            // Попытка автораспаковки null в int
            int primitiveInt = nullableInteger; // NullPointerException!
            System.out.println("Значение: " + primitiveInt);
        } catch (NullPointerException e) {
            System.out.println("Поймано NullPointerException: " + e.getMessage());
        }

        // Другой пример - использование в арифметической операции
        Integer anotherNull = null;
        try {
            int result = anotherNull + 5; // Автораспаковка null -> NPE
        } catch (NullPointerException e) {
            System.out.println("NPE при сложении: " + e.getMessage());
        }

        // Пример с boolean
        Boolean nullableBoolean = null;
        try {
            boolean bool = nullableBoolean; // NPE!
        } catch (NullPointerException e) {
            System.out.println("NPE для Boolean: " + e.getMessage());
        }
    }
}

//6.4
/*
ai==ii true
bi==ii true
ai==bi false
ai.equals(ii) -> true
bi.equals(ii) -> true
ai.equals(bi) -> true

a2==i2 true
b2==i2 true
a2==b2 true
a2.equals(i2) -> true
b2.equals(i2) -> true
a2.equals(b2) -> true
 */
/**
 * Сравнение == между Integer и int:
 * * При сравнении объекта-обертки с примитивом происходит автораспаковка
 * * Integer распаковывается в int, сравниваются значения
 * * Поэтому ai == ii, bi == ii, a2 == i2, b2 == i2 — все true
 * * Сравнение == между двумя Integer:
 * * Здесь сравниваются ссылки на объекты, а не значения
 * * Для ii = 128: ai == bi — false (разные объекты)
 * * Для i2 = 127: a2 == b2 — true (один и тот же объект из кэша)
 * * Метод equals():
 * * Всегда сравнивает значения, а не ссылки
 * * Поэтому все вызовы equals() возвращают true
 *
 * * Класс IntegerCache — это внутренний статический класс в Integer
 * * Он кэширует объекты Integer для значений от -128 до 127 (по умолчанию)
 * * При автоупаковке значений в этом диапазоне возвращаются готовые объекты из кэша
 * * Для значений вне этого диапазона создаются новые объекты
 */