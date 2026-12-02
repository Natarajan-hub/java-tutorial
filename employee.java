
class Employee {

    private int empId = 101;
    String empName = "Natraj";
    public int salary = 45678;

    private void displayId() {
        System.out.println("Employee ID: " + empId);
    }

    void displayName() {
        System.out.println("Employee Name: " + empName);
    }

    public void displaySalary() {
        System.out.println("Employee Salary: " + salary);
    }

    public static void main(String[] args) {

        Employee obj = new Employee();

        obj.displayId();
        obj.displayName();
        obj.displaySalary();
    }
}
