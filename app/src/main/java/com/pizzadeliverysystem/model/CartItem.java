package com.pizzadeliverysystem.model; // This line was auto-generated and is correct.

/**
 * A Model class that holds the data for a single item in the shopping cart.
 */
public class CartItem {

    // Private fields to store the data for one cart item.
    private String itemName;
    private int quantity;
    private double price; // This is the price for a SINGLE unit.

    /**
     * Constructor to create a new CartItem object.
     */
    public CartItem(String itemName, int quantity, double price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    // --- PUBLIC GETTER METHODS ---

    public String getItemName() {
        return this.itemName;
    }

    /**
     * Gets the quantity of this specific item. This method MUST exist.
     * @return An int representing the quantity.
     */
    public int getQuantity() {
        return this.quantity;
    }

    /**
     * Gets the price of a single unit of this item. This method MUST exist.
     * @return A double representing the single unit price.
     */
    public double getPrice() {
        return this.price;
    }
}
