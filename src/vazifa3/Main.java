package vazifa3;

import java.util.HashSet;

public class Main {
    static void main() {

        Product p1 = new Product("Ali", 100.0);
        Product p2 = new Product("Ali", 100.0);
        Product p3 = new Product("Bekzod", 50.0);
        Product p4 = new Product("Dilshod", 150.0);
        Product p5 = new Product("Zafar", 88.0);


        HashSet<Product> products = new HashSet<>();
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);

        System.out.println(products.size());
    }
}
