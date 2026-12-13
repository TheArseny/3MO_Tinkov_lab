package shop;

public class Main {
    public static void main(String[] args) {
        // Товары создаются независимо от какого-либо магазина
        Product milk = new Product("Молоко", 90.0);
        Product bread = new Product("Хлеб", 45.0);

        Shop shop1 = new Shop("Продукты", 2); // кассы появились вместе с магазином
        shop1.addProduct(milk);
        shop1.addProduct(bread);
        shop1.print();

        shop1.close(); // касс больше нет

        // Товары живы: их можно продавать в другом магазине
        Shop shop2 = new Shop("Универсам", 1);
        shop2.addProduct(milk);
        shop2.print();
        System.out.println(bread.getName() + " по-прежнему существует");
    }
}
