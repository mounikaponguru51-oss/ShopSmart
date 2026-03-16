package dsa;

public class TopProduct {

    public static void mostOrdered(Product[] products) {

        Product top = products[0];

        for(Product p : products) {

            if(p.orderCount > top.orderCount) {
                top = p;
            }

        }

        System.out.println("\nMost Ordered Product:");
        top.display();
    }
}