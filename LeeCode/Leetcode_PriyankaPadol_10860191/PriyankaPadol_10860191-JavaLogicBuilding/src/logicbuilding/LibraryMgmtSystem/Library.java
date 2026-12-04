package logicbuilding.LibraryMgmtSystem;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    // Add book
    public void addBook(Book book) {
        books.add(book);
    }

    // Find books written by given author
    public List<Book> getBooksByAuthor(String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    // Calculate total value
    public double getTotalValue() {

        double total = 0;

        for (Book book : books) {
            total = total + book.getPrice();
        }

        return total;
    }
}