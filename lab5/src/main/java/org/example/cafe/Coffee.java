package org.example.cafe;
public class Coffee extends CafeMenu {
    public Coffee(String name, double price){
        super(name,price);
    }
    public void serve() {
        System.out.println("Serving coffee - " + getName());
    }
}
