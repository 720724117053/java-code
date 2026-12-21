
abstract class Employee {
    final int empId;
    final String name;

    Employee(int empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: Rs." + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    double basicSalary;
    double allowance;

    TeachingStaff(int empId, String name,
                  double basicSalary, double allowance) {
        super(empId, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;
    double bonus;

    AdministrativeStaff(int empId, String name,
                        double basicSalary, double bonus) {
        super(empId, name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class UniversityManagement {
    public static void main(String[] args) {

        TeachingStaff t1 =
            new TeachingStaff(101, "Arun", 40000, 10000);

        AdministrativeStaff a1 =
            new AdministrativeStaff(102, "Priya", 30000, 5000);

        System.out.println("Teaching Staff Details:");
        t1.displayDetails();

        System.out.println("\nAdministrative Staff Details:");
        a1.displayDetails();
    }
}
