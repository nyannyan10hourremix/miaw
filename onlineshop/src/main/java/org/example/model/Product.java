package org.example.model;

import org.example.discount.Discountable;

//class defined by interface class Discountable
public class Product implements Discountable {

    //declaring new data: encapsulation. hiding data about name price etc
    private String name;
    private double price;
    private Category category;

    //creating constructor with declared data
    public Product(String name, double price, Category category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }
    //getters
    public String getName() { return name; }
    public double getPrice() { return price; }

    //method for applying discounts, which will always be same
    @Override //polymorphism, method from SUPER class
    public double applyDiscount(double price) {
        return price * 0.9;
    }
    //method for making all data to string and clearify the text
    @Override
    public String toString() {
        return name + " - " + price + " (" + category + ")";
    }

}
