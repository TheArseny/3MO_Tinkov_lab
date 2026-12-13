package editor;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TextEditor extends JFrame {

    private JTextArea textArea; // поле для текста

    public TextEditor() {
        super("Текстовый редактор");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);

        // Текстовое поле внутри прокрутки
        textArea = new JTextArea();
        add(new JScrollPane(textArea));

        // Меню: JMenuBar -> JMenu -> JMenuItem
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem openItem = new JMenuItem("Открыть...");
        JMenuItem saveItem = new JMenuItem("Сохранить...");

        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // Что делать при нажатии на пункты меню
        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });
        saveItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveFile();
            }
        });

        // Автозамена: после каждого нажатия пробела запускаем проверку в НОВОМ потоке
        textArea.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    new Thread(new SpellChecker(textArea), "SpellChecker").start();
                }
            }
        });
    }

    // ОТКРЫТИЕ: выбираем файл и показываем его текст в textArea
    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return; // нажали "Отмена"
        }

        File file = chooser.getSelectedFile();
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(file));
            textArea.setText("");               // очищаем поле
            String line;
            while ((line = br.readLine()) != null) {
                textArea.append(line + "\n");   // добавляем строку в конец
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось открыть файл:\n" + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) { }
        }
    }

    // СОХРАНЕНИЕ: выбираем файл и записываем в него текст из textArea
    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return; // нажали "Отмена"
        }

        File file = chooser.getSelectedFile();
        FileWriter fw = null;
        try {
            fw = new FileWriter(file);
            fw.write(textArea.getText());
            JOptionPane.showMessageDialog(this, "Файл сохранён");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось сохранить файл:\n" + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (fw != null) fw.close(); } catch (IOException e) { }
        }
    }

    public static void main(String[] args) {
        new TextEditor().setVisible(true);
    }
}
