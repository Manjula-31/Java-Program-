
abstract class Payment {
    final String transactionId;
    double amount;

    Payment(String id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validated: " + transactionId);
            processPayment();
        } else {
            System.out.println("Invalid Payment Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class UPI extends Payment {

    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment: " + amount);
    }
}

class NetBanking extends Payment {

    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

public class PaymentGateway {
    public static void main(String[] args) {

        Payment p;

        p = new CreditCard("TXN101", 5000);
        p.validateTransaction();

        System.out.println();

        p = new UPI("TXN102", 2000);
        p.validateTransaction();

        System.out.println();

        p = new NetBanking("TXN103", 3000);
        p.validateTransaction();
    }
}
