
class Account {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static double calculateInterest(double balance) {
        return balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " +
                calculateInterest(balance));
    }
}

public class BankAccount {
    public static void main(String[] args) {

        Account a1 = new Account(1001, 10000);
        Account a2 = new Account(1002, 20000);

        System.out.println("Initial Interest Rate: 6%");
        a1.display();
        a2.display();

        Account.interestRate = 8.0;

        System.out.println("\nUpdated Interest Rate: 8%");
        a1.display();
        a2.display();

        System.out.println("New Account Interest: " +
                Account.calculateInterest(30000));
    }
}
