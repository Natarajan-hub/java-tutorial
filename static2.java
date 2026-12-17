
class Employee {
    int id;
    String name;
    double salary;

    static int nextId = 1001;
    static int count = 0;

    Employee(String name, double salary) {
        this.id = nextId++;
        this.name = name;
        this.salary = salary;
        count++;
    }

    void display() {
        System.out.println(id + "  " + name + "  " + salary);
    }

    static void totalEmployees() {
        System.out.println("Total Employees: " + count);
    }
}

class Static2 {
    public static void main(String[] args) {
        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Bala", 30000);
        Employee e3 = new Employee("Kumar", 35000);
        Employee e4 = new Employee("Ravi", 40000);
        Employee e5 = new Employee("Natarajan", 45000);

        System.out.println("ID  Name  Salary");
        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        Employee.totalEmployees();
    }
}
