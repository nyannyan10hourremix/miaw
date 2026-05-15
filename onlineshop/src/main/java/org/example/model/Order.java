package org.example.model;

import java.util.List;

public class Order {

    //creating a private list where we will save products
    private List<Product> products;

    //creating constructor
    public Order(List<Product> products) {
        this.products = products;
    }

    //creating method to show us our products
    public void showOrder() {

        //cycle for writing all our products that are in list
        for (Product p : products) {
            System.out.println(p);
        }
    }

    //method for finding out how much it all costs
    public double getTotal() {

        //creating double which is null right now but for calculating money
        double sum = 0;

        //cycle for calculating total sum using method from another class
        for (Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }

}
