package com.pizzadeliverysystem.ui;

import static android.os.Build.VERSION_CODES_FULL.R;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;import android.widget.ProgressBar; // ProgressBar import karein
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;


import java.util.HashMap;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etPassword, etConfirmPassword;
    private RadioGroup rgUserRole;
    private Button btnRegister;
    private TextView tvLogin;
    private ProgressBar progressBar; // ProgressBar declare karein

    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R); // register.xml se link karein

        // Firebase instances
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        // Initialize views
        etName = findViewById(R);
        etEmail = findViewById(R);
        etPassword = findViewById(R);
        etConfirmPassword = findViewById(R);
        rgUserRole = findViewById(R);
        btnRegister = findViewById(R);
        tvLogin = findViewById(R);
        progressBar = findViewById(R); // ProgressBar initialize karein

        // Register button click listener
        btnRegister.setOnClickListener(v -> registerUser());

        // "Already have an account?" click listener
        tvLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        // --- Validations ---
        if (TextUtils.isEmpty(name)) {
            etName.setError("Full Name is required.");
            return;
        }
        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Email is required.");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Password is required.");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters long.");
            return;
        }
        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Passwords do not match.");
            return;
        }

        // --- UPDATED: Role selection check ---
        if (rgUserRole.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Please select a role (Staff or Customer).", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- UPDATED: Show progress bar ---
        progressBar.setVisibility(View.VISIBLE);
        btnRegister.setEnabled(false); // Button ko disable kar dein taake dobara click na ho

        // Create user with email and password
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser firebaseUser = mAuth.getCurrentUser();
                        if (firebaseUser != null) {
                            String userId = firebaseUser.getUid();
                            saveUserInformation(userId, name, email);
                        }
                    } else {
                        // --- UPDATED: Hide progress bar on failure ---
                        progressBar.setVisibility(View.GONE);
                        btnRegister.setEnabled(true);
                        Toast.makeText(RegisterActivity.this, "Registration failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void saveUserInformation(String userId, String name, String email) {
        // Get selected role
        int selectedRoleId = rgUserRole.getCheckedRadioButtonId();
        RadioButton selectedRadioButton = findViewById(selectedRoleId);
        String role = selectedRadioButton.getText().toString(); // "Staff" or "Customer"

        // Create a user map to save in Realtime Database
        HashMap<String, Object> userMap = new HashMap<>();
        userMap.put("uid", userId);
        userMap.put("name", name);
        userMap.put("email", email);
        userMap.put("role", role);

        // Save user info under "users" node with their UID
        mDatabase.child("users").child(userId).setValue(userMap)
                .addOnSuccessListener(aVoid -> {
                    // --- UPDATED: Hide progress bar on success ---
                    progressBar.setVisibility(View.GONE);
                    btnRegister.setEnabled(true);

                    Toast.makeText(RegisterActivity.this, "Registration successful!", Toast.LENGTH_SHORT).show();
                    // Redirect to login or main activity
                    Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                    startActivity(intent);
                    finish();
                })
                .addOnFailureListener(e -> {
                    // --- UPDATED: Hide progress bar on failure ---
                    progressBar.setVisibility(View.GONE);
                    btnRegister.setEnabled(true);
                    Toast.makeText(RegisterActivity.this, "Failed to save user data: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
