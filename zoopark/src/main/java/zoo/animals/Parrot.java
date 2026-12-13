package zoo.animals;

import zoo.interfaces.Flyable;

// Конкретный класс: наследует Animal и реализует интерфейс Flyable
public class Parrot extends Animal implements Flyable {

    public Parrot(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " (попугай): Кеша хороший!");
    }

    public void fly() {
        System.out.println(getName() + " летает");
    }
}
