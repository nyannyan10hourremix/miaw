package org.example;

public class Product {
    String name;
    double price;
    int quantity;

    public Product (String name, double price, int quantity){
        this.name=name;
        this.price=price;
        this.quantity=quantity;
    }
    void printInfo(){
        System.out.println("Name of product: "+name);
        System.out.println("Price of product: "+price);
        System.out.println("Quantity of product: "+quantity);
    }
}
