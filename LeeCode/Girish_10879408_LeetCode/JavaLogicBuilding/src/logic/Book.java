package logic;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:53:21 PM
* ProjectName	:JavaLogicBuilding
*/
public class Book {

	private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public void displayDetails() {
        System.out.println(
            "Title: " + title
            + ", Author: " + author
            + ", Price: " + price
        );
    }
}
