package service;

public abstract class Borrowable {
    public abstract boolean borrow(int quantity);
    public abstract int getAvailableQuantity();
}
