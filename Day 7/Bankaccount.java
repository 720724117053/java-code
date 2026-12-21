
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Protected method with IOException
    protected double withdraw(double amount)
            throws java.io.IOException {

        if (amount <= 0) {
            throw new java.io.IOException(
                "Invalid withdrawal amount");
        }

        if (amount > balance) {
            throw new java.io.IOException(
                "Insufficient balance");
        }

        balance -= amount;
        return balance;
    }
}

// Derived class 1
class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        if (balance - amount < 5000) {
            throw new java.io.IOException(
                "Minimum balance of Rs.5000 must be maintained");
        }

        return super.withdraw(amount);
    }
}

// Derived class 2
class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        if (amount <= 0) {
            throw new java.io.IOException(
                "Invalid withdrawal amount");
        }

        if (amount > balance + 50000) {
            throw new java.io.IOException(
                "Overdraft limit exceeded");
        }

        balance -= amount;
        return balance;
    }
}

// Derived class 3
class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {

        if (amount <= 0) {
            throw new java.io.IOException(
                "Invalid withdrawal amount");
        }

        // Additional withdrawal benefit
        double allowedAmount = balance + 2000;

        if (amount > allowedAmount) {
            throw new java.io.IOException(
                "Withdrawal limit exceeded");
        }

        balance -= amount;
        return balance;
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        BankAccount account;

        // Savings Account
        account = new SavingsAccount(101, 20000);

        try {
            System.out.println("Savings Account");
            System.out.println("Remaining Balance: Rs."
                    + account.withdraw(5000));
        } catch (java.io.IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        // Current Account
        account = new CurrentAccount(102, 30000);

        try {
            System.out.println("Current Account");
            System.out.println("Remaining Balance: Rs."
                    + account.withdraw(60000));
        } catch (java.io.IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        // Senior Citizen Account
        account = new SeniorCitizenAccount(103, 10000);

        try {
            System.out.println("Senior Citizen Account");
            System.out.println("Remaining Balance: Rs."
                    + account.withdraw(12000));
        } catch (java.io.IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
 