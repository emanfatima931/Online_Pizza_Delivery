// app/src/main/java/com/pizzadeliverysystem/adapter/PizzaAdapter.java

package com.pizzadeliverysystem.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.pizzadeliverysystem.R;
import com.pizzadeliverysystem.model.PizzaItem; // Make sure you have this model class
import com.pizzadeliverysystem.ui.adapter.PizzaAdapter;

import java.util.Collections;
import java.util.List;

public class PizzaAdapter<PizzaItem> extends RecyclerView.Adapter<PizzaAdapter.PizzaViewHolder> {

    private List<PizzaItem> pizzaList;

    // Constructor to get the data
    public <PizzaItem> PizzaAdapter(List<PizzaItem> pizzaList) {
    }

    // This class holds the views for a single item (from item_pizza.xml)
    public static class PizzaViewHolder extends RecyclerView.ViewHolder {
        ImageView pizzaImage;
        TextView pizzaName;
        TextView pizzaPrice;
        Button addToCartButton;

        public PizzaViewHolder(@NonNull View itemView) {
            super(itemView);
            pizzaImage = itemView.findViewById(R.id.iv_pizza_image);
            pizzaName = itemView.findViewById(R.id.tv_pizza_name);
            pizzaPrice = itemView.findViewById(R.id.tv_pizza_price);
            addToCartButton = itemView.findViewById(R.id.btn_add_to_cart);
        }
    }

    // This method creates a new ViewHolder by inflating our item_pizza.xml layout
    @NonNull
    @Override
    public PizzaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pizza, parent, false);
        return new PizzaViewHolder(view);
    }

    // This method binds the actual data (a pizza's name, price) to the views
    @Override
    public void onBindViewHolder(@NonNull PizzaViewHolder holder, int position) {
        PizzaItem currentItem = pizzaList.get(position);

        // Handle the "Add to Cart" click for each item
        holder.addToCartButton.setOnClickListener(v -> {
            // Logic to add the 'currentItem' to the cart
            // For example, you could call a method in MenuActivity
        });
    }

    // This method returns the total number of items in our list
    @Override
    public int getItemCount() {
        return pizzaList.size();
    }
}
