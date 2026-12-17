
class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    // Constructor
    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Static method to change interest rate
    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    // Static method to calculate interest
    static void calculateInterest(BankAccount acc) {
        double interest = acc.balance * interestRate / 100;

        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Balance: " + acc.balance);
        System.out.println("Interest: " + interest);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Initial Interest Rate: " + interestRate + "%");

        calculateInterest(a1);
        calculateInterest(a2);

        // Changing common interest rate
        changeInterestRate(8.0);

        System.out.println("Revised Interest Rate: " + interestRate + "%");

        calculateInterest(a1);
        calculateInterest(a2);
    }
}
