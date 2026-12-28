package com.printxpress.app.activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.printxpress.app.R;
import com.printxpress.app.database.DBHelper;

public class ProfileActivity extends AppCompatActivity {

    TextView profileText;
    TextView backButton;
    Button logoutButton;
    BottomNavigationView bottomNavigation;

    DBHelper dbHelper;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        profileText = findViewById(R.id.profileText);
        backButton = findViewById(R.id.backButton);
        logoutButton = findViewById(R.id.logoutButton);
        bottomNavigation = findViewById(R.id.bottomNavigation);

        dbHelper = new DBHelper(this);
        userEmail = getIntent().getStringExtra("userEmail");

        backButton.setOnClickListener(v -> finish());

        loadProfile();

        logoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        bottomNavigation.setSelectedItemId(R.id.nav_profile);

        bottomNavigation.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_home) {
                Intent intent = new Intent(ProfileActivity.this, HomeActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_products) {
                Intent intent = new Intent(ProfileActivity.this, ProductActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_orders) {
                Intent intent = new Intent(ProfileActivity.this, OrderTrackingActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                return true;
            }

            return false;
        });
    }

    private void loadProfile() {

        if (userEmail == null) {
            profileText.setText(
                    "Name: Dewindi\n\n" +
                            "Email: tharushidewindi2003@gmail.com\n\n" +
                            "Phone: 0779645977\n\n" +
                            "Address: Kurunegala"
            );
            return;
        }

        Cursor cursor = dbHelper.getUserByEmail(userEmail);

        if (cursor.moveToFirst()) {
            String name = cursor.getString(1);
            String email = cursor.getString(2);
            String phone = cursor.getString(3);
            String address = cursor.getString(4);

            profileText.setText(
                    "Name: " + name +
                            "\n\nEmail: " + email +
                            "\n\nPhone: " + phone +
                            "\n\nAddress: " + address
            );
        } else {
            profileText.setText("User profile not found");
        }

        cursor.close();
    }
}