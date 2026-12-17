
class BankAccount {
    long accountNumber;
    String holderName;
    double balance;

    // Constructor
    BankAccount(long accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {

        super(account.accountNumber, account.holderName, account.balance);

        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    // Method overriding
    @Override
    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }

    // Withdrawal method
    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Withdrawal Rejected! Minimum balance required.");
        }
    }

    // Credit interest
    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;

        System.out.println("Interest Credited: " + interest);
    }
}

public class Main {
    public static void main(String[] args) {

        // Existing bank account
        BankAccount b1 = new BankAccount(123456, "Navin", 10000);

        // Create savings account as a duplicate
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Savings Account Details:");
        s1.display();

        // Successful withdrawal
        System.out.println("\nFirst Withdrawal:");
        s1.withdraw(3000);

        // Rejected withdrawal
        System.out.println("\nSecond Withdrawal:");
        s1.withdraw(6000);

        // Credit interest
        System.out.println("\nAfter Crediting Interest:");
        s1.creditInterest();

        System.out.println("\nFinal Balance: " + s1.balance);
    }
}

