import java.lang.*;
import java.util.*;

// Product class implementing Comparable
class Product implements Comparable<Product> {
    int id;
    String name;
    double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Comparable → sort by price
    @Override
    public int compareTo(Product p) {
        return Double.compare(this.price, p.price);
    }

    @Override
    public String toString() {
        return id + " " + name + " ₹" + price;
    }
}

// Comparator → sort by name
class NameComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        return p1.name.compareTo(p2.name);
    }
}

public class ProductDemo {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product(101, "Laptop", 55000));
        products.add(new Product(102, "Headphones", 2000));
        products.add(new Product(103, "Smartphone", 30000));
        products.add(new Product(104, "Monitor", 12000));

        System.out.println("Sorting by Price (Comparable):");
        Collections.sort(products);
        for (Product p : products) {
            System.out.println(p);
        }

        System.out.println("\nSorting by Name (Comparator):");
        Collections.sort(products, new NameComparator());
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
