package com.campus.shop.model;

public class Product {
    // Task 1: private fields (code and id are final)
    private final String code;
    private String name;
    private double price;
    private int stock;
    private String category;

    private static int totalProducts = 0;
    private final int id;

    // Task 1: public constants
    public static final double VAT = 0.07;
    public static final int LOW_STOCK = 5;
    public static final int MAX_STOCK = 500;

    // Task 2: full constructor reuses setters and restock
    public Product(String code, String name, double price, int stock, String category) {
        this.code = code;
        setName(name);
        setPrice(price);
        restock(stock);
        setCategory(category);
        totalProducts++;
        this.id = totalProducts;
    }


    public Product(String code, String name, double price) {
        this(code, name, price, 0, "General");


    }

    // Task 1: public getters
    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public int getId() {
        return id;
    }

    // Task 2 & Task 4: setters with validation using PriceChecker
    public void setPrice(double price) {
        if (PriceChecker.isValidPrice(price)) {
            this.price = price;
        }
    }

    public void setName(String name) {
        if (name != null && !name.isEmpty()) {
            this.name = name;
        }
    }

    public void setCategory(String category) {
        if (category != null) {
            this.category = category;
        }
    }

    public void printInfo() {
        System.out.println(code + " " + name + " - " + price + " THB (stock: " + stock + ")");
    }

    double totalValue() {
        return price * stock;
    }

    double priceWithVat() {
        return price * (1 + VAT);
    }

    boolean isLowStock() {
        return stock < LOW_STOCK;
    }

    // Task 2: behaviour methods for stock
    public boolean sell(int quantity) {
        if (quantity > 0 && quantity <= stock) {
            stock -= quantity;
            return true;
        }
        return false;
    }

    public void restock(int amount) {
        if (amount <= 0) return;
        stock = stock + amount;
        if (stock > MAX_STOCK) stock = MAX_STOCK;
    }

    public static int getTotalProducts() {
        return totalProducts;
    }

    public static Product cheaper(Product a, Product b) {
        if (b.price < a.price) return b;
        return a;
    }

}