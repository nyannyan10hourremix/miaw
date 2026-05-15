package org.example;

import java.util.ArrayList;

public class Store {
    ArrayList<Product> products = new ArrayList<>();
    void addProduct(Product product){
        products.add(product);
    }
    void printAll(){
        System.out.println("All products: ");
        for(Product p:products){
            p.printInfo();
        }
    }
}
