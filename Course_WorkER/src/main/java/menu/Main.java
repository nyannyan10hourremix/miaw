package menu;

import exception.BookNotFoundException;
import model.*;
import service.*;
import util.InputUtil;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LibraryService service = new LibraryService();
        SearchService search = new SearchService();

        service.addBook(new Book(1, "Java Basics", "John", Genre.SCIENCE));
        service.addBook(new Book(2, "History Book", "Mike", Genre.HISTORY));
        service.addBook(new Book(3,"War and Piece","Leo Tolstoy", Genre.HISTORY));
        service.addBook(new Book(4,"Norwegian Wood","Haruki Murakamy",Genre.FICTION));

        User user = new User(1, "Alex");

        while (true) {
            System.out.println("*-*-*-*-*-*LIBRARY*-*-*-*-*-*");
            System.out.println("1.Show books");
            System.out.println("2.Search");
            System.out.println("3.Borrow");
            System.out.println("4.Return");
            System.out.println("0.Exit");
            System.out.println("*-*-*-*-*-*THE END*-*-*-*-*-*");

            int choice = InputUtil.getInt();

            switch (choice) {
                case 1:
                    for (Book b : service.getBooks()) {
                        System.out.println(b);
                    }
                    break;

                case 2:
                    System.out.println("Enter Book name:");
                    String word = InputUtil.getString();
                    search.searchByTitle(service.getBooks(), word);
                    break;

                case 3:
                    System.out.println("Enter book id:");
                    int id = InputUtil.getInt();
                    service.borrowBook(id, user);
                    break;
                case 4:
                    System.out.print("Введите название книги для возврата: ");
                    String returnTitle = sc.nextLine();

                    try {
                        LibraryService.returnBook(returnTitle);
                    } catch (BookNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 0:
                    return;
            }
        }
    }
}
