package com.campus.shop.model;

// Task 4: package-private helper class
class PriceChecker {
    // Task 4: maximum allowed price
    static final double MAX_PRICE = 100000;

    // Task 4: check if price is valid
    static boolean isValidPrice(double price) {
        return price > 0 && price <= MAX_PRICE;
    }
}