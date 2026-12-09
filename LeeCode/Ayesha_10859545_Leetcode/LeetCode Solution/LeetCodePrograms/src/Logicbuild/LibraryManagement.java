package Logicbuild;



import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Book {

    String title;
    String author;
    double price;

    Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void displayDetails() {
        System.out.println("Title: " + title
                + ", Author: " + author
                + ", Price: " + price);
    }
}

class Library {

    List<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
    }

    List<Book> getBooksByAuthor(String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {

            if (book.author.equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    double getTotalValue() {

        double total = 0;

        for (Book book : books) {
            total += book.price;
        }

        return total;
    }
}

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.print("Enter number of books: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {

            System.out.print("Enter title: ");
            String title = sc.nextLine();

            System.out.print("Enter author: ");
            String author = sc.nextLine();

            System.out.print("Enter price: ");
            double price = Double.parseDouble(sc.nextLine());

            library.addBook(new Book(title, author, price));
        }

        System.out.print("Enter author to search: ");
        String author = sc.nextLine();

        for (Book book : library.getBooksByAuthor(author)) {
            book.displayDetails();
        }

        System.out.printf("Total Value of All Books: %.2f%n",
                library.getTotalValue());

        sc.close();
    }
}