package com.example.jaga;

public class Product {

    public String title;
    public String description;
    public int price;
    public int image;
    public int count = 0;

    public Product(String title, String description, int price, int image) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.image = image;
    }
}