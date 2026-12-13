package calcgui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

// Окно калькулятора. Само окно обрабатывает нажатия кнопок (implements ActionListener)
public class CalculatorGUI extends JFrame implements ActionListener {

    private JTextField display;          // экран калькулятора
    private double first = 0;            // первое число
    private String operation = null;     // выбранная операция (+, -, *, /) или null
    private boolean startNew = true;     // true - следующая цифра начнёт новое число

    public CalculatorGUI() {
        super("Калькулятор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 400);

        // Экран: сверху (NORTH), только для чтения, текст справа
        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 28));
        add(display, BorderLayout.NORTH);

        // Кнопки 4x4: сетка GridLayout
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(4, 4, 5, 5));
        String[] names = {"7", "8", "9", "/",
                          "4", "5", "6", "*",
                          "1", "2", "3", "-",
                          "0", ".", "=", "+"};
        for (int i = 0; i < names.length; i++) {
            JButton button = new JButton(names[i]);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);   // все кнопки сообщают окну о нажатии
            buttonsPanel.add(button);
        }
        add(buttonsPanel, BorderLayout.CENTER);

        // Кнопка сброса внизу (SOUTH)
        JButton clearButton = new JButton("C");
        clearButton.setFont(new Font("Arial", Font.BOLD, 20));
        clearButton.addActionListener(this);
        add(clearButton, BorderLayout.SOUTH);
    }

    // Вызывается при нажатии любой кнопки
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand(); // текст нажатой кнопки

        if (cmd.equals("C")) {
            pressClear();
        } else if (cmd.equals("=")) {
            pressEquals();
        } else if (cmd.equals("+") || cmd.equals("-") || cmd.equals("*") || cmd.equals("/")) {
            pressOperator(cmd);
        } else if (cmd.equals(".")) {
            pressDot();
        } else {
            pressDigit(cmd);
        }
    }

    private void pressDigit(String digit) {
        if (startNew || display.getText().equals("0")) {
            display.setText(digit);                       // начинаем новое число
        } else {
            display.setText(display.getText() + digit);   // дописываем цифру
        }
        startNew = false;
    }

    private void pressDot() {
        if (startNew) {
            display.setText("0.");
            startNew = false;
        } else if (!display.getText().contains(".")) {    // вторую точку не ставим
            display.setText(display.getText() + ".");
        }
    }

    private void pressOperator(String op) {
        // Если уже было "2 + 3" и нажали ещё одну операцию - сначала считаем
        if (operation != null && !startNew) {
            calculate();
            if (operation == null) {
                return; // была ошибка (деление на 0)
            }
        }
        first = getNumber();
        operation = op;
        startNew = true;
    }

    private void pressEquals() {
        if (operation == null) {
            return;
        }
        calculate();
        operation = null;
        startNew = true;
    }

    private void pressClear() {
        display.setText("0");
        first = 0;
        operation = null;
        startNew = true;
    }

    // Выполняет вычисление: first (операция) число с экрана
    private void calculate() {
        double second = getNumber();
        double result = 0;

        if (operation.equals("+")) {
            result = first + second;
        } else if (operation.equals("-")) {
            result = first - second;
        } else if (operation.equals("*")) {
            result = first * second;
        } else if (operation.equals("/")) {
            if (second == 0) {
                display.setText("Деление на 0");
                operation = null;
                startNew = true;
                return;
            }
            result = first / second;
        }

        // Округляем, чтобы 0.1 + 0.2 было 0.3, а не 0.30000000000000004
        result = Math.round(result * 1e10) / 1e10;
        showNumber(result);
        first = result;
    }

    // Число с экрана (если там не число, например сообщение об ошибке, вернём 0)
    private double getNumber() {
        try {
            return Double.parseDouble(display.getText());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Показываем 5, а не 5.0
    private void showNumber(double value) {
        if (value == (long) value) {
            display.setText(String.valueOf((long) value));
        } else {
            display.setText(String.valueOf(value));
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI().setVisible(true);
    }
}
