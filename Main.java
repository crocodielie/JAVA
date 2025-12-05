/**
 * Простой калькулятор для выполнения базовых арифметических операций.
 * Этот класс демонстрирует создание простой Java-программы с документацией.
 */
class Calculator {

    /**
     * Главный метод программы.
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        System.out.println("Простой калькулятор");

        int a = 10;
        int b = 5;

        System.out.println("Число A = " + a);
        System.out.println("Число B = " + b);

        System.out.println("Сложение: " + add(a, b));
        System.out.println("Вычитание: " + subtract(a, b));
        System.out.println("Умножение: " + multiply(a, b));

        try {
            System.out.println("Деление: " + divide(a, b));
        } catch (ArithmeticException e) {
            System.out.println("Ошибка при делении: " + e.getMessage());
        }
    }

    /**
     * Складывает два целых числа.
     * @param a первое слагаемое
     * @param b второе слагаемое
     * @return сумма a и b
     */
    public static int add(int a, int b) {
        return a + b;
    }

    /**
     * Вычитает одно число из другого.
     * @param a уменьшаемое
     * @param b вычитаемое
     * @return разность a и b
     */
    public static int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Умножает два числа.
     * @param a первый множитель
     * @param b второй множитель
     * @return произведение a и b
     */
    public static int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Делит одно число на другое.
     * @param a делимое
     * @param b делитель (не должен быть равен 0)
     * @return результат деления a на b
     * @throws ArithmeticException если делитель равен 0
     */
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль невозможно");
        }
        return (double) a / b;
    }
}