
class Student {

    int studentId;
    String name;

    static int count = 0;

    Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;

        count++;
    }

    void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("-------------------");
    }

    static void displayCount() {
        System.out.println("Total Registrations: " + count);
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Kumar");
        Student s4 = new Student(104, "Divya");

        s1.display();
        s2.display();
        s3.display();
        s4.display();

        Student.displayCount();
    }
}
