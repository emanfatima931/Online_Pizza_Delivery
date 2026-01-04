package com.pizzadeliverysystem.controller;// 1. **FIXED**: Imports now point to the correct classes within your actual project.
import com.pizzadeliverysystem.model.CartItem;
import com.pizzadeliverysystem.util.CartManager;

/**
 * A controller class to interact with the Cart.
 * This acts as a bridge between the UI (like CartActivity) and the data logic (CartManager).
 */
public class CartController {

    // You can add a constructor if needed, but for this method, it's not necessary.
    // public CartController() { }

    /**
     * Calculates the grand total of all items in the cart.
     * This method correctly uses the CartManager and CartItem classes.
     * @return The grand total price as a double.
     */
    public double getTotalPrice() { // 3. **FIXED**: The method now correctly returns a double.
        // The 'total' variable must be a double to handle prices accurately.
        double total = 0.0;

        // The CartManager's getInstance() method gives us access to the cart.
        CartManager cartManager = CartManager.getInstance();

        // 2. **FIXED**: The calculation logic is now correct.
        // It loops through each item and multiplies its price by its quantity.
        for (CartItem item : cartManager.getItems()) {
            total += item.getPrice() * item.getQuantity();
        }

        return total;
    }

    // You can add other useful methods here, for example:
    /**
     * Adds a new item to the cart via the CartManager.
     * @param item The CartItem to add.
     */
    public void addItemToCart(CartItem item) {
        CartManager.getInstance().addItem(item);
    }

    /**
     * Clears all items from the cart.
     */
    public void clearCart() {
        CartManager.getInstance().clearCart();
    }
}
