abstract class Account {

    int accountNumber;
    String holderName;
    double balance;

    Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: Rs." + amount);
    }

    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account No: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: Rs." + balance);
    }
}

class SavingsAccount extends Account {

    double minimumBalance = 1000;

    SavingsAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void withdraw(double amount) {
        if ((balance - amount) >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Minimum balance must be maintained");
        }
    }
}

class CurrentAccount extends Account {

    double overdraftLimit = 5000;

    CurrentAccount(int accNo, String name, double balance) {
        super(accNo, name, balance);
    }

    @Override
    void withdraw(double amount) {
        if ((balance + overdraftLimit) >= amount) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class q6 {
    public static void main(String[] args) {

        Account a1 = new SavingsAccount(101, "Mario", 10000);
        Account a2 = new CurrentAccount(102, "Arun", 5000);

        a1.withdraw(8500);
        a1.display();

        System.out.println();

        a2.withdraw(8000);
        a2.display();
    }
}