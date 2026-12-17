


class Vehicle {
    String registrationNumber;
    String brand;
    double rentPerDay;

    // Constructor 1: Fully specified vehicle
    Vehicle(String registrationNumber, String brand, double rentPerDay) {
        System.out.println("Vehicle parameterized constructor");

        this.registrationNumber = registrationNumber;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
    }

    // Constructor 2: Placeholder vehicle
    Vehicle() {
        System.out.println("Vehicle default constructor");

        registrationNumber = "Not Assigned";
        brand = "Not Available";
        rentPerDay = 0;
    }

    // Constructor 3: Copy constructor
    Vehicle(Vehicle v) {
        System.out.println("Vehicle copy constructor");

        registrationNumber = v.registrationNumber;
        brand = v.brand;
        rentPerDay = v.rentPerDay;
    }

    void display() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Per Day: " + rentPerDay);
    }
}

class Car extends Vehicle {
    int seats;
    boolean AC;

    // Constructor 1: Fully specified car
    Car(String regNo, String brand, double rent, int seats, boolean AC) {
        super(regNo, brand, rent);

        System.out.println("Car parameterized constructor");

        this.seats = seats;
        this.AC = AC;
    }

    // Constructor 2: Placeholder car
    Car() {
        super();

        System.out.println("Car default constructor");

        seats = 0;
        AC = false;
    }

    // Constructor 3: Copy constructor
    Car(Car c) {
        super(c);

        System.out.println("Car copy constructor");

        seats = c.seats;
        AC = c.AC;
    }

    // Calculate rent
    double calculateRent(int days) {
        double total = rentPerDay * days;

        if (AC) {
            total = total + (total * 10 / 100);
        }

        return total;
    }

    void displayCar() {
        super.display();
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + AC);
    }
}

public class Main {
    public static void main(String[] args) {

        // Fully specified vehicle
        System.out.println("\n1. Fully Specified Car");
        Car c1 = new Car("TN01AB1234", "Toyota", 2000, 5, true);

        c1.displayCar();
        System.out.println("Rent for 3 days: " + c1.calculateRent(3));

        // Placeholder vehicle
        System.out.println("\n2. Placeholder Car");
        Car c2 = new Car();

        c2.displayCar();

        // Clone existing vehicle for another branch
        System.out.println("\n3. Copy of Existing Car");
        Car c3 = new Car(c1);

        c3.displayCar();
        System.out.println("Rent for 2 days: " + c3.calculateRent(2));
    }
}
