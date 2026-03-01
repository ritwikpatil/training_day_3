package day3;

class Book {
    private String title, author;
    private double price;

    Book(String title) { 
        this(title, "Unknown", 0.0); 
    }
    Book(String title, String author) { 
        this(title, author, 0.0); 
    }
    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() { 
        System.out.println(title + " by " + author + " - $" + price); 
    }
}

public class sec1_7 {
    public static void main(String[] args) {
        new Book("Java Basics").display();
        new Book("Clean Code", "Robert Martin", 45.0).display();
    }
}
