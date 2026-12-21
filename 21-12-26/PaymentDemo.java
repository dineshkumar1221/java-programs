
abstract class Payment {

    final int transactionId;
    double amount;

  
    Payment(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

 
    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Valid");
        } else {
            System.out.println("Invalid Transaction");
        }
    }

   
    abstract void processPayment();
}


class CreditCard extends Payment {

    CreditCard(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}


class UPI extends Payment {

    UPI(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}


class NetBanking extends Payment {

    NetBanking(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment Successful");
        System.out.println("Amount: Rs. " + amount);
    }
}


class PaymentDemo {

    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 2000);

        UPI u = new UPI(102, 1500);

        NetBanking n = new NetBanking(103, 3000);

        System.out.println("CREDIT CARD PAYMENT");
        System.out.println("Transaction ID: " + c.transactionId);
        c.validateTransaction();
        c.processPayment();

        System.out.println();

        System.out.println("UPI PAYMENT");
        System.out.println("Transaction ID: " + u.transactionId);
        u.validateTransaction();
        u.processPayment();

        System.out.println();

        System.out.println("NET BANKING PAYMENT");
        System.out.println("Transaction ID: " + n.transactionId);
        n.validateTransaction();
        n.processPayment();
    }
}
