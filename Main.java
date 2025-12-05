import java.util.Scanner;

class GreetingProgram {
    public static void main(String[] args) {
        // Создаем объект Scanner для чтения ввода с клавиатуры
        Scanner scanner = new Scanner(System.in);

        // Запрашиваем имя у пользователя
        System.out.print("Введите ваше имя: ");

        // Считываем введенное имя
        String name = scanner.nextLine();

        // Выводим приветствие
        System.out.println("Привет, " + name + "!");

        // Закрываем Scanner (хорошая практика)
        scanner.close();
    }
}