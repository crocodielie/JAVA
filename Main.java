class A {
    public static int a = 1;
    public static int b;

    public static void printVars() {
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    public static void main(String[] args) {
        System.out.println("=== Все способы вызова printVars() ===\n");

        // 1. Через имя класса (лучший способ)
        System.out.println("1. A.printVars():");
        A.printVars();

        // 2. Через объект класса
        System.out.println("\n2. obj.printVars():");
        A obj = new A();
        obj.printVars();

        // 3. Через другой объект
        System.out.println("\n3. obj2.printVars():");
        A obj2 = new A();
        obj2.printVars();

        // 4. Через null (работает, но не надо так делать!)
        System.out.println("\n4. nullObj.printVars():");
        A nullObj = null;
        nullObj.printVars();

        // 5. Прямо в том же классе
        System.out.println("\n5. Прямой вызов в методе:");
        printVars();

        // 6. Из статического метода другого класса в том же файле
        System.out.println("\n6. Из класса B:");
        B.callPrintVars();
    }
}

// Второй класс в том же файле
class B {
    static void callPrintVars() {
        A.printVars();
    }
}