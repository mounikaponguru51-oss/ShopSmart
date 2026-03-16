package dsa;

public class ShopSmartMain {

    public static void main(String[] args) {

        Product p1 = new Product(1,"Laptop",60000,4.5,5);
        Product p2 = new Product(2,"Phone",25000,4.2,4);
        Product p3 = new Product(3,"Headphones",2000,4.0,3);
        Product p4 = new Product(4,"Keyboard",1500,3.8,6);

        Product[] products = {p1,p2,p3,p4};

        System.out.println("Searching Product with ID 2");

        Product result = ProductSearch.search(products,2);

        if(result != null)
            result.display();
        else
            System.out.println("Product not found");


        Cart cart = new Cart();

        cart.addToCart(p1);
        cart.addToCart(p3);

        System.out.println("\nCart Items:");
        cart.showCart();

        cart.removeFromCart(3);

        System.out.println("\nCart After Removal:");
        cart.showCart();


        OrderQueue order = new OrderQueue();

        order.placeOrder(p1);
        order.placeOrder(p1);
        order.placeOrder(p1);

        order.placeOrder(p2);

        System.out.println("\nTracking Orders:");
        order.trackOrder();


        ReturnProduct rp = new ReturnProduct();

        System.out.println("\nReturning Product:");
        rp.returnItem(p1);


        TopProduct.mostOrdered(products);

    }
}