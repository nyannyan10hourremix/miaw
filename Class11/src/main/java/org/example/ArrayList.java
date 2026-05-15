package org.example;
public class ArrayList {
    static void main() {
        java.util.ArrayList<String> shop = new java.util.ArrayList<>();
        shop.add("soap");
        shop.add("candy");
        shop.add("cheese");
        shop.add("milk");
        shop.add("banana");
        shop.add("bread");
        System.out.println(shop);
        System.out.println(shop.size());
        shop.remove(1); //index of value that u wanna remove
        System.out.println(shop);
        shop.set(2,"milkshake"); //replace
        shop.add("chocolate"); //add
        System.out.println(shop);
    }
}
