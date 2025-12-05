// 1. Private доступ
class PrivateExample {
    private String secret = "Секретная информация";

    private void showSecret() {
        System.out.println("Секрет: " + secret);
    }

    public void publicMethod() {
        System.out.println("Это публичный метод");
        showSecret(); // Можно вызвать private метод из того же класса
    }

    public static void main(String[] args) {
        PrivateExample example = new PrivateExample();
        example.publicMethod();
        // example.showSecret(); // Ошибка! private метод недоступен извне
        // System.out.println(example.secret); // Ошибка! private поле недоступно
    }
}

// 2. Package-private (без спецификатора)
// Класс 1: с package-private методами
class PackagePrivateExample {
    String packagePrivateField = "Доступно в том же пакете";

    void packagePrivateMethod() {
        System.out.println("Package-private метод: " + packagePrivateField);
    }

    public void publicMethod() {
        System.out.println("Публичный метод может вызвать package-private");
        packagePrivateMethod();
    }
}

// Класс 2: в том же файле (тот же пакет)
class SamePackageTester {
    void testAccess() {
        PackagePrivateExample example = new PackagePrivateExample();
        System.out.println("Из того же пакета:");
        example.packagePrivateMethod(); // Доступно
        System.out.println("Поле: " + example.packagePrivateField); // Доступно
    }
}

// Главный класс
class PackagePrivateDemo {
    public static void main(String[] args) {
        PackagePrivateExample example = new PackagePrivateExample();
        example.publicMethod();

        SamePackageTester tester = new SamePackageTester();
        tester.testAccess();
    }
}

// 3. Protected доступ
// Базовый класс
class ProtectedBase {
    protected String protectedField = "Защищенное поле";

    protected void protectedMethod() {
        System.out.println("Protected метод: " + protectedField);
    }

    public void publicMethod() {
        System.out.println("Публичный метод вызывает protected:");
        protectedMethod();
    }
}

// Подкласс в том же файле
class Subclass extends ProtectedBase {
    void testProtected() {
        System.out.println("\nИз подкласса:");
        protectedMethod(); // Наследуется и доступно
        System.out.println("Поле: " + protectedField); // Доступно
    }
}

// Главный класс
class ProtectedDemo {
    public static void main(String[] args) {
        ProtectedBase base = new ProtectedBase();
        System.out.println("Из того же пакета:");
        base.protectedMethod(); // Доступно (тот же пакет)

        Subclass sub = new Subclass();
        sub.testProtected();
    }
}

// 4. Public доступ
// Класс с public элементами
class PublicExample {
    public String publicField = "Публичное поле";

    public void publicMethod() {
        System.out.println("Публичный метод: " + publicField);
    }

    private void privateHelper() {
        System.out.println("Приватный помощник");
    }

    void packagePrivateMethod() {
        System.out.println("Package-private метод");
    }
}

// Главный класс
class PublicDemo {
    public static void main(String[] args) {
        PublicExample example = new PublicExample();

        // Public доступ - доступен отовсюду
        example.publicMethod();
        System.out.println("Поле: " + example.publicField);

        // Из того же пакета доступны также package-private методы
        example.packagePrivateMethod();

        // Private недоступен
        // example.privateHelper(); // Ошибка!
    }
}