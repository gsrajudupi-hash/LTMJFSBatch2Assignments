package librarymangementsystem;

import java.util.ArrayList;
import java.util.List;

public class Library {

	List<Book> books = new ArrayList<>();

	public void addBook(Book book) {
		books.add(book);
	}

	public List<Book> getBooksByAuthor(String author) {

		List<Book> result = new ArrayList<>();

		for (Book book : books) {

			if (book.author.equalsIgnoreCase(author)) {
				result.add(book);
			}
		}

		return result;
	}

	public double getTotalValue() {

		double total = 0;

		for (Book book : books) {
			total = total + book.price;
		}

		return total;
	}

}
