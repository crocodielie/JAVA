//32.1
class StringBuilderExample {
    public static void main(String[] args) {
        // Создаем объекты
        StringBuilder sb = new StringBuilder("Hello");
        StringBuffer sbf = new StringBuffer("World");

        System.out.println("=== StringBuilder ===");

        // 1. append() - добавляет текст в конец строки
        sb.append(" Java");
        System.out.println("1. append(): " + sb); // Hello Java

        // 2. insert() - вставляет текст на указанную позицию
        sb.insert(6, "Dear ");
        System.out.println("2. insert(): " + sb); // Hello Dear Java

        // 3. delete() - удаляет символы между указанными индексами
        sb.delete(5, 10);
        System.out.println("3. delete(): " + sb); // Hello Java

        // 4. reverse() - переворачивает строку задом наперед
        sb.reverse();
        System.out.println("4. reverse(): " + sb); // avaJ olleH

        // 5. setCharAt() - заменяет один символ в указанной позиции
        sb.setCharAt(0, 'J');
        System.out.println("5. setCharAt(): " + sb); // Java olleH

        // Возвращаем обратно для следующих примеров
        sb.reverse();
        sb.setCharAt(0, 'H');

        // 6. replace() - заменяет часть строки на новую подстроку
        sb.replace(6, 10, "Beautiful");
        System.out.println("6. replace(): " + sb); // Hello Beautiful

        // 7. length() - возвращает текущую длину строки
        System.out.println("7. length(): " + sb.length()); // 15

        // 8. capacity() - возвращает текущую емкость
        System.out.println("8. capacity(): " + sb.capacity()); // 21 (по умолчанию 16 + 5)

        // 9. substring() - возвращает часть строки как новый String
        System.out.println("9. substring(0, 5): " + sb.substring(0, 5)); // Hello

        // 10. indexOf() - ищет первое вхождение подстроки
        System.out.println("10. indexOf('Beau'): " + sb.indexOf("Beau")); // 6

        System.out.println("\n=== StringBuffer ===");

        // Аналогичные методы для StringBuffer
        sbf.append("!");
        System.out.println("StringBuffer: " + sbf); // World!

        // StringBuffer потокобезопасен, StringBuilder - нет
    }
}

//32.2
class StringConversion {
    public static void main(String[] args) {
        // 1. String -> StringBuilder
        String str = "Hello";
        StringBuilder sb = new StringBuilder(str); // Конструктор
        System.out.println("String -> StringBuilder: " + sb);

        // 2. String -> StringBuffer
        StringBuffer sbf = new StringBuffer(str); // Конструктор
        System.out.println("String -> StringBuffer: " + sbf);

        // 3. StringBuilder -> String
        sb.append(" World");
        String strFromSB = sb.toString(); // Метод toString()
        System.out.println("StringBuilder -> String: " + strFromSB);

        // 4. StringBuffer -> String
        sbf.append(" Java");
        String strFromSBF = sbf.toString(); // Метод toString()
        System.out.println("StringBuffer -> String: " + strFromSBF);

        // 5. StringBuilder -> StringBuffer (через String)
        StringBuilder sb2 = new StringBuilder("Test");
        String tempStr = sb2.toString(); // Сначала в String
        StringBuffer sbf2 = new StringBuffer(tempStr); // Потом в StringBuffer
        System.out.println("StringBuilder -> StringBuffer: " + sbf2);

        // 6. StringBuffer -> StringBuilder (через String)
        StringBuffer sbf3 = new StringBuffer("Example");
        String tempStr2 = sbf3.toString(); // Сначала в String
        StringBuilder sb3 = new StringBuilder(tempStr2); // Потом в StringBuilder
        System.out.println("StringBuffer -> StringBuilder: " + sb3);

        // 7. Добавление String к StringBuilder
        String newStr = " Additional";
        sb.append(newStr); // append() принимает String
        System.out.println("String + StringBuilder: " + sb);
    }
}