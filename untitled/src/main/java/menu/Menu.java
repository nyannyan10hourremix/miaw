package menu;
import mode1.Cart;
import mode1.Order;
import service.OrderService;
import service.ProductService;

import java.util.Scanner;

public class Menu {
    private Scanner scanner = new Scanner(System.in);
    private ProductService productService;
    private Cart cart = new Cart();
    private OrderService orderservice = new OrderService;


    public Menu(ProductService productService) {
        this.productService = productService;
    }

    public void start() {
        while (true) {
            System.out.println("1. Show products");
            System.out.println("2. Sort products");
            System.out.println("3.Add to cart");
            System.out.println("4.Show cart");
            System.out.println("5.create order");
            System.out.println("0. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> productService.showProducts();
                case 2 -> productService.sortByPrice();
                case 0 -> System.exit(0);
                case 3 -> {
                    System.out.println("Enter product number:");
                    int index = scanner.nextInt();
                    cart.addProduct(productService.getAll().get(index - 1));
                }

                case 4 -> {
                    cart.getProducts().forEach(p -> System.out.println(p.getName()));
                }
                default -> throw new IllegalStateException("Unexpected value: " + choice);
            }
            case 5 -> {

                Order order = orderService.createOrder(cart);
                System.out.println("Order created!");
            }
        }
    }
}
