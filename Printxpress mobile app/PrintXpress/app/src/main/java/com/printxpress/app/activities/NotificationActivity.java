package com.printxpress.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.printxpress.app.R;

public class NotificationActivity extends AppCompatActivity {

    TextView notificationText;
    TextView backButton;
    BottomNavigationView bottomNavigation;

    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notification);

        notificationText = findViewById(R.id.notificationText);
        backButton = findViewById(R.id.backButton);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        userEmail = getIntent().getStringExtra("userEmail");

        backButton.setOnClickListener(v -> finish());

        notificationText.setText(
                "✓ Your order has been received.\n\n" +
                        "✓ 10% discount available on bulk flyer orders.\n\n" +
                        "✓ New poster designs are available.\n\n" +
                        "✓ Business card promotion ends soon.\n\n" +
                        "✓ Free delivery available for selected orders.\n\n" +
                        "✓ Thank you for choosing PrintXpress."
        );

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                Intent intent = new Intent(NotificationActivity.this, HomeActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_products) {
                Intent intent = new Intent(NotificationActivity.this, ProductActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_orders) {
                Intent intent = new Intent(NotificationActivity.this, OrderTrackingActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                Intent intent = new Intent(NotificationActivity.this, ProfileActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            return false;
        });
    }
}