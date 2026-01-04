package com.pizzadeliverysystem.controller;

// 1. **Correct Imports**: These now point to the correct classes within your project.
import com.pizzadeliverysystem.model.CartItem;
import com.pizzadeliverysystem.model.Order;
import com.pizzadeliverysystem.util.CartManager;

import java.util.ArrayList;
import java.util.List;

/**
 * A controller responsible for handling the logic of creating an order.
 */
public class OrderController {

    /**
     * Creates a new Order from the items currently in the cart.
     * After creating the order, this method also clears the cart.
     *
     * @param address The customer's delivery address, retrieved from the UI.
     * @param phone   The customer's phone number, retrieved from the UI.
     * @return A new, complete Order object if successful, or null if the cart is empty.
     */
    public Order placeOrder(String address, String phone) {
        CartManager cartManager = CartManager.getInstance();

        // Check if the cart is empty before proceeding.
        if (cartManager.getItems().isEmpty()) {
            // It's important to handle this case to prevent creating empty orders.
            return null;
        }

        // Create a new, independent list of items for the order. This is good practice
        // as it decouples the finalized order from the (soon-to-be-cleared) cart.
        List<CartItem> itemsForOrder = new ArrayList<>(cartManager.getItems());

        // 2. **Correct Object Creation**: This now works perfectly because your corrected
        //    Order.java class has a matching constructor.
        Order newOrder = new Order(itemsForOrder, address, phone);

        // After the order object is successfully created, clear the cart for the next transaction.
        cartManager.clearCart();

        // Return the newly created order so the UI can use its details (like the Order ID).
        return newOrder;
    }

    /**
     * In a real-world application, you would add a method like this to
     * save the finalized order to a remote server or a local database.
     *
     * @param order The Order object to be saved.
     */
    public void saveOrderToDatabase(Order order) {
        // TODO: Implement logic to send the 'order' object to your backend API or
        // save it in a local SQLite/Room database.
        // For example:
        // ApiClient.getApiService().submitOrder(order).enqueue(...);
        System.out.println("Order " + order.getOrderId() + " is ready to be saved to the database.");
    }
}
