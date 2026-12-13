package zoo.animals;

// Конкретный класс
public class Elephant extends Animal {

    public Elephant(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " (слон): Тууу!");
    }
}
