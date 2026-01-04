package com.pizzadeliverysystem.ui;

import static android.os.Build.VERSION_CODES.R;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button; // Import the Button class
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

// Import your R file

public class DealsActivity extends AppCompatActivity {

    // Declare the UI elements you want to interact with
    private Button viewCartButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. **CRUCIAL FIX:** Use the correct layout file name.
        // If your file is named "deals.xml", you must use R.layout.deals.
        setContentView(R);

        // 2. Find the "View Cart" button by its ID from the XML layout.
        // Your button's ID is "@+id/btn_view_cart".
        viewCartButton = findViewById(R);

        // 3. Set a click listener on the button to handle user taps.
        viewCartButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // This code will run when the "View Cart" button is clicked.

                // Create an Intent to open the CartActivity
                Intent intent = new Intent(DealsActivity.this, CartActivity.class);

                // Start the new activity
                startActivity(intent);
            }
        });

        // --- Future Enhancements ---
        // Here, you would typically find a RecyclerView,
        // create a list of Deal objects,
        // and set up an adapter to display them dynamically.
        // For now, the static layout from XML will be displayed.
    }
}
