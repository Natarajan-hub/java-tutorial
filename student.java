
class Student {
    int studentId;
    String name;

    static int totalStudents = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;

        totalStudents++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Total Registered Students: " + totalStudents);
    }
}

 public class Student{
    public static void main(String args[]) {

        Student s1 = new Student(101, "Natarajan");
        Student s2 = new Student(102, "Arun");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Rahul");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayTotal();
    }
}
