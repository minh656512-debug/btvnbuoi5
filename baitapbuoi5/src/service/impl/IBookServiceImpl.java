package service.impl;

import service.IBookService;
import model.Book;
import model.TextBook;
import model.Novel;
import java.util.ArrayList;
import java.util.List;

public class IBookServiceImpl implements IBookService {
    private List<Book> books = new ArrayList<>();

    @Override
    public void addBook(Book book) {
        books.add(book);
    }

    @Override
    public Book getBookById(String id) {
        for (Book b : books) {
            if (b.getId().equals(id))
                return b;
        }
        return null;
    }

    @Override
    public List<Book> getAllBooksByCategory(Object category) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if ((category.equals("TextBook") && b instanceof TextBook) ||
                    (category.equals("Novel") && b instanceof Novel)) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public void deleteBookById(String id) {
        books.removeIf(b -> b.getId().equals(id));
    }

    @Override
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    @Override
    public double calculateTotalValue() {
        double sum = 0;
        for (Book b : books) {
            sum += b.getQuantity() * b.getPrice();
        }
        return sum;
    }
}