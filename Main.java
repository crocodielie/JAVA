class Animal {}
class Dog extends Animal {}

void main() {
    //5.1
    // 1 =, +=, -=, *=, /=, %=
    int a_1 = 10;     // =
    a_1 += 5;         // 15
    a_1 -= 3;         // 12
    a_1 *= 2;         // 24
    a_1 /= 4;         // 6
    a_1 %= 4;         // 2

    String s_1 = "Hello";
    s_1 += " World";  // "Hello World"

    // 2 ?: (тернарный)
    int age = 20;
    String status = age >= 18 ? "Adult" : "Child";  // "Adult"

    // 3 || (логическое ИЛИ)
    boolean x_3 = true, y_3 = false;
    System.out.println(x_3 || y_3);  // true

    // 4 && (логическое И)
    boolean x_4 = true, y_4 = false;
    System.out.println(x_4 && y_4);  // false

    // 5 | (побитовое ИЛИ)
    int a_5 = 5;  // 0101
    int b_5 = 3;  // 0011
    System.out.println(a_5 | b_5);  // 7 (0111)

    // 6 ^ (побитовое исключающее ИЛИ)
    int a_6 = 5;  // 0101
    int b_6 = 3;  // 0011
    System.out.println(a_6 ^ b_6);  // 6 (0110)

    // 7 & (побитовое И)
    int a_7 = 5;  // 0101
    int b_7 = 3;  // 0011
    System.out.println(a_7 & b_7);  // 1 (0001)

    // 8 == (равенство)
    int a_8 = 5, b_8 = 5;
    System.out.println(a_8 == b_8);  // true
    String s1 = "Hi", s2 = new String("Hi");
    System.out.println(s1 == s2);  // false (разные объекты)

    // 9 >, >=, <, <=
    int x_9 = 10, y_9  = 20;
    System.out.println(x_9 > y_9);   // false
    System.out.println(x_9 >= 10); // true
    System.out.println(x_9 < y_9);   // true
    System.out.println(x_9 <= 10); // true

    // 10 >>, >>>, <<
    int n = 8;  // 1000
    System.out.println(n >> 1);   // 4 (0100)
    System.out.println(n >>> 1);  // 4 (0100) — для положительных то же самое
    System.out.println(n << 1);   // 16 (10000)

    int neg = -8;
    System.out.println(neg >> 1);   // -4 (знаковый сдвиг)
    System.out.println(neg >>> 1);  // 2147483644 (беззнаковый сдвиг)

    // 11 +, -
    int a_11 = 10 + 5;   // 15
    int b_11 = 10 - 5;   // 5
    String s = "Hello" + " World";  // "Hello World"

    // 12 *, /, %
    int a_12 = 10 * 3;   // 30
    int b_12 = 10 / 3;   // 3
    int c_12 = 10 % 3;   // 1

    // 13 ++, --, ~, !
    // Инкремент/декремент
    int i = 5;
    System.out.println(++i);  // 6 (префикс)
    int j = 5;
    System.out.println(j++);  // 5 (постфикс)

    // Побитовая инверсия
    int a_13 = 5;  // 0101
    System.out.println(~a_13);   // -6 (инверсия всех битов)

    // Логическое отрицание
    boolean flag = true;
    System.out.println(!flag);  // false

    // 14 (), []
    int[] arr = new int[5];  // []
    arr[0] = 10;              // индексация
    int result = (2 + 3) * 4; // скобки меняют приоритет, result = 20


    // 5.2
    Animal dog = new Dog();
    System.out.println(dog instanceof Dog);     // true
    System.out.println(dog instanceof Animal);  // true
    System.out.println(dog instanceof Object);  // true

    String str = null;
    System.out.println(str instanceof String);  // false (null безопасно)
}

