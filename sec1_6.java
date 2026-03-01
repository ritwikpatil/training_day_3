package day3;

abstract class Payment {
    abstract void pay(double amount);
}

class CreditCardPayment extends Payment {
    @Override void pay(double amount) {
        System.out.println("Paid $" + amount + " via Credit Card."); 
    }
}

class UPIPayment extends Payment {
    @Override 
    void pay(double amount) {
        System.out.println("Paid $" + amount + " via UPI."); 
    }
}

class NetBankingPayment extends Payment {
    @Override void pay(double amount) { 
        System.out.println("Paid $" + amount + " via Net Banking."); 
    }
}

public class sec1_6 {
    public static void main(String[] args) {
        Payment method = new UPIPayment(); 
        method.pay(250.0);
    }
}