package shop;

public class Shop {
    private String name;
    private CashRegister[] registers;                  // КОМПОЗИЦИЯ
    private Product[] products = new Product[10];      // АГРЕГАЦИЯ
    private int productCount = 0;

    public Shop(String name, int registersCount) {
        this.name = name;
        // КОМПОЗИЦИЯ: кассы создаются ВНУТРИ магазина (new здесь, а не снаружи)
        registers = new CashRegister[registersCount];
        for (int i = 0; i < registersCount; i++) {
            registers[i] = new CashRegister(i + 1);
        }
    }

    // АГРЕГАЦИЯ: товар создан снаружи и только передаётся в магазин
    public void addProduct(Product p) {
        products[productCount] = p;
        productCount++;
    }

    public void print() {
        System.out.println("Магазин \"" + name + "\"");
        if (registers != null) {
            System.out.println("  Касс: " + registers.length);
        }
        for (int i = 0; i < productCount; i++) {
            System.out.println("  - " + products[i].getName()
                    + ", " + products[i].getPrice() + " руб.");
        }
    }

    // Закрытие: кассы уничтожаются вместе с магазином,
    // а товары магазин лишь "отпускает" (сами объекты остаются жить)
    public void close() {
        registers = null;
        for (int i = 0; i < productCount; i++) {
            products[i] = null;
        }
        productCount = 0;
        System.out.println("Магазин \"" + name + "\" закрыт");
    }
}
