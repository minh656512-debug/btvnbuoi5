package service;

import model.Book;
import java.util.List;

public interface IBookService {
    void addBook(Book book);
    Book getBookById(String id);
    List<Book> getAllBooksByCategory(Object category);
    void deleteBookById(String id);
    List<Book> getAllBooks();
    double calculateTotalValue();
}