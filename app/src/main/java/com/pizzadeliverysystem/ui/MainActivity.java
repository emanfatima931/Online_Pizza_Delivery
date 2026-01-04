package com.pizzadeliverysystem.ui;

import static android.os.Build.VERSION_CODES_FULL.R;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class MainActivity extends AppCompatActivity {

    // Controller, Firebase, aur Views ke liye variables
    private Button btnLogin, btnRegister;
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Firebase ko initialize karna (Realtime Firebase aur Authentication)
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        // Step 1: Check karna ke user pehle se login hai ya nahi
        if (mAuth.getCurrentUser() != null) {
            // Agar login hai, to usay foran us ke role ke mutabiq screen par bhej dein
            redirectUserBasedOnRole(mAuth.getCurrentUser().getUid());
        } else {
            // Agar login nahi hai, to welcome screen (activity_main) dikhayein
            setContentView(R);

            // Step 2: Buttons ko initialize karna (Controller ka hissa)
            // Ye IDs aap ki nayi XML file se li gayi hain
            btnLogin = findViewById(R);
            btnRegister = findViewById(R);

            // Step 3: Intent ka istemal kar ke doosri screens par bhejna (Controller logic)
            btnLogin.setOnClickListener(v -> {
                // Login button click hone par LoginActivity kholo
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            });

            btnRegister.setOnClickListener(v -> {
                // Register button click hone par RegisterActivity kholo
                startActivity(new Intent(MainActivity.this, RegisterActivity.class));
            });
        }
    }

    // Yeh function user ko us ke role ("Staff" ya "Customer") ke mutabiq redirect karta hai
    // Yeh Realtime Firebase se user ka role haasil karta hai
    private void redirectUserBasedOnRole(String userId) {
        // "users" node ke andar user ID se role fetch karna
        mDatabase.child("users").child(userId).child("role").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                String role = dataSnapshot.getValue(String.class);
                Intent intent;
                if (role != null) {
                    if (role.equals("Staff")) {
                        // Agar role "Staff" hai to AdminDashboardActivity par bhejo
                        intent = new Intent(MainActivity.this, AdminDashboardActivity.class);
                    } else { // "Customer"
                        // Agar role "Customer" hai to MenuActivity par bhejo
                        intent = new Intent(MainActivity.this, MenuActivity.class);
                    }
                } else {
                    // Agar role nahi milta to Login screen par bhej do
                    intent = new Intent(MainActivity.this, LoginActivity.class);
                    Toast.makeText(MainActivity.this, "Could not determine user role. Please log in again.", Toast.LENGTH_LONG).show();
                    mAuth.signOut(); // User ko sign out kar do
                }
                // Nayi screen kholo aur purani (MainActivity) ko band kar do
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                // Database error ki soorat mein bhi Login screen par bhej do
                Toast.makeText(MainActivity.this, "Database error: " + databaseError.getMessage(), Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
                finish();
            }
        });
    }
}
