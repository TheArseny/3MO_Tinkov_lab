package zoo.staff;

import zoo.animals.Animal;

// Ветеринар лечит животных
public class Vet extends Employee {

    public Vet(String name) {
        super(name);
    }

    public void work() {
        System.out.println("Ветеринар " + getName() + " осматривает животных");
    }

    public void heal(Animal animal) {
        System.out.println(getName() + " лечит животное по имени " + animal.getName());
    }
}
