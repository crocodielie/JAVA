//21.1
class Parent {
    // final метод - нельзя переопределить
    final void show() {
        System.out.println("Это final метод");
    }

    // обычный метод - можно переопределить
    void display() {
        System.out.println("Обычный метод");
    }
}

class Child extends Parent {
    // Можно переопределить
    @Override
    void display() {
        System.out.println("Переопределенный метод");
    }

    // НЕЛЬЗЯ переопределить - ОШИБКА КОМПИЛЯЦИИ!
    /*
    @Override
    void show() {  // Ошибка: show() in Child cannot override show() in Parent
        System.out.println("Пытаюсь переопределить final метод");
    }
    */
}

class Main1 {
    public static void main(String[] args) {
        Child child = new Child();
        child.show();     // Работает - вызывает метод Parent
        child.display();  // Работает - вызывает переопределенный метод
    }
}

//21.2
// final класс - нельзя наследовать
final class FinalClass {
    void show() {
        System.out.println("Я final класс");
    }
}

// ОШИБКА КОМПИЛЯЦИИ - нельзя наследовать final класс
/*
class ChildClass extends FinalClass {  // Ошибка: cannot inherit from final FinalClass
    void display() {
        System.out.println("Пытаюсь наследовать");
    }
}
*/

// Пример обычного класса для сравнения
class NormalClass {
    void test() {
        System.out.println("Можно наследовать");
    }
}

class ChildOfNormal extends NormalClass {
    // Все работает - не final класс
}

class Main2 {
    public static void main(String[] args) {
        FinalClass obj1 = new FinalClass();  // OK - можно создавать объекты
        obj1.show();

        // FinalClass нельзя расширить, но можно использовать
    }
}