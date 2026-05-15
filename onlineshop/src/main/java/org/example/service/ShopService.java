package org.example.service;

import org.example.model.*;
import org.example.util.InputUtil;
import org.example.exception.InvalidInputException;

import java.util.*;
//service class with all info that user will see
public class ShopService {
    //creating private lists:
    //first Array with products
    private List<Product> products = new ArrayList<>();
    //second is also Array but its cart
    private List<Product> cart = new ArrayList<>();
    //third is Map with stats
    private Map<String, Integer> stats = new HashMap<>();

    //method for adding new items
    public ShopService() {
        //each has their own name, price and category
        products.add(new Product("Phone", 500, Category.ELECTRONICS));
        products.add(new Product("T-Shirt", 20, Category.CLOTHING));
        products.add(new Product("Chocolate", 5, Category.FOOD));
    }

    //method for STARTING the program
    public void start() {
        while (true) {
            //adding name for user ( STILL IN BETA FUTURE UPDATES )
            User user = new User("new user");
            user.showInfo();

            //then showing us interactive menu where we can choose what we wanna do
            System.out.println("˙⋆✮ Shop Menu: ✩‧₊˚ ");
            System.out.println("1. Show all items");
            System.out.println("2. Add to cart");
            System.out.println("3. Place an order");
            System.out.println("4. Show your cart");
            System.out.println("5. Exit");

            //declaring empty data integer type
            int choice;

            //predicting errors using try-catch
            try {
                choice = InputUtil.getInt();
            } catch (InvalidInputException e) {
                System.err.println("Invalid input! Please enter a number.");
                //if its not integer then it will show error
                continue;
            }

            //using switch-case to work with choices
            switch (choice) {
                case 1: //just showing items that we have
                    showProducts();
                    break;
                case 2: //adding to cart an item
                    addToCart();
                    break;
                case 3: //placing an order of what user added to cart
                    checkout();
                    break;
                case 4: //showing user's cart
                    showStats();
                    break;
                case 5: //exit
                    System.out.println("Goodbye! Have a good day =) ");
                    System.exit(5);
                    break;
                default: //in case if entered number is not in the choice list
                    System.err.println("Enter a valid option!");
            }
        }
    }
    //method to show our items
    private void showProducts() {
        products.sort(Comparator.comparing(Product::getPrice));
        //cycle for showing all items and price with discounts
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            double discounted = p.applyDiscount(p.getPrice());
            //showing item's name, price and price with discount
            System.out.println((i +1)+ ": " + p.getName() +
                    " | Price: " + p.getPrice() +
                    " | Price with discount: " + discounted);
        }
    }
    //method to add a product to a cart
    private void addToCart() {
        //first we show all our items
        showProducts();
        //then user should enter an index of item that user want to add
        System.out.print("Choose index of item: ");
        //declaring new empty data integer
        int index;
        //try-catch if user will enter not index that exists or not even a number
        try {
            index = InputUtil.getInt()-1;
        } catch (InvalidInputException e) {
            //returning to menu if its error
            System.err.println("Invalid input! Returning to menu.");
            return;
        }
        //index should be bigger than zero and smaller than all items
        if (index >= 0 && index < products.size()) {
            Product p = products.get(index);
            //if everything is alright adding to cart
            cart.add(p);
            stats.put(p.getName(), stats.getOrDefault(p.getName(), 0) + 1);
            System.out.println(p.getName() + " added to cart!");
        } else {
            System.err.println("Invalid index!");
        }
    }
    //method to buy all products that are in your cart
    private void checkout() {
        //predicting error using if
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }
        //if its not empty, showing total sum of purchase
        Order order = new Order(cart);
        order.showOrder();
        System.out.println("Total: " + order.getTotal());
        //when proccess is over clearing cart
        new OrderService().processOrder(order);
        cart.clear();
    }
    //showing your cart
    private void showStats() {
        if (stats.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        //if its not empty just show
        System.out.println("Your cart: ");
        stats.forEach((a, b) -> System.out.println(a + ": " + b));
    }
}
