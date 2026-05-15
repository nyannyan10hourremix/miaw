package service;

import model.Book;

import java.util.List;

public class SearchService {

    public void searchByTitle(List<Book> books, String keyword) {
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(book);
            }
        }
    }
}