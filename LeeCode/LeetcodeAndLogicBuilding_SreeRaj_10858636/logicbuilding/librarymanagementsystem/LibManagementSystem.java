package logicbuilding.librarymanagementsystem;

import java.util.List;
import java.util.Scanner;

/**
 * @author 10858636
 * @date 27-11-2026 18:33
 */
public class LibManagementSystem {
    public static void libraryManagementSystem() {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        System.out.println("Enter no. of books");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter Book Details");
            System.out.println("Title: ");
            String title = sc.nextLine();
            System.out.println("Author: ");
            String author = sc.nextLine();
            System.out.print("Price : ");
            double price = sc.nextDouble();
            sc.nextLine();
            Book book = new Book(title, author, price);
            library.addBook(book);
        }
        System.out.println("Enter Author to Search :");
        String author = sc.nextLine();
        List<Book> books = library.getBooksByAuthor(author);
        for (Book b : books) {
            System.out.println(b);
        }
        System.out.println("Total value of all books: " + library.getTotalValue());
        sc.close();
    }
}
