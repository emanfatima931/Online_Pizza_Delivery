package com.pizzadeliverysystem.ui;

// The incorrect 'static' import has been completely removed.

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

// This is the ONLY 'R' import you should have.
// It correctly points to your project's resources.
import com.pizzadeliverysystem.R;


public class AdminOrdersActivity extends AppCompatActivity {

    private Button btnHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // This line correctly uses the R class from 'com.pizzadeliverysystem.R'
        setContentView(R.layout.admin_orders_activity);

        // This line also correctly uses the R class from 'com.pizzadeliverysystem.R'
        btnHome = findViewById(R.id.btnHome);

        // This logic is perfect.
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminOrdersActivity.this, MenuActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}
