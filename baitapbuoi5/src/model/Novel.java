package model;

public class Novel extends Book {
    private String genre;

    public Novel(String id, String title, String author, double price, int quantity, String genre) {
        super(id, title, author, price, quantity);
        this.genre = genre;
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    @Override
    public void displayInfo() {
        System.out.printf("Novel - ID:%s, Title:%s, Author:%s, Price:%.2f, Qty:%d, Genre:%s%n",
                id, title, author, price, quantity, genre);
    }
}