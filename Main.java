// 17.1
import java.util.*;
//Пример 1 - с собственным параметризированным классом
class Box<T> {
    private T content;

    public Box(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }
}

class InstanceOfExample2 {
    public static void main(String[] args) {
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> integerBox = new Box<>(42);

        // Проверка типа Box
        System.out.println(stringBox instanceof Box); // true

        // Из-за стирания типов нельзя проверить параметр типа во время выполнения
        // Это НЕ скомпилируется:
        // System.out.println(stringBox instanceof Box<String>);

        // Но можно проверять содержимое
        Object content = stringBox.getContent();
        System.out.println(content instanceof String); // true
        System.out.println(integerBox.getContent() instanceof Integer); // true
    }
}

//Пример 2 - с иерархией классов

class Animal {}
class Dog extends Animal {}
class Cat extends Animal {}

class Container<T> {
    private T item;

    public Container(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

class InstanceOfExample3 {
    public static void main(String[] args) {
        Container<Dog> dogContainer = new Container<>(new Dog());
        Container<Animal> animalContainer = new Container<>(new Cat());

        // Проверка самого контейнера
        System.out.println(dogContainer instanceof Container); // true

        // Проверка содержимого
        System.out.println(dogContainer.getItem() instanceof Dog); // true
        System.out.println(dogContainer.getItem() instanceof Animal); // true
        System.out.println(animalContainer.getItem() instanceof Animal); // true
    }
}

//17.2

// Простая иерархия
class Fruit {
    String name;
    Fruit(String name) { this.name = name; }
}

class Apple extends Fruit {
    Apple(String name) { super(name); }
}

class Orange extends Fruit {
    Orange(String name) { super(name); }
}

class SimpleExample {

    // <? extends Fruit>
    static void printFruits(List<? extends Fruit> fruits) {
        for (Fruit f : fruits) {
            System.out.print(f.name + " ");
        }
        System.out.println();

        Fruit first = fruits.get(0);
    }

    // <? super Apple>
    static void addApples(List<? super Apple> basket) {
        basket.add(new Apple("яблоко1"));
        basket.add(new Apple("яблоко2"));
    }

    public static void main(String[] args) {
        System.out.println("1. Чтение фруктов <? extends Fruit>:");

        List<Fruit> fruits = Arrays.asList(new Apple("Антоновка"), new Orange("Валенсия"));
        List<Apple> apples = Arrays.asList(new Apple("Голден"), new Apple("Фуджи"));

        printFruits(fruits);  // OK
        printFruits(apples);  // OK - List<Apple> extends List<? extends Fruit>

        System.out.println("\n2. Добавление яблок <? super Apple>:");

        List<Fruit> fruitBasket = new ArrayList<>();
        List<Apple> appleBasket = new ArrayList<>();
        List<Object> anyBasket = new ArrayList<>();

        addApples(fruitBasket);   // OK - Fruit супер Apple
        System.out.println("Фрукты: " + fruitBasket.size());

        addApples(appleBasket);   // OK - Apple тот же класс
        System.out.println("Яблоки: " + appleBasket.size());

        addApples(anyBasket);     // OK - Object супер всего
        System.out.println("Объекты: " + anyBasket.size());

        System.out.println("\n3. Правило PECS:");
        System.out.println("extends - ЧИТАТЬ из списка");
        System.out.println("super   - ПИСАТЬ в список");
    }
}

/**
 * <? extends T>:
 * Когда использовать: Когда вы только читаете данные из коллекции
 * * Что позволяет: Принимать коллекции типа T или любых его подклассов
 * * Что можно делать: Только читать элементы как T, нельзя добавлять (кроме null)
 * * Мнемоника: PECS - Producer Extends (поставщик использует extends)
 *
 * <? super T>:
 * Когда использовать: Когда вы только записываете данные в коллекцию
 * * Что позволяет: Принимать коллекции типа T или любых его суперклассов
 * * Что можно делать: Добавлять элементы типа T (и его подклассы), читать как Object
 * * Мнемоника: PECS - Consumer Super (потребитель использует super)
 */