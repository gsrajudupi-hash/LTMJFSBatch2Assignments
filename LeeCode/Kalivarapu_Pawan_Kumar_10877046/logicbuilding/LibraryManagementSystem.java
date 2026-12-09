package logicbuilding;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Author  : Pawan Kumar
 * Date    : 03-12-2026
 * Time    : 21:27
 * Project : CoreJava
 *
 */

class Book{
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
    }
}

class Library {
    private final List<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    List<Book> getBooksByAuthor(String author) {
        List<Book> res = new ArrayList<>();
        for (Book b : books)
            if (b.getAuthor().equalsIgnoreCase(author))
                res.add(b);
        return res;
    }

    double getTotalValue() {
        double sum = 0;
        for (Book b : books)
            sum += b.getPrice();
        return sum;
    }
}



public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no. of Books :");
        int n = Integer.parseInt(sc.nextLine().trim());
        System.out.println("Enter Book Details Title, Author, Price :");
        String[] lines = new String[n];
        for (int i = 0; i < n; i++)
            lines[i] = sc.nextLine().trim();
        System.out.println("Enter Author to Search :");
        String query = sc.nextLine().trim();

        Library lib = new Library();
        for (String line : lines)
            lib.addBook(parse(line, query));

        for (Book b : lib.getBooksByAuthor(query))
            b.displayDetails();
        System.out.printf("Total Value of All Books: %.2f%n", lib.getTotalValue());
    }

    static Book parse(String line, String query) {
        if (line.contains(",")) {
            String[] p = line.split("\\s*,\\s*");
            return new Book(p[0], p[1], Double.parseDouble(p[2]));
        }

        int cut = line.lastIndexOf(' ');
        double price = Double.parseDouble(line.substring(cut + 1));
        String rest = line.substring(0, cut).trim();
        if (rest.toLowerCase().endsWith(query.toLowerCase()) && rest.length() > query.length())
            return new Book(rest.substring(0, rest.length() - query.length()).trim(),
                    rest.substring(rest.length() - query.length()), price);
        String[] w = rest.split("\\s+");
        int a = Math.max(1, w.length - 2);
        return new Book(String.join(" ", java.util.Arrays.copyOfRange(w, 0, a)),
                String.join(" ", java.util.Arrays.copyOfRange(w, a, w.length)), price);
    }
}
