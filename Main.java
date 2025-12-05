// 3.1
import java.io.FileInputStream;
import java.io.IOException;

class InputStreamExample {
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("test.txt")) {
            int data;
            while ((data = fis.read()) != -1) {
                System.out.print((char) data);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

//3.2
import java.io.FileOutputStream;
import java.io.IOException;

class OutputStreamExample {
    public static void main(String[] args) {
        try (FileOutputStream fos = new FileOutputStream("output.txt")) {
            String text = "Hello, World!";
            for (int i = 0; i < text.length(); i++) {
                fos.write(text.charAt(i)); // запись каждого символа как байта
            }
            System.out.println("Данные записаны.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

//3.3
/**
 * Классы Reader и Writer предназначены для работы с символьными потоками
 * (текстом), в то время как InputStream и OutputStream работают с байтовыми потоками.
 * Причина разделения:

 * Reader/Writer автоматически обрабатывают кодировку символов (UTF-8, Windows-1251 и т.д.), что удобно для текста.

 * InputStream/OutputStream используются для бинарных данных (изображения, архивы, видео).

 * Пример: чтение текста из файла в кодировке UTF-8 проще с FileReader, чем с FileInputStream.
 */

//3.4
//Интерфейс AutoCloseable позволяет автоматически закрывать ресурсы
// (файлы, сетевые соединения) с помощью блока try-with-resources.

import java.io.FileInputStream;
import java.io.IOException;

class AutoCloseableExample {
    public static void main(String[] args) {
        // try-with-resources автоматически вызовет close()
        try (FileInputStream fis = new FileInputStream("test.txt")) {
            // работа с файлом
            int data = fis.read();
            System.out.println("Прочитано: " + (char) data);
        } catch (IOException e) {
            e.printStackTrace();
        }
        // fis.close() вызывается автоматически
    }
}