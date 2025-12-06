// Внешний класс
class ClassA {

    // Вложенный статический класс
    public static class NestedClass {
        public void func() {
            System.out.println("Метод func() вложенного класса");
        }

        public void showMessage(String message) {
            System.out.println("Сообщение: " + message);
        }
    }

    // Метод внешнего класса
    public void outerMethod() {
        System.out.println("Метод внешнего класса");
    }
}

// Главный класс для тестирования
public class Main {
    public static void main(String[] args) {
        // Создание объекта вложенного класса (КАК В ПРИМЕРЕ)
        ClassA.NestedClass nestedObj = new ClassA.NestedClass();

        // Вызов метода вложенного класса
        nestedObj.func();  // Метод func() вложенного класса

        // Вызов другого метода
        nestedObj.showMessage("Привет из вложенного класса!");

        // Создание объекта внешнего класса (если нужно)
        ClassA outerObj = new ClassA();
        outerObj.outerMethod();  // Метод внешнего класса

        // Можно создать несколько объектов вложенного класса
        ClassA.NestedClass anotherNested = new ClassA.NestedClass();
        anotherNested.func();
    }
}