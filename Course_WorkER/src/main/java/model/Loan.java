package model;

import java.time.LocalDate;

public class Loan {
    private Book book;
    private User user;
    private LocalDate borrowDate;
    private LocalDate returnDate;

    // Конструктор
    public Loan(Book book, User user) {
        this.book = book;
        this.user = user;
        this.borrowDate = LocalDate.now();
        this.returnDate = null;
    }

    // Пустой конструктор
    public Loan() {
    }

    // Геттеры и сеттеры
    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    // Метод возврата книги
    public void returnBook() {
        this.returnDate = LocalDate.now();
        book.setAvailable(true);
    }

    @Override
    public String toString() {
        return "Loan {" +
                "book=" + book.getTitle() +
                ", user=" + user.getName() +
                ", borrowDate=" + borrowDate +
                ", returnDate=" + returnDate +
                '}';
    }
}