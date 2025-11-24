import model.*;
import service.*;
import service.impl.*;
import constant.CategoryConstant;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        IBookService bookService = new IBookServiceImpl();
        Scanner sc = new Scanner(System.in);

        bookService.addBook(new TextBook("TB01", "Doremon", "Fujiko Fujio", 50.0, 10, "Truyen tranh"));
        bookService.addBook(new TextBook("TB02", "Toan Cao cap", "Trần Văn B", 40.0, 7, "Toan hoc"));
        bookService.addBook(new Novel("NV01", "Doi Gio Hu", "Emily Bronte", 60.0, 5, "Romance"));
        bookService.addBook(new Novel("NV02", "Sherlock Holmes", "Arthur Conan Doyle", 55.5, 8, "Detective"));

        while (true) {
            System.out.println("--- Menu ---");
            System.out.println("1. Them sach");
            System.out.println("2. Lay sach theo ID");
            System.out.println("3. Lay tat ca sach theo the loai (TextBook/Novel)");
            System.out.println("4. Lay tat ca sach");
            System.out.println("5. Xoa sach theo ID");
            System.out.println("6. Tong gia tri thư vien");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: {
                    String category;
                    while (true) {
                        System.out.print("Loai sach (TextBook/Novel): ");
                        category = sc.nextLine().trim();
                        if (category.equalsIgnoreCase(CategoryConstant.TEXTBOOK) ||
                                category.equalsIgnoreCase(CategoryConstant.NOVEL)) {
                            break;
                        }
                        System.out.println("Chi nhap TextBook hoac Novel cho loai sach!");
                    }

                    String id;
                    while (true) {
                        System.out.print("ID: ");
                        id = sc.nextLine().trim();
                        if (!id.isEmpty()) break;
                        System.out.println("ID khong duoc de trong.");
                    }

                    String title;
                    while (true) {
                        System.out.print("Tieu de: ");
                        title = sc.nextLine().trim();
                        if (!title.isEmpty()) break;
                        System.out.println("Tieu de khong duoc de trong.");
                    }

                    String author;
                    while (true) {
                        System.out.print("Tac gia: ");
                        author = sc.nextLine().trim();
                        if (!author.isEmpty()) break;
                        System.out.println("Tac gia khong duoc de trong.");
                    }

                    double price;
                    while (true) {
                        System.out.print("Gia: ");
                        String priceRaw = sc.nextLine().trim();
                        try {
                            price = Double.parseDouble(priceRaw);
                            if (price > 0) break;
                        } catch (Exception ignored) {}
                        System.out.println("Gia phai la so duong.");
                    }

                    int quantity;
                    while (true) {
                        System.out.print("So luong: ");
                        String quantityRaw = sc.nextLine().trim();
                        try {
                            quantity = Integer.parseInt(quantityRaw);
                            if (quantity > 0) break;
                        } catch (Exception ignored) {}
                        System.out.println("So luong phai la so nguyen duong.");
                    }

                    Book book;
                    if (category.equalsIgnoreCase(CategoryConstant.TEXTBOOK)) {
                        String subject;
                        while (true) {
                            System.out.print("Chu de: ");
                            subject = sc.nextLine().trim();
                            if (!subject.isEmpty()) break;
                            System.out.println("Chu de khong duoc de trong.");
                        }
                        book = new TextBook(id, title, author, price, quantity, subject);
                    } else {
                        String genre;
                        while (true) {
                            System.out.print("The loai: ");
                            genre = sc.nextLine().trim();
                            if (!genre.isEmpty()) break;
                            System.out.println("The loai khong duoc de trong.");
                        }
                        book = new Novel(id, title, author, price, quantity, genre);
                    }

                    bookService.addBook(book);
                    System.out.println("Them sach thanh cong!");
                    break;
                }
                case 2: {
                    System.out.print("Nhap ID sach: ");
                    String id = sc.nextLine().trim();
                    Book book = bookService.getBookById(id);
                    if (book != null) {
                        book.displayInfo();
                    } else {
                        System.out.println("Khong co book co ma id nay");
                    }
                    break;
                }
                case 3: {
                    String category;
                    while (true) {
                        System.out.print("Nhap loai sach (TextBook/Novel): ");
                        category = sc.nextLine().trim();
                        if (category.equalsIgnoreCase(CategoryConstant.TEXTBOOK) ||
                                category.equalsIgnoreCase(CategoryConstant.NOVEL)) {
                            break;
                        }
                        System.out.println("Loai sach khong hop le! Chi duoc nhap TextBook hoac Novel.");
                    }
                    List<Book> byCat = bookService.getAllBooksByCategory(category);
                    if (byCat.isEmpty()) {
                        System.out.println("Khong co sach thuoc loai: " + category);
                    } else {
                        System.out.println("Danh sach sach thuoc loai " + category + ":");
                        byCat.forEach(Book::displayInfo);
                    }
                    break;
                }

                case 4: {
                    List<Book> all = bookService.getAllBooks();
                    all.forEach(Book::displayInfo);
                    break;
                }
                case 5: {
                    System.out.print("Nhap ID can xoa: ");
                    String id = sc.nextLine().trim();
                    Book book = bookService.getBookById(id);
                    if (book != null) {
                        bookService.deleteBookById(id);
                        System.out.println("Xoa thanh cong!");
                    } else {
                        System.out.println("Khong co book co ma id nay");
                    }
                    break;
                }
                case 6: {
                    System.out.printf("Tong gia tri thư vien: %.2f%n", bookService.calculateTotalValue());
                    break;
                }
                case 0: {
                    System.out.println("Thoat chuong trinh");
                    return;
                }
                default: System.out.println("Chon khong hop le!");
            }
        }
    }
}