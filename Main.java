class ExceptionExample {

    public static void main(String[] args) {
        System.out.println("Начало программы");

        try {
            // Первое исключение - будет перехвачено
            System.out.println("Попытка деления на ноль...");
            int result = 10 / 0; // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Исключение перехвачено: " + e.getMessage());
        }

        // Второе исключение - не будет перехвачено
        System.out.println("Попытка доступа к несуществующему элементу массива...");
        int[] array = new int[5];
        int value = array[10]; // ArrayIndexOutOfBoundsException

        System.out.println("Конец программы"); // Эта строка не будет выполнена
    }
}