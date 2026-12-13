package zoo.animals;

// Конкретный класс
public class Lion extends Animal {

    public Lion(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println(getName() + " (лев): Рр-р-р!");
    }
}
