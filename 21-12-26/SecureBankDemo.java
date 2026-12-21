
abstract class BankAccount {

    static final double MIN_BALANCE = 1000.0;

    final int accountNumber;
    String accountHolder;
    double balance;


    BankAccount(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: Rs. " + amount);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }


    abstract void withdraw(double amount);


    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Balance: Rs. " + balance);
    }
}


class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance = balance - amount;
            System.out.println("Savings Account Withdrawal Successful");
            System.out.println("Withdrawn Amount: Rs. " + amount);
        } else {
            System.out.println("Withdrawal Failed: Minimum Balance of Rs. "
                    + MIN_BALANCE + " must be maintained");
        }
    }
}


class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, String accountHolder, double balance) {
        super(accountNumber, accountHolder, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Current Account Withdrawal Successful");
            System.out.println("Withdrawn Amount: Rs. " + amount);
        } else {
            System.out.println("Withdrawal Failed: Insufficient Balance");
        }
    }
}


class SecureBankDemo {

    public static void main(String[] args) {

        // Creating Savings Account object
        SavingsAccount savings =
                new SavingsAccount(101, "Arun", 10000);

        // Creating Current Account object
        CurrentAccount current =
                new CurrentAccount(102, "Kumar", 5000);

        System.out.println("================================");
        System.out.println("       SAVINGS ACCOUNT");
        System.out.println("================================");

        savings.displayBalance();

        savings.deposit(2000);
        savings.withdraw(3000);

        System.out.println("\nFinal Savings Account Details:");
        savings.displayBalance();

        System.out.println("\n================================");
        System.out.println("       CURRENT ACCOUNT");
        System.out.println("================================");

        current.displayBalance();

        current.deposit(1000);
        current.withdraw(4000);

        System.out.println("\nFinal Current Account Details:");
        current.displayBalance();
    }
}
