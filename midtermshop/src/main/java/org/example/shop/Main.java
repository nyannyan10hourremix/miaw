package org.example.shop;

import java.util.Scanner;
public class Main {
     static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Store store = new Store();
        int choice;
        do {
            System.out.println("/////Store Management System/////" );
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Sell product");
            System.out.println("4. Show total revenue");
            System.out.println("5. Update product name");
            System.out.println("6. Update product price");
            System.out.println("7. Increase product quantity");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter product ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter product mame: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();
                    if (price < 0) {
                        System.out.println("ERROR!!!! Price cannot be negative :/");
                        break;
                    }
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    Product product = new Product(id, name, price, quantity);
                    store.addProduct(product);
                    break;
                case 2:
                    store.showAllProducts();
                    break;
                case 3:
                    System.out.print("Enter product ID to sell: ");
                    int sellId = scanner.nextInt();
                    System.out.print("Enter quantity to sell: ");
                    int sellQuantity = scanner.nextInt();
                    store.sellProduct(sellId, sellQuantity);
                    break;
                case 4:
                    store.showRevenue();
                    break;
                case 5:
                    System.out.print("Enter product ID: ");
                    int nameId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine();
                    store.updateProductName(nameId, newName);
                    break;

                case 6:
                    System.out.print("Enter product ID: ");
                    int priceId = scanner.nextInt();
                    System.out.print("Enter new price: ");
                    double newPrice = scanner.nextDouble();
                    store.updateProductPrice(priceId, newPrice);
                    break;

                case 7:
                    System.out.print("Enter product ID: ");
                    int restockId = scanner.nextInt();
                    System.out.print("Enter amount to add: ");
                    int amount = scanner.nextInt();
                    store.restockProduct(restockId, amount);
                    break;

                case 8:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("ERROR!!!!! Invalid option! Try again!!!");
            }
        } while (choice != 8);
        scanner.close();
    }
}