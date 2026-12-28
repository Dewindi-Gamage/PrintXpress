package com.printxpress.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.printxpress.app.R;

public class ProductActivity extends AppCompatActivity {

    TextView backButton;
    EditText searchInput;

    LinearLayout businessCardLayout, flyerLayout, posterLayout, bannerLayout, tshirtLayout, mugLayout;

    Button businessCardButton, flyerButton, posterButton, bannerButton, tshirtButton, mugButton, cartButton;

    BottomNavigationView bottomNavigation;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        userEmail = getIntent().getStringExtra("userEmail");

        backButton = findViewById(R.id.backButton);
        searchInput = findViewById(R.id.searchInput);

        businessCardLayout = findViewById(R.id.businessCardLayout);
        flyerLayout = findViewById(R.id.flyerLayout);
        posterLayout = findViewById(R.id.posterLayout);
        bannerLayout = findViewById(R.id.bannerLayout);
        tshirtLayout = findViewById(R.id.tshirtLayout);
        mugLayout = findViewById(R.id.mugLayout);

        businessCardButton = findViewById(R.id.businessCardButton);
        flyerButton = findViewById(R.id.flyerButton);
        posterButton = findViewById(R.id.posterButton);
        bannerButton = findViewById(R.id.bannerButton);
        tshirtButton = findViewById(R.id.tshirtButton);
        mugButton = findViewById(R.id.mugButton);
        cartButton = findViewById(R.id.cartButton);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        backButton.setOnClickListener(v -> finish());

        businessCardButton.setOnClickListener(v -> openDetails("Business Card", 500));
        flyerButton.setOnClickListener(v -> openDetails("Flyer", 1000));
        posterButton.setOnClickListener(v -> openDetails("Poster", 1500));
        bannerButton.setOnClickListener(v -> openDetails("Banner", 2500));
        tshirtButton.setOnClickListener(v -> openDetails("T-Shirt Printing", 1800));
        mugButton.setOnClickListener(v -> openDetails("Mug Printing", 1200));

        cartButton.setOnClickListener(v -> {
            Intent intent = new Intent(ProductActivity.this, CartActivity.class);
            intent.putExtra("userEmail", userEmail);
            startActivity(intent);
        });

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchProducts(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });

        bottomNavigation.setSelectedItemId(R.id.nav_products);

        bottomNavigation.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_home) {
                Intent intent = new Intent(ProductActivity.this, HomeActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_products) {
                return true;
            }

            if (item.getItemId() == R.id.nav_orders) {
                Intent intent = new Intent(ProductActivity.this, OrderTrackingActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            if (item.getItemId() == R.id.nav_profile) {
                Intent intent = new Intent(ProductActivity.this, ProfileActivity.class);
                intent.putExtra("userEmail", userEmail);
                startActivity(intent);
                return true;
            }

            return false;
        });
    }

    private void searchProducts(String keyword) {
        keyword = keyword.toLowerCase().trim();

        businessCardLayout.setVisibility(
                keyword.isEmpty() || "business card".contains(keyword) || "businesscard".contains(keyword)
                        ? View.VISIBLE : View.GONE);

        flyerLayout.setVisibility(
                keyword.isEmpty() || "flyer".contains(keyword)
                        ? View.VISIBLE : View.GONE);

        posterLayout.setVisibility(
                keyword.isEmpty() || "poster".contains(keyword)
                        ? View.VISIBLE : View.GONE);

        bannerLayout.setVisibility(
                keyword.isEmpty() || "banner".contains(keyword)
                        ? View.VISIBLE : View.GONE);

        tshirtLayout.setVisibility(
                keyword.isEmpty() || "t-shirt printing".contains(keyword) || "tshirt".contains(keyword) || "shirt".contains(keyword)
                        ? View.VISIBLE : View.GONE);

        mugLayout.setVisibility(
                keyword.isEmpty() || "mug printing".contains(keyword) || "mug".contains(keyword)
                        ? View.VISIBLE : View.GONE);
    }

    private void openDetails(String productName, int price) {
        Intent intent = new Intent(ProductActivity.this, ProductDetailsActivity.class);
        intent.putExtra("userEmail", userEmail);
        intent.putExtra("productName", productName);
        intent.putExtra("price", price);
        startActivity(intent);
    }
}