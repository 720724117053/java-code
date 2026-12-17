
class Employee {

    int employeeId;
    String name;
    double salary;

    // Static variable
    static int idCounter = 1001;
    static int employeeCount = 0;

    // Constructor
    Employee(String name, double salary) {

        this.employeeId = idCounter++;
        this.name = name;
        this.salary = salary;

        employeeCount++;
    }

    // Display employee details
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }

    // Static method
    static void displayCount() {
        System.out.println("Total Employees: " + employeeCount);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee("Arun", 25000);
        Employee e2 = new Employee("Priya", 30000);
        Employee e3 = new Employee("Kumar", 28000);
        Employee e4 = new Employee("Divya", 35000);
        Employee e5 = new Employee("Ravi", 40000);

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();

        // Calling static method using class name
        Employee.displayCount();
    }
}
