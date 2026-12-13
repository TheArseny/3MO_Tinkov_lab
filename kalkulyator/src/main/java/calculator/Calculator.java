package calculator;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите выражение, например: 2 * 6.5");
        String line = sc.nextLine();

        // Разбиваем строку по пробелам: ["2", "*", "6.5"]
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            System.out.println("Ошибка: нужен формат \"число операция число\"");
            return;
        }

        try {
            double a = Double.parseDouble(parts[0]);
            String op = parts[1];
            double b = Double.parseDouble(parts[2]);
            double result;

            switch (op) {
                case "+":
                    result = a + b;
                    break;
                case "-":
                    result = a - b;
                    break;
                case "*":
                    result = a * b;
                    break;
                case "/":
                    if (b == 0) {
                        System.out.println("Ошибка: деление на ноль");
                        return;
                    }
                    result = a / b;
                    break;
                default:
                    System.out.println("Ошибка: неизвестная операция " + op);
                    return;
            }
            System.out.println("Результат: " + result);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: неверно записано число");
        }
    }
}
