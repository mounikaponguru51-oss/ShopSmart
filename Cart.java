package dsa;

import java.util.LinkedList;

public class Cart {

    LinkedList<Product> cart = new LinkedList<>();

    public void addToCart(Product p) {

        if(p.stock > 0) {
            cart.add(p);
            System.out.println(p.name + " added to cart");
        }
        else {
            System.out.println("Product out of stock");
        }
    }

    public void removeFromCart(int id) {

        for(Product p : cart) {

            if(p.id == id) {
                cart.remove(p);
                System.out.println(p.name + " removed from cart");
                return;
            }
        }

        System.out.println("Product not found in cart");
    }

    public void showCart() {

        if(cart.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        for(Product p : cart) {
            p.display();
        }
    }
}