//19.1
class PlanetExample {

    // Перечисление планет с инициализацией
    enum Planet {
        // Инициализируем константы с параметрами
        MERCURY("Меркурий", 0.33, 4879),
        VENUS("Венера", 4.87, 12104),
        EARTH("Земля", 5.97, 12756),
        MARS("Марс", 0.642, 6792),
        JUPITER("Юпитер", 1898, 142984),
        SATURN("Сатурн", 568, 120536),
        URANUS("Уран", 86.8, 51118),
        NEPTUNE("Нептун", 102, 49528);

        // Поля перечисления
        private final String russianName;
        private final double mass; // в 10^24 кг
        private final int diameter; // в км

        // Конструктор перечисления (private по умолчанию)
        Planet(String russianName, double mass, int diameter) {
            this.russianName = russianName;
            this.mass = mass;
            this.diameter = diameter;
        }

        // Геттеры
        public String getRussianName() {
            return russianName;
        }

        public double getMass() {
            return mass;
        }

        public int getDiameter() {
            return diameter;
        }

        // Метод для расчета площади поверхности
        public double getSurfaceArea() {
            double radius = diameter / 2.0;
            return 4 * Math.PI * radius * radius;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Планеты Солнечной системы ===\n");

        // Использование инициализированных значений
        for (Planet planet : Planet.values()) {
            System.out.println(planet + " (" + planet.getRussianName() + "):");
            System.out.println("  Масса: " + planet.getMass() + " × 10²⁴ кг");
            System.out.println("  Диаметр: " + planet.getDiameter() + " км");
            System.out.println("  Площадь поверхности: " +
                    String.format("%.2e", planet.getSurfaceArea()) + " км²");
            System.out.println();
        }

        // Пример использования
        Planet myPlanet = Planet.EARTH;
        System.out.println("Моя планета: " + myPlanet.getRussianName());
        System.out.println("Масса Земли: " + myPlanet.getMass() + " × 10²⁴ кг");

        // Сравнение планет
        System.out.println("\nСравнение с Марсом:");
        System.out.println("Земля больше Марса в " +
                (Planet.EARTH.getDiameter() / (double)Planet.MARS.getDiameter()) +
                " раз");
    }
}

//19.2
class TrafficLightExample {

    // Перечисление светофора
    enum TrafficLight {
        RED("Стой", 30, "🔴"),
        RED_YELLOW("Приготовьтесь", 3, "🔴🟡"),
        GREEN("Идите", 25, "🟢"),
        YELLOW("Внимание", 5, "🟡");

        // Поля
        private final String message;
        private final int duration;
        private final String emoji;

        // Конструктор
        TrafficLight(String message, int duration, String emoji) {
            this.message = message;
            this.duration = duration;
            this.emoji = emoji;
        }

        // Геттеры
        public String getMessage() {
            return message;
        }

        public int getDuration() {
            return duration;
        }

        public String getEmoji() {
            return emoji;
        }

        // Метод для получения следующего светофора
        public TrafficLight getNext() {
            switch (this) {
                case RED:
                    return RED_YELLOW;
                case RED_YELLOW:
                    return GREEN;
                case GREEN:
                    return YELLOW;
                case YELLOW:
                    return RED;
                default:
                    return RED; // по умолчанию
            }
        }

        // Метод для получения предыдущего светофора
        public TrafficLight getPrevious() {
            switch (this) {
                case RED:
                    return YELLOW;
                case RED_YELLOW:
                    return RED;
                case GREEN:
                    return RED_YELLOW;
                case YELLOW:
                    return GREEN;
                default:
                    return RED;
            }
        }

        // Метод для получения следующего действия
        public String getNextAction() {
            switch (this) {
                case RED:
                    return "Приготовьтесь к движению";
                case RED_YELLOW:
                    return "Начинайте движение";
                case GREEN:
                    return "Заканчивайте переход";
                case YELLOW:
                    return "Остановитесь";
                default:
                    return "Неизвестно";
            }
        }

        // Метод для симуляции
        public void simulate() {
            System.out.println("\n" + emoji + " " + message + "!");
            System.out.println("Время: " + duration + " секунд");
            System.out.println("Следующее действие: " + getNextAction());
            System.out.println("Следующий сигнал: " + getNext().getMessage());

            try {
                // Имитация ожидания
                Thread.sleep(duration * 100L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Симулятор светофора ===\n");

        // 1. Использование перечисления
        TrafficLight current = TrafficLight.RED;

        System.out.println("Текущий сигнал: " + current.getEmoji() + " " + current.getMessage());
        System.out.println("Следующее действие: " + current.getNextAction());
        System.out.println("Следующий сигнал: " + current.getNext().getMessage());

        // 2. Симуляция полного цикла
        System.out.println("\n=== Полный цикл светофора ===");
        TrafficLight light = TrafficLight.RED;

        for (int i = 0; i < 8; i++) {
            light.simulate();
            light = light.getNext();
        }

        // 3. Перебор всех значений
        System.out.println("\n=== Все сигналы светофора ===");
        for (TrafficLight tl : TrafficLight.values()) {
            System.out.println(tl.name() + ": " + tl.getEmoji() + " " +
                    tl.getMessage() + " (" + tl.getDuration() + " сек)");
            System.out.println("  Следующий: " + tl.getNext().name());
            System.out.println("  Предыдущий: " + tl.getPrevious().name());
        }

        // 4. Пример использования
        System.out.println("\n=== Пример переходов ===");
        TrafficLight start = TrafficLight.GREEN;
        System.out.println("Начало: " + start.getMessage());
        System.out.println("1 шаг: " + start.getNext().getMessage());
        System.out.println("2 шага: " + start.getNext().getNext().getMessage());
        System.out.println("3 шага: " + start.getNext().getNext().getNext().getMessage());
        System.out.println("4 шага (полный круг): " +
                start.getNext().getNext().getNext().getNext().getMessage());
    }
}