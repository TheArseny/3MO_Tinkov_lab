package leapyear;

import java.util.Scanner;

public class LeapYear {

    // Проверка года. Если год неверный - ВЫБРАСЫВАЕМ исключение
    static boolean isLeap(int year) {
        if (year <= 0) {
            throw new IllegalArgumentException("год должен быть больше 0");
        }
        // Високосный: делится на 4, но не на 100, либо делится на 400
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите год: ");
        String text = sc.nextLine();

        try {
            // Если в text не число (например, "abc"), здесь будет NumberFormatException
            int year = Integer.parseInt(text.trim());

            // Если год <= 0, isLeap выбросит IllegalArgumentException
            if (isLeap(year)) {
                System.out.println(year + " - високосный год");
            } else {
                System.out.println(year + " - не високосный год");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: \"" + text + "\" - это не целое число");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
