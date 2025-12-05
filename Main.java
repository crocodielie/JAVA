import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class ReadFileExample {
    public static void main(String[] args) {
        try {
            // Создаем Scanner для чтения из файла
            Scanner fileScanner = new Scanner(new File("C:\\Users\\79248\\IdeaProjects\\41\\src\\data.txt"));

            System.out.println("Содержимое файла:");
            System.out.println("-----------------");

            // Читаем файл построчно
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(line);
            }

            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден!");
        }
    }
}