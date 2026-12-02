package logic;

import java.util.List;
import java.util.Scanner;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:55:14 PM
* ProjectName	:JavaLogicBuilding
*/
public class LibraryManagement {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        System.out.print("Enter number of books: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {

            System.out.println("\nBook " + (i + 1));

            System.out.print("Enter title: ");
            String title = sc.nextLine();

            System.out.print("Enter author: ");
            String author = sc.nextLine();

            System.out.print("Enter price: ");
            double price =
                    Double.parseDouble(sc.nextLine());

            library.addBook(
                    new Book(title, author, price)
            );
        }

        System.out.print("\nEnter author to search: ");
        String searchAuthor = sc.nextLine();

        List<Book> result =
                library.getBooksByAuthor(searchAuthor);

        if (result.isEmpty()) {

            System.out.println(
                    "No books found for author: "
                            + searchAuthor
            );

        } else {

            for (Book book : result) {
                book.displayDetails();
            }
        }

        System.out.printf(
                "Total Value of All Books: %.2f%n",
                library.getTotalValue()
        );

        sc.close();
    }
}
