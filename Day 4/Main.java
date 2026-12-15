
class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
    }

    Employee(int id, String name, double basicSalary) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
    }

    Manager(int id, String name, double salary,
            double bonus, int team) {
        super(id, name, salary);
        bonusPercentage = bonus;
        teamSize = team;
    }

    void calculateSalary() {
        double total = basicSalary +
                (basicSalary * bonusPercentage / 100);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Bonus: " +
                (basicSalary * bonusPercentage / 100));
        System.out.println("Total Salary: " + total);
    }

    void setDetails(int id, String name, double salary,
                    double bonus, int team) {
        this.id = id;
        this.name = name;
        basicSalary = salary;
        bonusPercentage = bonus;
        teamSize = team;
    }

    void display() {
        super.display();
        System.out.println("Bonus Percentage: " + bonusPercentage);
        calculateSalary();
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Arun", 50000, 10, 5);

        System.out.println("Manager 1:");
        m1.display();

        Manager m2 = new Manager();

        m2.setDetails(102, "Kumar", 40000, 15, 8);

        System.out.println("\nManager 2:");
        m2.display();
    }
}
