package mode1;

public class Electronics extends Product {

    public Electronics(int id, String name, double price) {
        super(id, name, price, Category.ELECTRONICS);
    }

    @Override
    public double applyDiscount() {
        return price * 0.9;
    }
}