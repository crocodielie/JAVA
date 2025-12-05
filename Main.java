// 8.1
class SwitchTypes {
    public static void main(String[] args) {
        // 1. Целочисленные типы: byte, short, int, char
        int day = 3;
        switch (day) {
            case 1: System.out.println("Понедельник"); break;
            case 2: System.out.println("Вторник"); break;
            case 3: System.out.println("Среда"); break;
            default: System.out.println("Другой день");
        }

        byte month = 2;
        switch (month) {
            case 1: System.out.println("Январь"); break;
            case 2: System.out.println("Февраль"); break;
        }

        char grade = 'B';
        switch (grade) {
            case 'A': System.out.println("Отлично"); break;
            case 'B': System.out.println("Хорошо"); break;
            case 'C': System.out.println("Удовлетворительно"); break;
        }

        // 2. String (начиная с Java 7)
        String color = "RED";
        switch (color) {
            case "RED": System.out.println("Красный"); break;
            case "GREEN": System.out.println("Зеленый"); break;
            case "BLUE": System.out.println("Синий"); break;
        }

        // 3. Enum
        enum Season { SPRING, SUMMER, AUTUMN, WINTER }
        Season season = Season.SUMMER;
        switch (season) {
            case SPRING: System.out.println("Весна"); break;
            case SUMMER: System.out.println("Лето"); break;
            case AUTUMN: System.out.println("Осень"); break;
            case WINTER: System.out.println("Зима"); break;
        }

        // 4. Byte, Short, Character, Integer (автораспаковка)
        Integer number = 5;
        switch (number) {
            case 5: System.out.println("Пять"); break;
            case 10: System.out.println("Десять"); break;
        }
    }
}

//8.2
/**
 * В языке Java, если в switch отсутствует break в каком-либо case,
 * выполнение кода "проваливается" (fall-through) на следующий case,
 * пока не встретит break или не закончится switch.
*/
class SwitchFallThroughExample {
    public static void main(String[] args) {
        int value = 2;
        int i = 0;

        switch (value) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                // Здесь нет break, поэтому выполнение перейдёт к case 3
            case 3:
                i = 3;
                break;
            default:
                i = -1;
                break;
        }

        System.out.println("i = " + i); // Выведет: i = 3
    }
}
