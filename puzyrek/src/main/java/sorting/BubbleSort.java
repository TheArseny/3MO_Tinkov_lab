package sorting;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {

    // Сортировка пузырьком по возрастанию
    static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Меняем местами через временную переменную
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
            System.out.println("После прохода " + (i + 1) + ": " + Arrays.toString(arr));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Сколько чисел будет в массиве? ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Ошибка: количество должно быть больше 0");
            return;
        }

        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Введите число " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        System.out.println("Исходный массив: " + Arrays.toString(numbers));
        bubbleSort(numbers);
        System.out.println("Отсортированный массив: " + Arrays.toString(numbers));
    }
}
