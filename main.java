class Employee {
    int id;
    String name;
    double salary;

    Employee() {}

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

class Manager extends Employee {
    double bonus;
    int teamSize;

    Manager() {}

    Manager(int id, String name, double salary, double bonus, int teamSize) {
        super(id, name, salary);
        this.bonus = bonus;
        this.teamSize = teamSize;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + salary);
        System.out.println("Bonus: " + bonus + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + (salary + salary * bonus / 100));
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Natarajan", 30000, 10, 5);
        Manager m2 = new Manager();
        m1.display();
        m2.display();
    }
}
