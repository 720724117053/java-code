
import java.util.Scanner;

class TemperatureGradeProcessor {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight for Subject 1: ");
        double w1 = sc.nextDouble();

        System.out.print("Enter weight for Subject 2: ");
        double w2 = sc.nextDouble();

        System.out.print("Enter weight for Subject 3: ");
        double w3 = sc.nextDouble();

        for (int i = 1; i <= 4; i++) {

            System.out.println("\nStudent " + i);

            System.out.print("Enter mark 1: ");
            int m1 = sc.nextInt();

            System.out.print("Enter mark 2: ");
            int m2 = sc.nextInt();

            System.out.print("Enter mark 3: ");
            int m3 = sc.nextInt();

            double average =
                    (m1 * w1 + m2 * w2 + m3 * w3)
                    / (w1 + w2 + w3);

            String grade =
                    average >= 90 ? "A" :
                    average >= 75 ? "B" :
                    average >= 60 ? "C" : "F";
            int count = (m1 >= 35 ? 1 : 0)
                      + (m2 >= 35 ? 1 : 0)
                      + (m3 >= 35 ? 1 : 0);

            50
            boolean pass = average >= 40 &&
                           (m1 >= 35 && m2 >= 35 ||
                            m2 >= 35 && m3 >= 35 ||
                            m1 >= 35 && m3 >= 35);

            System.out.println("Weighted Average: " + average);
            System.out.println("Grade: " + grade);
            System.out.println("Subjects Passed: " + count);
            System.out.println("Result: " + (pass ? "PASS" : "FAIL"));
        }

        sc.close();
    }
}

