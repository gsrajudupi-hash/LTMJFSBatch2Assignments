package librarymangementsystem;

import java.util.List;
import java.util.Scanner;

public class LibraryManagementDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Library library = new Library();

		System.out.print("Enter no. of Books: ");
		int n = sc.nextInt();
		sc.nextLine();

		for (int i = 0; i < n; i++) {

			System.out.println("Enter Book " + (i + 1) + " Details:");

			System.out.print("Title: ");
			String title = sc.nextLine();

			System.out.print("Author: ");
			String author = sc.nextLine();

			System.out.print("Price: ");
			double price = sc.nextDouble();
			sc.nextLine();

			Book book = new Book(title, author, price);

			library.addBook(book);
		}

		System.out.print("Enter Author to Search: ");
		String searchAuthor = sc.nextLine();

		List<Book> result = library.getBooksByAuthor(searchAuthor);

		for (Book book : result) {
			book.displayDetails();
		}

		System.out.printf("Total Value of All Books: %.2f%n", library.getTotalValue());

		sc.close();
	}

}
