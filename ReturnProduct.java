package dsa;

public class ReturnProduct {

    public void returnItem(Product p) {

        p.stock++;

        System.out.println("Product returned successfully:");
        p.display();
    }
}