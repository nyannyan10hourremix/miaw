package org.example.service;

import org.example.model.Order;
import org.example.util.FileUtil;

//class for ordering
public class OrderService {

    public void processOrder(Order order) {

        //lambda expression
        new Thread(() -> {
            System.out.println("Processing...");
            try { //thread pausing for 2000 milliseconds ( 2 seconds ) to simulate slow operation
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Order processed!");
            //then saving order in files
            FileUtil.save("Order: " + order.getTotal());
            //starting the thread
        }).start();
    }
}
