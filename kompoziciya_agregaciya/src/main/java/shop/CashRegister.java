package shop;

// Касса не существует без магазина: её создаёт только магазин
public class CashRegister {
    private int number;

    public CashRegister(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }
}
