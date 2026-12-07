class Vehicle {

    String type;

    // Static block
    static {
        System.out.println("1. Vehicle static block");
    }

    // Instance block
    {
        System.out.println("3. Vehicle instance block");
    }

    // Constructor
    Vehicle(String type) {
        this.type = type;

        System.out.println("4. Vehicle constructor");

        describe();
    }

    void describe() {
        System.out.println("Vehicle type: " + type);
    }
}

class Car extends Vehicle {

    int wheels = 4;

    // Static block
    static {
        System.out.println("2. Car static block");
    }

    // Instance block
    {
        System.out.println("5. Car instance block");
    }

    // No-argument constructor
    Car() {
        this(4);
        System.out.println("Car no-arg constructor");
    }

    // Parameterized constructor
    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;

        System.out.println("Car parameterized constructor");
    }

    // Overridden method
    @Override
    void describe() {
        System.out.println("Car wheels: " + wheels);
    }
}

public class InitializationOrderTracer {

    public static void main(String[] args) {

        System.out.println("First object:");

        Car c1 = new Car();

        System.out.println("\nSecond object:");

        Car c2 = new Car();
    }
}
