import java.util.*;
import java.util.function.Predicate;

class Product {
    String name;
    double price;
    boolean inStock;

    Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    public String toString() {
        return name + " - $" + price + " - " + (inStock ? "In Stock" : "Out of Stock");
    }
}

public class ProductMain {
    public static void main(String[] args) {
        List<Product> list = new ArrayList<>();

        list.add(new Product("Laptop", 900, true));
        list.add(new Product("Headphones", 35, true));

        Predicate<Product> isAffordable =
            p -> p.price < 50 && p.inStock;

        list.removeIf(p -> !isAffordable.test(p));

        for (Product p : list) {
            System.out.println(p);
        }
    }
}
