package mode1;

public abstract class Product {
    protected int id;
    protected String name;
    protected double price;
    protected Category category;

    public Product(int id, String name, double price, Category category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public abstract double applyDiscount();

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}