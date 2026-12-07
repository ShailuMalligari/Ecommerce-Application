package com.ecommerce.product;

public class Book extends Product {
    private final String author;

    public Book(int id, String name, double price, int stock, String author) {
        super(id, name, price, stock);
        this.author = author;
    }

    public String getAuthor() { return author; }
    @Override
    public double calculateDiscount() { return getPrice() * 0.05; }
}
