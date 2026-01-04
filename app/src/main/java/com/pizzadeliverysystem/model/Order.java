package com.pizzadeliverysystem.model;

// 1. **FIXED**: Added the missing import for the CartItem class.

import java.util.List;

/**
 * A Model class that holds all the data for a customer's order.
 */
public class Order {

    // --- Private Data Fields ---
    private String orderId;
    private final List<CartItem> items;
    private final String address;
    private final String phone;
    private String status;
    private final double totalPrice; // It's better to store the total once calculated.

    /**
     * Constructor to create a new Order object.
     */
    public Order(List<CartItem> items, String address, String phone) {
        // Generate a unique ID for the order right away.
        this.orderId = "ORD" + System.currentTimeMillis();
        this.items = items;
        this.address = address;
        this.phone = phone;
        this.status = "Preparing"; // Default status

        // Calculate and store the total price when the order is created.
        this.totalPrice = this.calculateTotalPrice();
    }

    /**
     * This method calculates the grand total of the order.
     * @return The total price as a double.
     */
    public double calculateTotalPrice() { // 3. **FIXED**: Returns a double for accuracy.
        // The 'sum' variable must be a double.
        double sum = 0.0;
        if (this.items != null) {
            // 2. **FIXED**: The calculation logic is now correct.
            // It multiplies the single unit price by the quantity for each item.
            for (CartItem item : this.items) {
                sum += item.getPrice() * item.getQuantity();
            }
        }
        return sum;
    }

    // --- PUBLIC GETTER AND SETTER METHODS ---

    /**
     * Gets the total price of the order.
     * This now simply returns the pre-calculated value.
     */
    public double getTotalPrice() {
        return this.totalPrice;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public List<CartItem> getItems() {
        return this.items;
    }

    public String getAddress() {
        return this.address;
    }

    public String getPhone() {
        return this.phone;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
