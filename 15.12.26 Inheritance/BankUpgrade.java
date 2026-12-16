
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    // Copy constructor
    SavingsAccount(BankAccount account, double interestRate,
                   double minimumBalance) {
        super(account.accountNumber, account.holderName, account.balance);
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected: Minimum balance required");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest Added: " + interest);
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class BankUpgrade {
    public static void main(String[] args) {

        // Existing bank account
        BankAccount b1 = new BankAccount(101, "Arun", 10000);

        // Create savings account as a duplicate
        SavingsAccount s1 = new SavingsAccount(b1, 5, 2000);

        System.out.println("Savings Account Details");
        s1.display();

        System.out.println("\nFirst Withdrawal: 3000");
        s1.withdraw(3000);

        System.out.println("Balance: " + s1.balance);

        System.out.println("\nSecond Withdrawal: 6000");
        s1.withdraw(6000);

        System.out.println("Balance: " + s1.balance);

        System.out.println("\nCrediting Interest");
        s1.creditInterest();

        System.out.println("Final Balance: " + s1.balance);
    }
}
