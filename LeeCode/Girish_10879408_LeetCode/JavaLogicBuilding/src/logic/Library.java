package logic;

import java.util.ArrayList;
import java.util.List;

/**
* Author	:10879408
* Date		:Dec 2, 2026
* Time		:1:54:04 PM
* ProjectName	:JavaLogicBuilding
*/
public class Library {

	private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooksByAuthor(String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    public double getTotalValue() {

        double total = 0;

        for (Book book : books) {
            total += book.getPrice();
        }

        return total;
    }
}
