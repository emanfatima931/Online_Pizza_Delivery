package com.pizzadeliverysystem.util;

// This import must point to your CartItem model class.
import com.pizzadeliverysystem.model.CartItem;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages the user's shopping cart using the Singleton pattern.
 * This ensures that there is only one instance of the cart accessible
 * throughout the entire application.
 */
public class CartManager {

    private static CartManager instance;
    private final List<CartItem> cartItems;

    // A private constructor prevents other classes from creating new instances.
    private CartManager() {
        cartItems = new ArrayList<>();
    }

    /**
     * Provides the global, single instance of the CartManager.
     * It is "synchronized" to be thread-safe.
     * @return The one and only instance of CartManager.
     */
    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    /**
     * Adds a new item to the cart.
     * @param item The CartItem object to be added.
     */
    public void addItem(CartItem item) {
        cartItems.add(item);
    }

    /**
     * Returns the full list of items currently in the cart.
     * @return A List of CartItem objects.
     */
    public List<CartItem> getItems() {
        return this.cartItems;
    }

    /**
     * THIS IS THE CORRECT WAY TO CALCULATE THE TOTAL PRICE.
     * It iterates through all items in the cart and calculates the grand total.
     * @return The total price of all items as a double.
     */
    public double getTotalPrice() {
        double total = 0.0;
        for (CartItem item : this.cartItems) {
            // The logic is here: (item's single price) * (item's quantity)
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    /**
     * Clears all items from the cart. This is typically called after an
     * order has been successfully submitted.
     */
    public void clearCart() {
        cartItems.clear();
    }
}
