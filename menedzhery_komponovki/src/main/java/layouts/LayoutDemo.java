package layouts;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class LayoutDemo extends JFrame {

    public LayoutDemo() {
        super("Менеджеры компоновки");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);

        // 1. Менеджер окна: BorderLayout (делит окно на 5 областей)
        setLayout(new BorderLayout());

        // Кнопки в четырёх областях и надпись в центре
        add(new JButton("Север (NORTH)"), BorderLayout.NORTH);
        add(new JButton("Запад (WEST)"), BorderLayout.WEST);
        add(new JButton("Восток (EAST)"), BorderLayout.EAST);
        add(new JLabel("Центр (CENTER)", JLabel.CENTER), BorderLayout.CENTER);

        // 2. Менеджер панели: FlowLayout (элементы идут подряд слева направо)
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.add(new JButton("Кнопка 1"));
        panel.add(new JButton("Кнопка 2"));
        panel.add(new JButton("Кнопка 3"));

        // Панель целиком кладём в южную область окна
        add(panel, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        new LayoutDemo().setVisible(true);
    }
}
