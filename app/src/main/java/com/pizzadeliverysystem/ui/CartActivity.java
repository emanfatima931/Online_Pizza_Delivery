package com.pizzadeliverysystem.ui;

import static android.os.Build.VERSION_CODES.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Import Button
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;



public class CartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Link your XML layout file for this activity
        //    (Assumes you have a file named 'activity_cart.xml')
        setContentView(R);

        // 2. Find the "Confirm Order" button from your layout
        //    (Assumes the button has the ID 'btn_confirm_order')
        Button confirmButton = findViewById(R);

        // 3. Set a click listener to handle the button press
        confirmButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This is the correct place to start the next activity
                onConfirmOrderClick();
            }
        });
    }

    /**
     * This method handles the logic for confirming an order.
     */
    private void onConfirmOrderClick() {
        // Here you would typically save the order to a database or process payment

        // Then, navigate to the Order Detail screen
        Intent intent = new Intent(CartActivity.this, OrderDetailActivity.class);
        startActivity(intent);

        // Optionally, finish this activity if the user shouldn't return to the cart
        // finish();
    }
}
