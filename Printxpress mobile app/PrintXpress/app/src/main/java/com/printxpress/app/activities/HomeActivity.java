package com.printxpress.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.printxpress.app.R;

public class HomeActivity extends AppCompatActivity {

    TextView backButton;

    Button productsButton, profileButton, ordersButton, notificationsButton, designSupportButton;

    BottomNavigationView bottomNavigation;

    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        userEmail = getIntent().getStringExtra("userEmail");

        backButton = findViewById(R.id.backButton);

        productsButton = findViewById(R.id.productsButton);
        profileButton = findViewById(R.id.profileButton);
        ordersButton = findViewById(R.id.ordersButton);
        notificationsButton = findViewById(R.id.notificationsButton);
        designSupportButton = findViewById(R.id.designSupportButton);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        backButton.setOnClickListener(v -> showExitDialog());

        productsButton.setOnClickListener(v -> openProducts());
        profileButton.setOnClickListener(v -> openProfile());
        ordersButton.setOnClickListener(v -> openOrders());

        notificationsButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, NotificationActivity.class);
            intent.putExtra("userEmail", userEmail);
            startActivity(intent);
        });

        designSupportButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, DesignSupportActivity.class);
            intent.putExtra("userEmail", userEmail);
            startActivity(intent);
        });

        bottomNavigation.setSelectedItemId(R.id.nav_home);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                return true;
            }

            if (item.getItemId() == R.id.nav_products) {
                openProducts();
                return true;
            }

            if (item.getItemId() == R.id.nav_orders) {
                openOrders();
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                openProfile();
                return true;
            }

            return false;
        });
    }

    private void openProducts() {
        Intent intent = new Intent(HomeActivity.this, ProductActivity.class);
        intent.putExtra("userEmail", userEmail);
        startActivity(intent);
    }

    private void openOrders() {
        Intent intent = new Intent(HomeActivity.this, OrderTrackingActivity.class);
        intent.putExtra("userEmail", userEmail);
        startActivity(intent);
    }

    private void openProfile() {
        Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
        intent.putExtra("userEmail", userEmail);
        startActivity(intent);
    }

    private void showExitDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Exit App")
                .setMessage("Are you sure you want to exit PrintXpress?")
                .setPositiveButton("Yes", (dialog, which) -> finishAffinity())
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    public void onBackPressed() {
        showExitDialog();
    }
}