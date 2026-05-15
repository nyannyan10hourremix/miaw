package menu;

import mode1.Electronics;
import repopsitoy.ProductRepository;
import service.ProductService;

public class Main {
    public static void main(String[] args) {

        ProductRepository repo = new ProductRepository();
        ProductService service = new ProductService(repo);

        service.addProduct(new Electronics(1, "Laptop", 1000));
        service.addProduct(new Electronics(2, "Phone", 500));

        Menu menu = new Menu(service);
        menu.start();
    }
}