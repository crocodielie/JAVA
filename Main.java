// Перегрузка
class OverloadingExample {

    // 1. Метод без параметров
    public void printMessage() {
        System.out.println("Привет!");
    }

    // 2. Перегруженный метод с одним параметром
    public void printMessage(String name) {
        System.out.println("Привет, " + name + "!");
    }

    // 3. Перегруженный метод с двумя параметрами
    public void printMessage(String name, int age) {
        System.out.println("Привет, " + name + "! Тебе " + age + " лет.");
    }

    // 4. Перегруженный метод с другим типом параметра
    public void printMessage(int number) {
        System.out.println("Число: " + number);
    }

    // 5. Перегруженный метод с разным порядком параметров
    public void printMessage(int number, String text) {
        System.out.println(number + " - " + text);
    }

    // ОШИБКА: нельзя перегружать только по возвращаемому значению
    /*
    public String printMessage() {
        return "Привет!";
    }
    */

    // Пример с разными типами
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        OverloadingExample example = new OverloadingExample();

        System.out.println("=== Перегрузка методов ===");

        // Вызов разных версий перегруженных методов
        example.printMessage();
        example.printMessage("Анна");
        example.printMessage("Иван", 25);
        example.printMessage(42);
        example.printMessage(10, "яблок");

        System.out.println("\n=== Перегрузка математических методов ===");
        System.out.println("Сумма int: " + example.add(5, 3));
        System.out.println("Сумма double: " + example.add(5.5, 3.2));
        System.out.println("Сумма трех чисел: " + example.add(1, 2, 3));
    }
}

// Переопределение
// Базовый класс
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    // Метод, который будет переопределен в подклассах
    public void makeSound() {
        System.out.println(name + " издает какой-то звук");
    }

    public void eat() {
        System.out.println(name + " ест");
    }

    public void sleep() {
        System.out.println(name + " спит");
    }
}

// Подкласс 1
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    // Переопределение метода makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " лает: Гав-гав!");
    }

    // Новый метод, специфичный для Dog
    public void wagTail() {
        System.out.println(name + " виляет хвостом");
    }
}

// Подкласс 2
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // Переопределение метода makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " мяукает: Мяу-мяу!");
    }

    // Переопределение метода eat()
    @Override
    public void eat() {
        System.out.println(name + " ест рыбу");
    }
}

// Подкласс 3
class Bird extends Animal {
    public Bird(String name) {
        super(name);
    }

    // Переопределение метода makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " чирикает: Чик-чирик!");
    }

    // Новый метод
    public void fly() {
        System.out.println(name + " летает");
    }

    // Переопределение с вызовом родительского метода
    @Override
    public void sleep() {
        super.sleep(); // вызываем родительский метод
        System.out.println(name + " спит на ветке");
    }
}

// Главный класс
class OverrideExample {
    public static void main(String[] args) {
        System.out.println("=== Переопределение методов ===");

        // Создаем массив животных (полиморфизм)
        Animal[] animals = {
                new Dog("Бобик"),
                new Cat("Мурка"),
                new Bird("Кеша"),
                new Animal("Неизвестное животное")
        };

        // Демонстрация переопределения
        for (Animal animal : animals) {
            System.out.println("\n--- " + animal.getClass().getSimpleName() + " ---");
            animal.makeSound(); // Вызовется переопределенный метод
            animal.eat();
            animal.sleep();

            // Проверка типа и вызов специфичных методов
            if (animal instanceof Dog) {
                ((Dog) animal).wagTail();
            } else if (animal instanceof Bird) {
                ((Bird) animal).fly();
            }
        }

        System.out.println("\n=== Прямые вызовы ===");

        Dog dog = new Dog("Шарик");
        dog.makeSound(); // Переопределенный метод
        dog.eat(); // Унаследованный метод

        Cat cat = new Cat("Васька");
        cat.makeSound(); // Переопределенный метод
        cat.eat(); // Переопределенный метод
    }
}