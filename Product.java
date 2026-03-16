package dsa;

public class Product {

    int id;
    String name;
    double price;
    double rating;
    int stock;
    int orderCount;   // important for most ordered product

    public Product(int id, String name, double price, double rating, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.stock = stock;
        this.orderCount = 0;   // initially no orders
    }

    public void display() {
        System.out.println("ID: " + id +
                " Name: " + name +
                " Price: ₹" + price +
                " Rating: " + rating +
                " Stock: " + stock +
                " Orders: " + orderCount);
    }
}