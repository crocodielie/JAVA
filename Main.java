import java.util.Arrays;
//10.1
void main() {
    int[] a1 = {1, 2, 3, 4, 5};
    int[] a2 = {6, 7, 8, 9, 10};
    a1 = a2;
    a1[0] = 100;
    System.out.println(a2[0]); // Выведет 100
}

//10.2
class ArraysExample {
    public static void main(String[] args) {
        // 1. toString(...) — преобразует массив в строку
        int[] arr = {5, 3, 9, 1, 7};
        System.out.println("1. toString: " + Arrays.toString(arr));

        // 2. binarySearch(...) — бинарный поиск (массив должен быть отсортирован)
        int[] sortedArr = {1, 3, 5, 7, 9};
        int index = Arrays.binarySearch(sortedArr, 5);
        System.out.println("2. binarySearch (ищем 5): индекс = " + index);

        // 3. equals(...) — сравнение двух массивов
        int[] arr1 = {1, 2, 3};
        int[] arr2 = {1, 2, 3};
        int[] arr3 = {1, 2, 4};
        System.out.println("3.1 equals (arr1 и arr2): " + Arrays.equals(arr1, arr2));
        System.out.println("3.2 equals (arr1 и arr3): " + Arrays.equals(arr1, arr3));

        // 4. compare(...) — лексикографическое сравнение массивов (Java 9+)
        // Возвращает: 0 если равны, <0 если первый меньше, >0 если первый больше
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        int[] c = {1, 2, 4};
        System.out.println("4.1 compare (a и b): " + Arrays.compare(a, b));
        System.out.println("4.2 compare (a и c): " + Arrays.compare(a, c));
        System.out.println("4.3 compare (c и a): " + Arrays.compare(c, a));

        // 5. sort(...) — сортировка массива
        int[] unsorted = {9, 5, 7, 1, 3};
        System.out.println("5.1 До sort: " + Arrays.toString(unsorted));
        Arrays.sort(unsorted);
        System.out.println("5.2 После sort: " + Arrays.toString(unsorted));
    }
}