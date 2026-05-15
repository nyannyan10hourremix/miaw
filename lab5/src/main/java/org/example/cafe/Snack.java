package org.example.cafe;

public class Snack extends CafeMenu{
    public Snack (String name, double price){
        super(name,price);
    }
    public void serve(){
        System.out.println("Serving snack - "+getName());
    }
}
