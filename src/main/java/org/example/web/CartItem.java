package org.example.web;

public class CartItem {
    private int bookId;
    private String bookName;
    private double unitPrice;
    private int quantity;

    public CartItem(int bookId, String bookName, double unitPrice, int quantity) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public int getBookId() { return bookId; }
    public String getBookName() { return bookName; }
    public double getUnitPrice() { return unitPrice; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getSubtotal() { return unitPrice * quantity; }
}