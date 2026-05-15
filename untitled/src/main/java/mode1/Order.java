package mode1;
import mode1.Product;
import java.time.LocalDate;
import java.util.List;

public class Order {
    private List<Product> products;
    private LocalDate date;

    public Order(List<Product> products) {
        this.products = products;
        this.date = LocalDate.now();
    }

    class OrderItem {
        Product product;
    }
}
