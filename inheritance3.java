
class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle default constructor");
        regNo = "Not Assigned";
        brand = "Unknown";
        rent = 0;
    }

    Vehicle(String r, String b, double rent) {
        System.out.println("Vehicle parameterized constructor");
        regNo = r;
        brand = b;
        this.rent = rent;
    }

    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor");
        regNo = v.regNo;
        brand = v.brand;
        rent = v.rent;
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car default constructor");
    }

    Car(String r, String b, double rent, int s, boolean a) {
        super(r, b, rent);
        System.out.println("Car parameterized constructor");
        seats = s;
        ac = a;
    }

    Car(Car c) {
        super(c);
        System.out.println("Car copy constructor");
        seats = c.seats;
        ac = c.ac;
    }

    double calculateRent(int days) {
        double total = rent * days;
        if (ac) {
            total += total * 0.10;
        }
        return total;
    }
}

class Inheritance3 {
    public static void main(String args[]) {
        Car c1 = new Car("TN01", "BMW", 2000, 5, true);
        Car c2 = new Car();
        Car c3 = new Car(c1);

        System.out.println("Total Rent: " + c1.calculateRent(3));
    }
}
