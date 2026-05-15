package org.example.shop;

import java.util.ArrayList;

public class Store {
    private ArrayList<Product> products = new ArrayList<>();
    private double totalRevenue = 0;
    public void addProduct(Product product) {
        for (Product p : products) {
            if (p.getId() == product.getId()) {
                System.out.println("Product with this ID already exists.");
                return;
            }
        }
        products.add(product);
        System.out.println("Product added successfully.");
    }
    public void sellProduct(int id, int quantity) {
        for (Product p : products) {
            if (p.getId() == id) {
                if (p.getQuantity() >= quantity) {
                    p.decreaseQuantity(quantity);
                    double saleAmount = p.getPrice() * quantity;
                    totalRevenue += saleAmount;
                    System.out.println("Sale successful. Total: $" + saleAmount);
                } else {
                    System.out.println("Not enough stock.");
                }

                return;
            }
        }
        System.out.println("Product not found.");
    }
    public void updateProductName(int id, String newName) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setName(newName);
                System.out.println("Product name updated.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    public void updateProductPrice(int id, double newPrice) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.setPrice(newPrice);
                System.out.println("Product price updated.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    public void restockProduct(int id, int amount) {
        for (Product p : products) {
            if (p.getId() == id) {
                p.increaseQuantity(amount);
                System.out.println("Stock increased.");
                return;
            }
        }
        System.out.println("Product not found.");
    }
    public void showAllProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products) {
            p.displayProduct();
        }
    }
    public void showRevenue() {
        System.out.println("Total Revenue: $" + totalRevenue);
    }
}