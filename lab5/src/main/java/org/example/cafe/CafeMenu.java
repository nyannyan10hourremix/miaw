package org.example.cafe;

public class CafeMenu {
    private String name;
    private double price;
    public CafeMenu(String name, double price){
        this.name = name;
        this.price = price;
    }
    public String getName(){
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public void serve(){
        System.out.println("Serving "+name);
    }
    public class PriceInfo {
        public void showPrice() {
            System.out.println(name + " costs $" + price);
        }
    }
    public void delete(){
        Coffee coffee = new Coffee(" ",0);
        coffee.setName(null);
        coffee.setPrice(0);
    }
}
