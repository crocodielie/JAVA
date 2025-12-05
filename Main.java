class VarargsExample {

    // Метод 1: Сумма целых чисел (только varargs)
    public static int sumInts(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Метод 2: Сумма двух целых чисел
    public static int sum(int a, int b) {
        return a + b;
    }

    // Метод 3: Сумма трех целых чисел
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }

    // Метод 4: Сумма вещественных чисел
    public static double sumDoubles(double... numbers) {
        double total = 0;
        for (double num : numbers) {
            total += num;
        }
        return total;
    }

    // Метод 5: Объединение строк
    public static String concatenate(String... strings) {
        StringBuilder result = new StringBuilder();
        for (String str : strings) {
            result.append(str);
        }
        return result.toString();
    }

    // Метод 6: С обычным и varargs параметром (без перегрузки)
    public static void printNumbers(String message, int... numbers) {
        System.out.print(message + ": ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("1. Сумма целых чисел:");
        System.out.println("sum(1, 2) = " + sum(1, 2));                    // 2 параметра
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));              // 3 параметра
        System.out.println("sumInts(1, 2, 3, 4, 5) = " + sumInts(1, 2, 3, 4, 5)); // 5 параметров
        System.out.println("sumInts() = " + sumInts());                    // 0 параметров

        System.out.println("\n2. Сумма вещественных чисел:");
        System.out.println("sumDoubles(1.5, 2.5) = " + sumDoubles(1.5, 2.5));
        System.out.println("sumDoubles(1.1, 2.2, 3.3) = " + sumDoubles(1.1, 2.2, 3.3));

        System.out.println("\n3. Объединение строк:");
        System.out.println("concatenate(\"Hello\", \" \", \"World\") = \"" +
                concatenate("Hello", " ", "World") + "\"");
        System.out.println("concatenate(\"Java\", \" \", \"is\", \" \", \"cool\") = \"" +
                concatenate("Java", " ", "is", " ", "cool") + "\"");

        System.out.println("\n4. Метод с обычным и varargs параметром:");
        printNumbers("Результат", 10, 20, 30);
        printNumbers("Числа", 5, 15, 25);

        System.out.println("\n5. Массив как varargs параметр:");
        int[] arr = {100, 200, 300};
        System.out.println("sumInts(arr) = " + sumInts(arr));

        System.out.println("\n6. Разные вызовы без неоднозначности:");
        // Теперь нет конфликтов:
        System.out.println("sumInts(1) = " + sumInts(1));          // varargs с одним параметром
        System.out.println("sum(1, 2) = " + sum(1, 2));            // метод для двух параметров
        System.out.println("sum(1, 2, 3) = " + sum(1, 2, 3));      // метод для трех параметров
        System.out.println("sumInts(1, 2, 3, 4) = " + sumInts(1, 2, 3, 4)); // varargs
    }
}