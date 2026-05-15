package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Store store = new Store();
        System.out.println("How many products u wanna add: ");
        int n = sc.nextInt();
        sc.nextLine();
        for(int i=0; i<n;i++){
            System.out.println("Enter the name of item: "+(i+1));
            String name = sc.nextLine();
            System.out.println("Enter the price of item: ");
            double price = sc.nextDouble();
            System.out.println("Enter the quantity of item: ");
            int quantity = sc.nextInt();
            Product product = new Product(name, price, quantity);
            store.addProduct(product);
        }
        store.printAll();
    }
}
