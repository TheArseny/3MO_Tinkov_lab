package compress;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Compressor {

    // Формат сжатого файла - две строки на каждую группу одинаковых строк:
    //   1-я строка: сколько дублей удалено (0, 1, 2 ...)
    //   2-я строка: сам текст
    // Пример: "a","a","a","b"  ->  2, a, 0, b

    // СЖАТИЕ: убираем подряд идущие одинаковые строки
    static void compress(String inName, String outName) {
        BufferedReader br = null;
        PrintWriter pw = null;
        try {
            br = new BufferedReader(new FileReader(inName));
            pw = new PrintWriter(new FileWriter(outName));

            int removed = 0;                 // всего удалено дублей
            String prev = br.readLine();     // предыдущая строка

            if (prev != null) {
                int duplicates = 0;          // дублей у текущей строки
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.equals(prev)) {
                        duplicates++;        // такая же строка - пропускаем
                        removed++;
                    } else {
                        // строка изменилась: записываем предыдущую
                        pw.println(duplicates);
                        pw.println(prev);
                        prev = line;
                        duplicates = 0;
                    }
                }
                // записываем последнюю строку
                pw.println(duplicates);
                pw.println(prev);
            }
            System.out.println("Готово. Удалено дублирующихся строк: " + removed);

        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлом: " + e.getMessage());
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) { }
            if (pw != null) pw.close();
        }
    }

    // ВОССТАНОВЛЕНИЕ: каждую строку записываем (дубли + 1) раз
    static void decompress(String inName, String outName) {
        BufferedReader br = null;
        PrintWriter pw = null;
        try {
            br = new BufferedReader(new FileReader(inName));
            pw = new PrintWriter(new FileWriter(outName));

            int restored = 0;                // сколько строк восстановлено
            String countLine;
            while ((countLine = br.readLine()) != null) {
                String text = br.readLine();
                if (text == null) {
                    throw new IOException("файл повреждён (нет строки с текстом)");
                }
                int duplicates = Integer.parseInt(countLine.trim());
                for (int i = 0; i <= duplicates; i++) {
                    pw.println(text);
                }
                restored += duplicates;
            }
            System.out.println("Готово. Восстановлено дублирующихся строк: " + restored);

        } catch (NumberFormatException e) {
            System.out.println("Ошибка: это не сжатый файл (ожидалось число)");
        } catch (IOException e) {
            System.out.println("Ошибка при работе с файлом: " + e.getMessage());
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) { }
            if (pw != null) pw.close();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1 - сжать файл");
        System.out.println("2 - восстановить файл");
        System.out.print("Выберите действие: ");
        String choice = sc.nextLine().trim();

        if (!choice.equals("1") && !choice.equals("2")) {
            System.out.println("Ошибка: выберите 1 или 2");
            return;
        }

        System.out.print("Имя исходного файла: ");
        String inName = sc.nextLine().trim();
        System.out.print("Имя файла назначения: ");
        String outName = sc.nextLine().trim();

        if (choice.equals("1")) {
            compress(inName, outName);
        } else {
            decompress(inName, outName);
        }
    }
}
