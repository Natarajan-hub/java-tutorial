abstract class Employee {
    final int empId;
    String name;
    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    void display() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
    }
      abstract void calculateSalary();
}

class TeachingStaff extends Employee {
    double basicSalary;

    TeachingStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    void calculateSalary() {
        System.out.println("Salary: " + basicSalary);
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;

    AdministrativeStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    void calculateSalary() {
        System.out.println("Salary: " + basicSalary);
    }
}
class Main{
    public static void main(String[] args) {

        TeachingStaff t = new TeachingStaff(101, "Natarajan", 30000);

        AdministrativeStaff a = new AdministrativeStaff(102, "Arun", 25000);

        System.out.println("Teaching Staff Details");
        t.display();
        t.calculateSalary();

        System.out.println("Administrative Staff Details");
        a.display();
        a.calculateSalary();
    }
}