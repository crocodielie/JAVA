import java.util.ArrayList;
import java.util.List;
// @Override - Переопределение метода
class Parent {
    void show() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override  // Показывает, что переопределяем метод родителя
    void show() {
        System.out.println("Child");
    }
}

class Override_example {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();  // Выведет "Child"
    }
}

// @Deprecated - Устаревший метод
class Phone {
    // Старый метод - не используйте его
    @Deprecated
    void callWithButton() {
        System.out.println("Набираю номер...");
    }

    // Новый метод - используйте этот
    void callWithTouch() {
        System.out.println("Тапаю по экрану...");
    }
}

class Deprecated_example {
    public static void main(String[] args) {
        Phone p = new Phone();
        p.callWithButton();  // ⚠️ Будет предупреждение при компиляции
        p.callWithTouch();   // ✅ Правильный способ
    }
}

// @SuppressWarnings - Игнорирование предупреждений
class SuppressWarnings_example {
    @SuppressWarnings("unchecked")  // Игнорируем предупреждение
    public static void main(String[] args) {
        // Создаем список без указания типа (опасно!)
        List list = new ArrayList();
        list.add("Hello");
        list.add("World");

        // Без @SuppressWarnings было бы предупреждение
        System.out.println(list);
    }
}

/**
 * @Override:
 * Указывает, что метод переопределяет метод суперкласса или интерфейса
 * Помогает избежать ошибок — компилятор проверяет, действительно ли метод существует в родительском классе
 * Улучшает читаемость кода — явно показывает намерение программиста
 *
 * @Deprecated:
 * Помечает метод, класс или поле как устаревшее (deprecated)
 * Предупреждает разработчиков, что элемент будет удалён в будущих версиях
 * Рекомендует использовать альтернативу
 * Компилятор выдаёт предупреждение при использовании
 *
 * @SuppressWarnings:
 * Отключает предупреждения компилятора для конкретного элемента
 * Используется, когда разработчик осознаёт потенциальную проблему, но хочет её игнорировать
 * Нельзя использовать бездумно — может скрыть реальные ошибки
 */