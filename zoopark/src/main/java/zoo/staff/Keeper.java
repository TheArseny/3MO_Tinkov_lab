package zoo.staff;

import zoo.interfaces.Feedable;

// Смотритель кормит животных
public class Keeper extends Employee {

    public Keeper(String name) {
        super(name);
    }

    public void work() {
        System.out.println("Смотритель " + getName() + " обходит вольеры");
    }

    // Кормить можно любого, кто реализует интерфейс Feedable
    public void feed(Feedable who, String food) {
        who.eat(food);
    }
}
