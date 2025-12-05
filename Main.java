//22.1
class Animal {
    String name = "Animal";

    Animal(String name) {
        this.name = name;
    }

    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    String name = "Dog";

    Dog() {
        super("Super Animal"); // 1. Вызов конструктора родителя
    }

    void printNames() {
        System.out.println("My name: " + name); // Dog
        System.out.println("Parent name: " + super.name); // Super Animal
    }

    @Override
    void sound() {
        super.sound(); // 2. Вызов метода родителя
        System.out.println("Woof!");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.printNames();
        dog.sound();
    }
}

//22.2
/*
Если переменная a и метод method() определены только в классе A (а не в классе B),
то код в классе C будет работать нормально.
 */

//22.3
class A {
    int a;
    int b;
    int c;
    int z;

    // 1. Базовый конструктор
    public A() {
        this(0, 0, 0); // Вызов конструктора с тремя параметрами
    }

    // 2. Конструктор с одним параметром
    public A(int a) {
        this(a, 0, 0); // Вызов конструктора с тремя параметрами
    }

    // 3. Конструктор с двумя параметрами
    public A(int a, int b) {
        this(a, b, 0); // Вызов конструктора с тремя параметрами
    }

    // 4. Главный конструктор с тремя параметрами
    public A(int a, int b, int c) {
        // this() уже нельзя использовать - это будет единственный конструктор без this()
        this.a = a;
        this.b = b;
        this.c = c;
        this.z = 1; // Общая инициализация для всех конструкторов
    }
}