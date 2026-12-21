
class Employee {
    int employeeId;
    String employeeName;

    // Protected method
    protected double calculateSalary() {
        return 0;
    }

    Employee(int id, String name) {
        employeeId = id;
        employeeName = name;
    }
}

// Derived class 1
class PermanentEmployee extends Employee {
    double basicSalary;

    PermanentEmployee(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    // Overriding the parent class method
    @Override
    protected double calculateSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;

        return basicSalary + hra + da;
    }
}

// Derived class 2
class ContractEmployee extends Employee {
    int workingDays;
    double dailyWage;

    ContractEmployee(int id, String name,
                     int days, double wage) {
        super(id, name);
        workingDays = days;
        dailyWage = wage;
    }

    @Override
    protected double calculateSalary() {
        return workingDays * dailyWage;
    }
}

// Derived class 3
class Intern extends Employee {

    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Parent class reference
        Employee emp;

        // Permanent Employee
        emp = new PermanentEmployee(101, "Arun", 30000);
        System.out.println("Permanent Employee");
        System.out.println("ID: " + emp.employeeId);
        System.out.println("Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());

        System.out.println();

        // Contract Employee
        emp = new ContractEmployee(102, "Kumar", 20, 1000);
        System.out.println("Contract Employee");
        System.out.println("ID: " + emp.employeeId);
        System.out.println("Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());

        System.out.println();

        // Intern
        emp = new Intern(103, "Priya");
        System.out.println("Intern");
        System.out.println("ID: " + emp.employeeId);
        System.out.println("Name: " + emp.employeeName);
        System.out.println("Salary: Rs." + emp.calculateSalary());
    }
}
