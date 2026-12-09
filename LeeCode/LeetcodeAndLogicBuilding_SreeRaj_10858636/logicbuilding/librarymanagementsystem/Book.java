package logicbuilding.librarymanagementsystem;

/**
 * @author 10858636
 * @date 27-11-2026 18:26
 */
public class Book {
    private final String title;
    private final String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Book title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Book{" + "title='" + title + '\'' + ", author='" + author + '\'' + ", price=" + price + '}';
    }
}
