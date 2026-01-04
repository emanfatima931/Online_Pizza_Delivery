// app/src/main/java/com/pizzadeliverysystem/ui/MenuActivity.java

package com.pizzadeliverysystem.ui;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pizzadeliverysystem.R;
import com.pizzadeliverysystem.ui.adapter.PizzaAdapter;


import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PizzaAdapter pizzaAdapter;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // 1. Initialize RecyclerView
        recyclerView = findViewById(R.id.rv_pizza_menu);



        // 3. Create and set the adapter

        // 4. Set the Layout Manager for the RecyclerView (e.g., a grid with 2 columns)
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        // 5. Attach the adapter to the RecyclerView
        recyclerView.setAdapter(pizzaAdapter);
    }
}
