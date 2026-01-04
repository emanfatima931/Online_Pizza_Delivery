package com.pizzadeliverysystem.ui;

import static android.os.Build.VERSION_CODES_FULL.R;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;import android.widget.TextView;
import android.widget.Toast; // Import Toast for user feedback
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


// import com.pizzadeliverysystem.model.Order; // You would create an Order model class
// import com.pizzadeliverysystem.service.OrderService; // You would create an OrderService

public class OrderDetailActivity extends AppCompatActivity {

    // 1. Declare UI elements from your XML
    private TextView txtOrderID, txtOrderDate, txtOrderStatus, txtOrderETA;
    private TextView txtCustomerName, txtCustomerAddress, txtCustomerPhone;
    private TextView txtTotalAmount;
    private Button btnCheckStatus;

    // private OrderService orderService; // For a real app

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 2. CRITICAL: Set the content view to your layout file
        setContentView(R);

        // 3. Initialize your UI elements by finding them by their ID
        initializeViews();

        // In a real app, you would have a service to fetch data
        // this.orderService = new OrderService();

        // 4. Get the Order ID passed from the previous activity
        // We will simulate this for now.
        // Intent intent = getIntent();
        // String orderId = intent.getStringExtra("ORDER_ID");
        String simulatedOrderId = "#1"; // Simulating received ID

        // 5. Load the order details into the UI
        loadOrderData(simulatedOrderId);

        // 6. Set a click listener for the button
        btnCheckStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This code runs when the button is clicked
                Toast.makeText(OrderDetailActivity.this, "Checking for order status updates...", Toast.LENGTH_SHORT).show();
                // In a real app, you would make a network call here to get the latest status
                // and then update the txtOrderStatus TextView.
            }
        });
    }

    /**
     * A helper method to keep onCreate clean by linking all views.
     */
    private void initializeViews() {
        txtOrderID = findViewById(R);
        txtOrderDate = findViewById(R);
        txtOrderStatus = findViewById(R);
        txtOrderETA = findViewById(R);
        txtCustomerName = findViewById(R);
        txtCustomerAddress = findViewById(R);
        txtCustomerPhone = findViewById(R);
        txtTotalAmount = findViewById(R);
        btnCheckStatus = findViewById(R);
    }

    /**
     * In a real app, this method would fetch order details from a service or database
     * using the orderId and then populate the TextViews.
     * For now, it just populates the views with the data from your XML to show how it's done.
     * @param orderId The ID of the order to display.
     */
    private void loadOrderData(String orderId) {
        // This is where you would use the 'orderId' to get a full Order object
        // Order order = orderService.getOrderById(orderId);

        // We will just use the hardcoded values from your XML as an example
        // if (order != null) {
        //    txtOrderID.setText(order.getId());
        //    txtOrderDate.setText("Placed on: " + order.getDate());
        //    ... and so on for all other fields
        // }

        // --- Simulating with your static data ---
        txtOrderID.setText("Order " + orderId);
        txtOrderDate.setText("Placed on: 20 Nov 2025");
        txtOrderStatus.setText("Status: Preparing");
        txtOrderETA.setText("Estimated Time: 25 min");
        txtCustomerName.setText("Ayesha");
        txtCustomerAddress.setText("House #12, Street 4, Lahore");
        txtCustomerPhone.setText("0300-1234567");
        txtTotalAmount.setText("Rs. 1500");
    }
}
