package compound;

import java.util.Locale;
import java.util.Scanner;

public class CompoundInterest {

    // Прямая задача: S * (1 + p/100)^n
    static double finalAmount(double start, double percent, int periods) {
        return start * Math.pow(1 + percent / 100, periods);
    }

    // Обратная задача: p = ((S2 / S1)^(1/n) - 1) * 100
    static double requiredPercent(double start, double end, int periods) {
        return (Math.pow(end / start, 1.0 / periods) - 1) * 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // дробные числа вводим через точку

        System.out.println("1 - вычислить итоговую сумму");
        System.out.println("2 - найти нужный процент");
        System.out.print("Выберите действие: ");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.print("Начальное число: ");
            double start = sc.nextDouble();
            System.out.print("Процент за период: ");
            double percent = sc.nextDouble();
            System.out.print("Количество периодов: ");
            int periods = sc.nextInt();

            if (periods < 0) {
                System.out.println("Ошибка: периодов не может быть меньше 0");
                return;
            }
            double result = finalAmount(start, percent, periods);
            System.out.printf("Результат: %.2f%n", result);

        } else if (choice == 2) {
            System.out.print("Начальное число (Число1): ");
            double start = sc.nextDouble();
            System.out.print("Конечное число (Число2): ");
            double end = sc.nextDouble();
            System.out.print("Количество периодов: ");
            int periods = sc.nextInt();

            if (start <= 0 || end <= 0 || periods <= 0) {
                System.out.println("Ошибка: числа и периоды должны быть больше 0");
                return;
            }
            double percent = requiredPercent(start, end, periods);
            System.out.printf("Нужный процент за период: %.4f%%%n", percent);

        } else {
            System.out.println("Ошибка: выберите 1 или 2");
        }
    }
}
