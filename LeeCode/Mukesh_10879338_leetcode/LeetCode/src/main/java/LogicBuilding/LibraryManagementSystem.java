package LogicBuilding;

import java.util.ArrayList;
import java.util.List;

public class LibraryManagementSystem {

    class Book{
        String title;
        String author;
        double price;

        public Book(String title, String author, double price) {
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public void displayDetails() {
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Price: " + price);
        }
    }

    class Library{
        List<Book> books =  new ArrayList<>();

        public void addBook(Book book) {
            books.add(book);
        }

        public List<Book> getBooks(String author) {
            List<Book> result = new ArrayList<>();
            for (Book book : books) {
                if (book.author.equals(author)) {
                    result.add(book);
                }
            }
            return result;
        }

        public double getTotalValue(){
            double total = 0;
            for (Book book : books) {
                total += book.price;
            }
            return total;
        }

        public class LibraryManagement{

            public static void main(String[] args) {
                LibraryManagementSystem libraryManagementSystem = new LibraryManagementSystem();
                Library library = libraryManagementSystem.new Library();

                Book book1 = libraryManagementSystem.new Book("Book One", "Author A", 29.99);
                Book book2 = libraryManagementSystem.new Book("Book Two", "Author B", 39.99);
                Book book3 = libraryManagementSystem.new Book("Book Three", "Author A", 19.99);

                library.addBook(book1);
                library.addBook(book2);
                library.addBook(book3);

                System.out.println("Books by Author A:");
                List<Book> booksByAuthorA = library.getBooks("Author A");
                for (Book book : booksByAuthorA) {
                    book.displayDetails();
                    System.out.println();
                }

                double totalValue = library.getTotalValue();
                System.out.println("Total value of all books: $" + totalValue);
            }
        }
    }
}
