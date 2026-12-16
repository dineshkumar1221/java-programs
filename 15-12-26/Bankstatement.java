
class BankAccount {
    int acc_no;
    String name;
    double balance;

    BankAccount(int a, String n, double b) {
        acc_no = a;
        name = n;
        balance = b;
    }
}

class SavingsAccount extends BankAccount {
    double interest_rate = 0.05;
    double minBalance = 500;

    SavingsAccount(int a, String n, double b) {
        super(a, n, b);
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        balance = balance + (balance * interest_rate);
    }

    void display() {
        System.out.println("Account Number: " + acc_no);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class Bankstatement {
    public static void main(String[] args) {

        SavingsAccount s1 =
            new SavingsAccount(12345, "John", 1000);

        // Duplicate account
        SavingsAccount s2 =
            new SavingsAccount(s1.acc_no, s1.name, s1.balance);

        s2.display();

        s2.withdraw(200);
        s2.withdraw(400);

        s2.creditInterest();

        System.out.println("Final Balance: " + s2.balance);
    }
}
