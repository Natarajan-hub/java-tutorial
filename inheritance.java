
class person {
    void display() {
        System.out.println("Natarajan");
    }
}

class student extends person {
    void display() {
        System.out.println("Student name is Natarajan");
    }
}

class Inheritance {
    public static void main(String args[]) {
        student s = new student();
        s.display();
    }
}
