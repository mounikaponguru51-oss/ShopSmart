package dsa;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {

    Queue<Product> orders = new LinkedList<>();

    public void placeOrder(Product p) {

        if(p.stock <= 0) {
            System.out.println("Product out of stock");
            return;
        }

        orders.add(p);
        p.stock--;
        p.orderCount++;

        System.out.println(p.name + " order placed");

        if(p.stock < 3) {
            System.out.println("⚠ Low Stock Alert: " + p.name + " stock is " + p.stock);
        }
    }

    public void trackOrder() {

        if(orders.isEmpty()) {
            System.out.println("No orders to track");
            return;
        }

        System.out.println("Orders in processing:");

        for(Product p : orders) {
            p.display();
        }
    }
}