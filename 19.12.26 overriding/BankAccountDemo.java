
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int no, double balance) {
        super(no, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }
        System.out.println("Minimum balance of 5000 required");
        return balance;
    }
}

class CurrentAccount extends BankAccount {
    CurrentAccount(int no, double balance) {
        super(no, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= -50000) {
            balance -= amount;
            return balance;
        }
        System.out.println("Overdraft limit exceeded");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {
    SeniorCitizenAccount(int no, double balance) {
        super(no, balance);
    }

    @Override
    public double withdraw(double amount) {
        double allowed = balance + 2000;

        if (amount <= allowed) {
            balance -= amount;
            return balance;
        }
        System.out.println("Withdrawal limit exceeded");
        return balance;
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount b;

        b = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + b.withdraw(5000));

        b = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + b.withdraw(30000));

        b = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior Citizen Balance: " + b.withdraw(16000));
    }
}
