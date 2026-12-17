package com.campus.shop.model;

// Task 5: Customer class reviewing Lessons 1-5
public class Customer {
    // Task 5: private fields (id and name are final)
    private final int id;
    private final String name;
    private int points;

    // Task 5: static counter and constant
    private static int totalCustomers = 0;
    public static final int MAX_POINTS = 1000;

    // Task 5: full constructor reusing addPoints
    public Customer(String name, int points) {
        totalCustomers++;
        this.id = totalCustomers;
        this.name = name;
        this.points = 0;
        addPoints(points);
    }

    // Task 5: short constructor calling full constructor
    public Customer(String name) {
        this(name, 0);
    }

    // Task 5: public getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    // Task 5: static getter for total customers
    public static int getTotalCustomers() {
        return totalCustomers;
    }

    // Task 5: add points with validation and cap at MAX_POINTS
    public void addPoints(int p) {
        if (p <= 0) return;
        points = points + p;
        if (points > MAX_POINTS) points = MAX_POINTS;
    }

    // Task 5: use points if valid
    public boolean usePoints(int p) {
        if (p > 0 && p <= points) {
            points -= p;
            return true;
        }
        return false;
    }

    // Task 5: format customer info
    public String toString() {
        return "C" + id + " " + name + " (" + points + " pts)";
    }
}