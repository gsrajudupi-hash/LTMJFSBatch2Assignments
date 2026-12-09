package logicbuilding.LibraryMgmtSystem;

import java.util.List;

public class LibraryMain {

    public static void main(String[] args) {

        Library library = new Library();

        // Create books
        Book book1 = new Book(
                "The Great Gatsby",
                "F. Scott Fitzgerald",
                10.99
        );

        Book book2 = new Book(
                "To Kill a Mockingbird",
                "Harper Lee",
                7.99
        );

        Book book3 = new Book(
                "1984",
                "George Orwell",
                8.99
        );

        // Add books to library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Search author
        String searchAuthor = "George Orwell";

        List<Book> booksByAuthor =
                library.getBooksByAuthor(searchAuthor);

        // Display matching books
        for (Book book : booksByAuthor) {
            book.displayDetails();
        }

        // Display total value
        System.out.println(
                "Total Value of All Books: "
                + library.getTotalValue()
        );
    }
}