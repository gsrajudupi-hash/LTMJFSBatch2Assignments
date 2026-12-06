package logicbuilding.LibraryMgmtSystem;

public class Book {

    private String title;
    private String author;
    private double price;

    // Constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Getter for author
    public String getAuthor() {
        return author;
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Display book information
    public void displayDetails() {
        System.out.println(
                "Title: " + title
                + ", Author: " + author
                + ", Price: " + price
        );
    }
}