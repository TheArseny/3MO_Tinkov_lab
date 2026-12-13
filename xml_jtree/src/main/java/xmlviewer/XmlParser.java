package xmlviewer;

import javax.swing.tree.DefaultMutableTreeNode;

// Простой парсер XML без атрибутов у тегов.
// Превращает текст в дерево узлов DefaultMutableTreeNode.
public class XmlParser {

    public static DefaultMutableTreeNode parse(String text) {
        // Некоторые редакторы добавляют в начало файла невидимый символ - убираем его
        text = text.replace("\uFEFF", "");

        // Служебный корень: внутри него будет лежать главный тег документа
        DefaultMutableTreeNode docRoot = new DefaultMutableTreeNode("Документ");
        // current - узел, внутри которого мы находимся прямо сейчас
        DefaultMutableTreeNode current = docRoot;

        int i = 0; // позиция в тексте
        while (i < text.length()) {

            if (text.charAt(i) == '<') {
                // Тег: ищем, где он заканчивается
                int end = text.indexOf('>', i);
                if (end == -1) {
                    throw new IllegalArgumentException("Не найден символ '>' в позиции " + i);
                }
                String tag = text.substring(i + 1, end).trim();

                if (tag.startsWith("?")) {
                    // строка <?xml ... ?> - пропускаем

                } else if (tag.startsWith("/")) {
                    // закрывающий тег </name>
                    String name = tag.substring(1).trim();
                    if (current == docRoot || !current.getUserObject().equals(name)) {
                        throw new IllegalArgumentException("Неверный закрывающий тег </" + name + ">");
                    }
                    // выходим на уровень выше
                    current = (DefaultMutableTreeNode) current.getParent();

                } else if (tag.endsWith("/")) {
                    // пустой тег <name/>
                    String name = tag.substring(0, tag.length() - 1).trim();
                    checkName(name);
                    current.add(new DefaultMutableTreeNode(name));

                } else {
                    // открывающий тег <name>
                    checkName(tag);
                    DefaultMutableTreeNode node = new DefaultMutableTreeNode(tag);
                    current.add(node);
                    current = node; // заходим внутрь нового тега
                }
                i = end + 1;

            } else {
                // Текст между тегами: до следующего '<'
                int next = text.indexOf('<', i);
                if (next == -1) {
                    next = text.length();
                }
                String content = text.substring(i, next).trim();
                if (content.length() > 0) {
                    if (current == docRoot) {
                        throw new IllegalArgumentException("Текст вне корневого тега: " + content);
                    }
                    current.add(new DefaultMutableTreeNode(content));
                }
                i = next;
            }
        }

        // Проверки в конце
        if (current != docRoot) {
            throw new IllegalArgumentException("Не закрыт тег <" + current.getUserObject() + ">");
        }
        if (docRoot.getChildCount() != 1) {
            throw new IllegalArgumentException("В документе должен быть ровно один корневой тег");
        }
        return docRoot;
    }

    // Имя тега не должно быть пустым и содержать пробелы (то есть атрибуты)
    private static void checkName(String name) {
        if (name.length() == 0 || name.contains(" ")) {
            throw new IllegalArgumentException("Неверный тег <" + name + ">: пустое имя или атрибуты (они не поддерживаются)");
        }
    }
}
