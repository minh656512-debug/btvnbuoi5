package model;

public class TextBook extends Book {
    private String subject;

    public TextBook(String id, String title, String author, double price, int quantity, String subject) {
        super(id, title, author, price, quantity);
        this.subject = subject;
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    @Override
    public void displayInfo() {
        System.out.printf("TextBook - ID:%s, Title:%s, Author:%s, Price:%.2f, Qty:%d, Subject:%s%n",
                id, title, author, price, quantity, subject);
    }
}