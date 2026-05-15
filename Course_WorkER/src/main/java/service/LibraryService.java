package service;

import model.*;
import exception.BookNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private static List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();
    private List<Loan> loans = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }

    public Book findBookById(int id) throws BookNotFoundException {
        for (Book b : books) {
            if (b.getId() == id) return b;
        }
        throw new BookNotFoundException("Book not found!");
    }

    public void borrowBook(int bookId, User user) {
        try {
            Book book = findBookById(bookId);

            if (book.isAvailable()) {
                book.setAvailable(false);
                loans.add(new Loan(book, user));
                System.out.println("Book borrowed!");
            } else {
                System.out.println("Not available!");
            }

        } catch (BookNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void returnBook(String title) throws BookNotFoundException {
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                if (!book.isAvailable()) {
                    book.setAvailable(true);
                    System.out.println("Книга возвращена.");
                    return;
                } else {
                    System.out.println("Эта книга уже в библиотеке.");
                    return;
                }
            }
        }
        throw new BookNotFoundException("Книга не найдена.");
    }
}