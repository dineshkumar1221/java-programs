
class BankAccountQ2 {
    double balance;

    BankAccountQ2(double balance) {
        this.balance = balance;
    }

    protected double withdraw(double amount)
            throws java.io.IOException {
        return balance - amount;
    }
}

class SavingsAccountQ2 extends BankAccountQ2 {
    SavingsAccountQ2(double balance) {
        super(balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }
        System.out.println("Minimum balance required!");
        return balance;
    }
}

class CurrentAccountQ2 extends BankAccountQ2 {
    CurrentAccountQ2(double balance) {
        super(balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {
        if (amount <= balance + 50000) {
            balance -= amount;
            return balance;
        }
        System.out.println("Overdraft limit exceeded!");
        return balance;
    }
}

class SeniorCitizenAccountQ2 extends BankAccountQ2 {
    SeniorCitizenAccountQ2(double balance) {
        super(balance);
    }

    @Override
    public double withdraw(double amount)
            throws java.io.IOException {
        if (amount <= balance + 2000) {
            balance -= amount;
            return balance;
        }
        System.out.println("Withdrawal limit exceeded!");
        return balance;
    }
}

public class BankManagementQ2 {
    public static void main(String[] args)
            throws java.io.IOException {

        BankAccountQ2 account;

        account = new SavingsAccountQ2(20000);
        System.out.println("Savings Balance: "
                           + account.withdraw(5000));

        account = new CurrentAccountQ2(20000);
        System.out.println("Current Balance: "
                           + account.withdraw(30000));

        account = new SeniorCitizenAccountQ2(20000);
        System.out.println("Senior Balance: "
                           + account.withdraw(21000));
    }
}
