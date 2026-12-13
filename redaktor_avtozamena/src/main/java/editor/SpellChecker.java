package editor;

import javax.swing.JTextArea;

// Проверка орфографии. Работает в отдельном потоке (implements Runnable)
public class SpellChecker implements Runnable {

    private JTextArea textArea;

    // Словарь: wrong[i] нужно заменить на right[i]
    private String[] wrong = {"првиет", "привте", "спосибо", "пожалуста", "тчо", "кагда",
                               "Првиет", "Привте", "Спосибо", "Пожалуста", "Тчо", "Кагда"};
    private String[] right = {"привет", "привет", "спасибо", "пожалуйста", "что", "когда",
                              "Привет", "Привет", "Спасибо", "Пожалуйста", "Что", "Когда"};

    public SpellChecker(JTextArea textArea) {
        this.textArea = textArea;
    }

    // Этот метод выполняется в новом потоке
    public void run() {
        // Для каждого слова из словаря...
        for (int k = 0; k < wrong.length; k++) {
            // ...ищем его в тексте (позиция -1 означает "не найдено")
            int pos = textArea.getText().indexOf(wrong[k]);
            while (pos != -1) {
                // заменяем найденное слово на правильное
                textArea.replaceRange(right[k], pos, pos + wrong[k].length());
                // ищем это слово дальше, вдруг оно встречается ещё раз
                pos = textArea.getText().indexOf(wrong[k]);
            }
        }
    }
}
