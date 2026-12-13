package zoo;

import zoo.animals.Animal;
import zoo.animals.Elephant;
import zoo.animals.Lion;
import zoo.animals.Parrot;
import zoo.interfaces.Flyable;
import zoo.staff.Employee;
import zoo.staff.Keeper;
import zoo.staff.Vet;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = {new Lion("Симба"), new Elephant("Дамбо"), new Parrot("Кеша")};

        Keeper keeper = new Keeper("Иван");
        Vet vet = new Vet("Анна");
        Employee[] staff = {keeper, vet};

        System.out.println("--- Сотрудники приходят на работу ---");
        for (int i = 0; i < staff.length; i++) {
            staff[i].work();                       // полиморфизм
        }

        System.out.println("--- Животные ---");
        for (int i = 0; i < animals.length; i++) {
            animals[i].makeSound();                // полиморфизм
            if (animals[i] instanceof Flyable) {   // проверка по интерфейсу
                ((Flyable) animals[i]).fly();
            }
        }

        System.out.println("--- Кормление и лечение ---");
        for (int i = 0; i < animals.length; i++) {
            keeper.feed(animals[i], "обед");
        }
        vet.heal(animals[0]);
    }
}
