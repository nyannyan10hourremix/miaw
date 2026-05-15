package org.example.cafe;

public class Info {
    static void main() {
        Coffee coffee1 = new Coffee("Latte", 4.50);
        Snack snack1 = new Snack("Donut", 2.75);
        coffee1.serve();
        snack1.serve();
        CafeMenu.PriceInfo coffeePrice = coffee1.new PriceInfo();
        CafeMenu.PriceInfo snackPrice = snack1.new PriceInfo();
        coffeePrice.showPrice();
        snackPrice.showPrice();
        double total = coffee1.getPrice() + snack1.getPrice();
        System.out.println("Total price: $" + total);
    }
}
