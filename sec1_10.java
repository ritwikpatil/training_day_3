package day3;

class Product {
    private String productName;
    protected double price;

    Product(String name, double price) { 
        this.productName = name; this.price = price; 
    }
    double calculateDiscount() { 
        return price * 0.05; 
    }
}

class Electronics extends Product {
    Electronics(String name, double price) { 
        super(name, price); 
    }
    @Override double calculateDiscount() { 
        return price * 0.20; 
    }
}

class Clothing extends Product {
    Clothing(String name, double price) { 
        super(name, price); 
    }
    @Override double calculateDiscount() { 
        return price * 0.40; 
    } 
}

public class sec1_10 {
    public static void main(String[] args) {
        Product item = new Electronics("Phone", 1000);
        System.out.println("Discount amount: $" + item.calculateDiscount());
    }
}
