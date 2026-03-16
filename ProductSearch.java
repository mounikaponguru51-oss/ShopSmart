package dsa;

public class ProductSearch {

    public static Product search(Product[] products, int id) {

        for(Product p : products) {
            if(p.id == id) {
                return p;
            }
        }

        return null;
    }
}