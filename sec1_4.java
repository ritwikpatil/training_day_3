package day3;

class Vehicle {
    String type;
    Vehicle() { this.type = "Unknown"; }
    Vehicle(String type) { this.type = type; }

    void startEngine() { System.out.println("Vehicle engine starting..."); }
}

class Car extends Vehicle {
    Car() { super("Car"); }
    @Override void startEngine() { System.out.println("Car engine starts with a key."); }
}

class Bike extends Vehicle {
    Bike() { super("Bike"); }
    @Override void startEngine() { System.out.println("Bike engine starts with a kick."); }
}

public class sec1_4 {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike();
        myCar.startEngine();
        myBike.startEngine();
    }
}