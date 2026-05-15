package service;


import mode1.Cart;
import mode1.Order;

public class OrderService {

    public Order createOrder(Cart cart) {
        return new Order(cart.getProducts());
    }
}
