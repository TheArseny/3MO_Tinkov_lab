package xmlviewer;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

public class XmlViewer extends JFrame {

    private JTree tree;

    public XmlViewer() {
        super("Просмотр XML");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 500);

        // Пока файл не открыт, в дереве одна надпись
        tree = new JTree(new DefaultMutableTreeNode("Откройте XML-файл (Файл -> Открыть)"));
        add(new JScrollPane(tree));

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Файл");
        JMenuItem openItem = new JMenuItem("Открыть XML...");
        fileMenu.add(openItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        openItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        BufferedReader br = null;
        try {
            // 1. Читаем весь файл в одну строку
            br = new BufferedReader(new FileReader(file));
            String text = "";
            String line;
            while ((line = br.readLine()) != null) {
                text = text + line + "\n";
            }

            // 2. Разбираем текст парсером - получаем дерево
            DefaultMutableTreeNode root = XmlParser.parse(text);

            // 3. Показываем дерево в JTree
            tree.setModel(new DefaultTreeModel(root));
            tree.setRootVisible(false);       // служебный корень не показываем
            tree.setShowsRootHandles(true);   // значки раскрытия у верхнего уровня
            for (int i = 0; i < tree.getRowCount(); i++) {
                tree.expandRow(i);            // раскрываем все ветки
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось прочитать файл:\n" + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка в XML:\n" + e.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        } finally {
            try { if (br != null) br.close(); } catch (IOException e) { }
        }
    }

    public static void main(String[] args) {
        new XmlViewer().setVisible(true);
    }
}
