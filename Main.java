//9.1
// 1. Бесконечный цикл while (с выходом через break)
class InfiniteWhileExample {
    public static void main(String[] args) {
        int counter = 0;
        while (true) { // бесконечный цикл
            System.out.println("Итерация #" + (counter + 1));
            counter++;

            if (counter >= 5) {
                System.out.println("Выход из цикла!");
                break; // выход из цикла
            }
        }
    }
}

// 2. Бесконечный цикл do-while (с выходом через break)
class InfiniteDoWhileExample {
    public static void main(String[] args) {
        int counter = 0;
        do {
            System.out.println("Итерация #" + (counter + 1));
            counter++;

            if (counter >= 5) {
                System.out.println("Выход из цикла!");
                break; // выход из цикла
            }
        } while (true); // бесконечный цикл
    }
}

//9.2
// Пример использования break и continue в цикле for
class BreakContinueExample {
    public static void main(String[] args) {
        System.out.println("Демонстрация break и continue:");

        // Использование continue для пропуска четных чисел
        System.out.println("Нечетные числа от 1 до 10:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue; // пропускаем четные числа
            }
            System.out.print(i + " ");
        }

        System.out.println("\n\nПоиск числа 5:");

        // Использование break для досрочного выхода
        for (int i = 1; i <= 10; i++) {
            System.out.println("Проверяем число: " + i);

            if (i == 5) {
                System.out.println("Число 5 найдено! Завершаем поиск.");
                break; // досрочный выход из цикла
            }
        }

        System.out.println("\nПропуск числа 7:");
        // Комбинированный пример
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                System.out.println("Пропускаем число 7");
                continue; // пропускаем эту итерацию
            }

            if (i == 9) {
                System.out.println("Достигли числа 9, завершаем");
                break; // выходим из цикла
            }

            System.out.println("Текущее число: " + i);
        }
    }
}
