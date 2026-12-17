
class BankAccount {
    int accountNumber;
    double balance;

    // Common interest rate for all accounts
    static double interestRate = 6.0;

    // Constructor
    BankAccount(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }

    // Static method to change interest rate
    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    // Calculate interest
    static double calculateInterest(BankAccount account) {
        return account.balance * interestRate / 100;
    }

    // Display account details
    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Interest: " + calculateInterest(this));
        System.out.println();
    }
}

public class Bank_Account_Management_System {
    public static void main(String[] args) {

        // Creating two accounts
        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Initial Interest Rate: 6%");

        a1.display();
        a2.display();

        // Changing common interest rate
        BankAccount.changeInterestRate(8.0);

        System.out.println("After Changing Interest Rate to 8%");

        a1.display();
        a2.display();

        // Creating a new account
        BankAccount a3 = new BankAccount(103, 15000);

        System.out.println("New Account Details:");
        a3.display();
    }
}
