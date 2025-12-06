//23.1
class Calculator {
    // Перегруженные методы:
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

//23.2
class Animal {
    public String sound() {
        return "Some sound";
    }
}

class Dog extends Animal {
    @Override
    public String sound() {
        return "Bark";
    }
}
//Если у переопределенного метода не совпадает тип возвращаемого значения — будет ошибка компиляции.

//23.3
class Parent {
    public void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override
    public void sh0w() { // Ошибка компиляции благодаря @Override
        System.out.println("Child");
    }
}
/*
Без @Override метод sh0w был бы просто новым методом класса Child, и ошибка бы не обнаружилась.
С @Override компилятор проверяет, действительно ли метод переопределяет родительский, и находит опечатку в имени.
 */