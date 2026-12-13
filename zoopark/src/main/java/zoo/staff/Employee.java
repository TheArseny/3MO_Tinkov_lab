package zoo.staff;

// Абстрактный класс: сотрудник зоопарка
public abstract class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // У каждого сотрудника своя работа
    public abstract void work();
}
