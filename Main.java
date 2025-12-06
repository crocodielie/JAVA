//30.1
// Интерфейс с default и static методами
interface Vehicle {

    // Абстрактный метод (должен быть реализован в классе)
    void start();

    // Default метод (необязательно переопределять)
    default void honk() {
        System.out.println("Vehicle is honking!");
    }

    // Static метод (вызывается по имени интерфейса)
    static void printInfo() {
        System.out.println("This is a Vehicle interface");
        System.out.println("Available methods: start(), honk(), printInfo()");
    }

    // Еще один default метод
    default void stop() {
        System.out.println("Vehicle is stopping");
    }
}

// Класс, реализующий интерфейс
class Car implements Vehicle {

    @Override
    public void start() {
        System.out.println("Car engine started");
    }

    // Можно переопределить default метод (но не обязательно)
    @Override
    public void honk() {
        System.out.println("Car is beeping!");
    }
}

// Еще один класс, реализующий интерфейс
class Bike implements Vehicle {

    @Override
    public void start() {
        System.out.println("Bike pedals ready");
    }

    // Не переопределяем default методы - используем реализацию по умолчанию
}

class InterfaceExample {
    public static void main(String[] args) {
        System.out.println("=== Способы вызова методов интерфейса ===");

        // 1. Через объект класса, реализующего интерфейс
        Car myCar = new Car();
        System.out.println("\n1. Вызов через объект Car:");
        myCar.start();      // Абстрактный метод (реализован в Car)
        myCar.honk();       // Default метод (переопределен в Car)
        myCar.stop();       // Default метод (используется реализация из интерфейса)

        // 2. Вызов static метода - только через имя интерфейса
        System.out.println("\n2. Вызов static метода:");
        Vehicle.printInfo(); // Правильно - через имя интерфейса
        // myCar.printInfo(); // ОШИБКА! Нельзя вызвать static метод через объект

        // 3. Через другой объект
        Bike myBike = new Bike();
        System.out.println("\n3. Вызов через объект Bike:");
        myBike.start();     // Абстрактный метод (реализован в Bike)
        myBike.honk();      // Default метод (используется реализация из интерфейса)
        myBike.stop();      // Default метод (используется реализация из интерфейса)

        // 4. Через ссылку на интерфейс
        System.out.println("\n4. Вызов через ссылку на интерфейс:");
        Vehicle vehicle1 = new Car();
        Vehicle vehicle2 = new Bike();

        vehicle1.start();
        vehicle1.honk();

        vehicle2.start();
        vehicle2.honk();

        // 5. Внутри другого static метода
        System.out.println("\n5. Вызов из другого static метода:");
        demoStaticMethod();
    }

    static void demoStaticMethod() {
        // Вызов static метода интерфейса
        Vehicle.printInfo();
    }
}

//30.2

/**
 * Если класс реализует два интерфейса с одинаковыми default (неабстрактными) методами, возникнет конфликт компиляции.
 * Как выйти из такого положения:
 * 1. Переопределить метод в самом классе
 * 2. Выбрать конкретную реализацию одного из интерфейсов
 * 3. Создать промежуточный интерфейс, разрешающий конфликт
 */

// Первый интерфейс
interface Printer {
    default void print() {
        System.out.println("Printing from Printer interface");
    }

    default void scan() {
        System.out.println("Scanning from Printer");
    }
}

// Второй интерфейс с тем же default методом
interface Scanner {
    default void print() {
        System.out.println("Printing from Scanner interface");
    }

    default void copy() {
        System.out.println("Copying from Scanner");
    }
}

// СИТУАЦИЯ 1: Класс не реализует конфликтующий метод - КОМПИЛЯЦИОННАЯ ОШИБКА
// class MultiFunctionDevice implements Printer, Scanner {
//     // ОШИБКА: класс наследует несвязанные дефолты для print()
//     // из типов Printer и Scanner
// }

// СИТУАЦИЯ 2: Решение конфликта - переопределение метода в классе
class MultiFunctionDevice1 implements Printer, Scanner {

    // ОБЯЗАТЕЛЬНО переопределяем конфликтующий метод
    @Override
    public void print() {
        System.out.println("Printing from MultiFunctionDevice");
        // Можно вызвать одну из реализаций интерфейса
        // Printer.super.print(); // или Scanner.super.print();
    }

    // Не конфликтующие методы можно не переопределять
    void useAllFunctions() {
        print();        // Наш переопределенный метод
        scan();         // Из Printer (нет конфликта)
        copy();         // Из Scanner (нет конфликта)
    }
}

// СИТУАЦИЯ 3: Выбор конкретной реализации из интерфейса
class MultiFunctionDevice2 implements Printer, Scanner {

    @Override
    public void print() {
        // Решаем конфликт, выбирая реализацию из Printer
        Printer.super.print();

        // ИЛИ выбираем реализацию из Scanner
        // Scanner.super.print();

        // ИЛИ пишем свою полностью новую реализацию
        // System.out.println("Custom printing logic");
    }
}

// СИТУАЦИЯ 4: Еще один способ - создание default метода в третьем интерфейсе
interface MultiFunction extends Printer, Scanner {

    // Переопределяем конфликтующий метод прямо в интерфейсе
    @Override
    default void print() {
        System.out.println("Printing from MultiFunction interface");
        // Можно комбинировать вызовы
        Printer.super.scan();
        Scanner.super.copy();
    }
}

// Класс реализует только один интерфейс, который уже разрешил конфликт
class OfficeDevice implements MultiFunction {
    // Нет необходимости переопределять print()
}

// СИТУАЦИЯ 5: Абстрактный метод вместо default
interface Fax {
    // Абстрактный метод - должен быть реализован в классе
    void print();
}

class AllInOneDevice implements Printer, Fax {
    // Должны реализовать print(), т.к. Fax имеет абстрактный метод print()
    @Override
    public void print() {
        System.out.println("Implemented in AllInOneDevice");
        // Можно использовать default реализацию из Printer
        // Printer.super.print();
    }
}

class MultipleInterfacesConflict {
    public static void main(String[] args) {
        System.out.println("=== Решение конфликта default методов ===");

        System.out.println("\n1. Переопределение в классе:");
        MultiFunctionDevice1 device1 = new MultiFunctionDevice1();
        device1.print();

        System.out.println("\n2. Выбор конкретной реализации интерфейса:");
        MultiFunctionDevice2 device2 = new MultiFunctionDevice2();
        device2.print();

        System.out.println("\n3. Решение через третий интерфейс:");
        OfficeDevice officeDevice = new OfficeDevice();
        officeDevice.print();

        System.out.println("\n4. Конфликт default и абстрактного метода:");
        AllInOneDevice allInOne = new AllInOneDevice();
        allInOne.print();

        System.out.println("\n5. Разные вызовы:");
        device1.scan();  // Только из Printer
        device1.copy();  // Только из Scanner
    }
}