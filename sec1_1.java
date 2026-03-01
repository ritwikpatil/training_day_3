package day3;

class BankAccount {
    private String accountNumber;
    protected double balance;

    public BankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        this.balance = 0.0;
    }

    public BankAccount(String accountNumber, double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

class SavingsAccount extends BankAccount {
    private double minBalance = 500.0;

    public SavingsAccount(String accNum, double initialBalance) {
        super(accNum, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance -= amount;
        } else {
            System.out.println("Savings Error: Minimum balance violation.");
        }
    }
}

class CurrentAccount extends BankAccount {
    private double overdraftLimit = 1000.0;

    public CurrentAccount(String accNum, double initialBalance) {
        super(accNum, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
        } else {
            System.out.println("Current Error: Overdraft limit exceeded.");
        }
    }
}

public class sec1_1 {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount("SAV123", 1000.0);
        BankAccount current = new CurrentAccount("CUR456", 200.0);

        savings.withdraw(600); 
        current.withdraw(500); 

        System.out.println("Account: " + savings.getAccountNumber() + " Balance: " + savings.getBalance());
        System.out.println("Account: " + current.getAccountNumber() + " Balance: " + current.getBalance());
    }
}