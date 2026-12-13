package zoo.animals;

import zoo.interfaces.Feedable;

// Абстрактный класс: "просто животное" создать нельзя
public abstract class Animal implements Feedable {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Общее для всех животных поведение
    public void eat(String food) {
        System.out.println(name + " ест " + food);
    }

    // У каждого животного свой звук - реализуют наследники
    public abstract void makeSound();
}
