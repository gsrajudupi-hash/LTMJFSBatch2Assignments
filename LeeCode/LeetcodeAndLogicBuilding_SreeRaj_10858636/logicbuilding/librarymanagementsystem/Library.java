package logicbuilding.librarymanagementsystem;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 10858636
 * @date 27-11-2026 18:29
 */
public class Library {
    List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if (!books.contains(book)) {
            books.add(book);
        }
    }

    public List<Book> getBooksByAuthor(String author) {
        List<Book> booksByAuthor = new ArrayList<>();
        for(Book b:books){
            if(b.getAuthor().equalsIgnoreCase(author)){
                booksByAuthor.add(b);
            }
        }
        return booksByAuthor;
    }

    public double getTotalValue() {
        if(books.isEmpty()){
            return 0.0;
        }
        double totalVal = 0.0;
        for (Book b : books) {
            totalVal += totalVal + b.getPrice();
        }
        return totalVal;
    }
}
