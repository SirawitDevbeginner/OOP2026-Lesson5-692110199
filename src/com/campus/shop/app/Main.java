package com.campus.shop.app;

// Task 6: import model classes
import com.campus.shop.model.Customer;
import com.campus.shop.model.Product;
import com.campus.shop.model.Shop;

// Task 6: Main uses only the public API
public class Main {
    public static void main(String[] args) {
        // Task 6: create products (Bag starts with invalid negative price)
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", -250.0, 3, "Bags");

        // Task 6: print product count and fix Bag price
        System.out.println("Products created: " + Product.getTotalProducts());
        System.out.println("Bag price: " + p3.getPrice());
        p3.setPrice(250.0);
        System.out.println("Bag price: " + p3.getPrice());

        // Task 6: sell notebooks and print remaining stock
        System.out.println("Sold 25 notebooks: " + p1.sell(25));
        System.out.println("Sold 5 notebooks: " + p1.sell(5));
        System.out.println("Notebook stock: " + p1.getStock());

        // Task 6: create shop, add products, and print summary
        Shop s = new Shop("Campus Store");
        s.addProduct(p1);
        s.addProduct(p2);
        s.addProduct(p3);
        s.printSummary();

        // Task 6: create customers, add points, and print info
        Customer c1 = new Customer("Somchai", 120);
        Customer c2 = new Customer("Suda");
        c2.addPoints(1500);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println("Customers: " + Customer.getTotalCustomers());
    }
}