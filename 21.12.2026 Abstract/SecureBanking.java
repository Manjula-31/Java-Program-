
abstract class BankAccount {
    final int accountNumber;
    double balance;

    static final double MIN_BALANCE = 5000;

    BankAccount(int number, double balance) {
        accountNumber = number;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance + 50000) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class SecureBanking {
    public static void main(String[] args) {

        BankAccount a;

        a = new SavingsAccount(1001, 20000);
        a.deposit(5000);
        a.withdraw(10000);
        a.displayBalance();

        System.out.println();

        a = new CurrentAccount(1002, 30000);
        a.deposit(5000);
        a.withdraw(60000);
        a.displayBalance();
    }
}
