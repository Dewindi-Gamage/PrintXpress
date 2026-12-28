package com.printxpress.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.app.R;

public class CartActivity extends AppCompatActivity {

    TextView backButton;
    TextView productNameText;
    TextView quantityText;
    TextView designText;
    TextView totalText;

    Button checkoutButton;

    String userEmail;
    String productName;
    String designNote;

    int quantity;
    int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        backButton = findViewById(R.id.backButton);

        productNameText = findViewById(R.id.productNameText);
        quantityText = findViewById(R.id.quantityText);
        designText = findViewById(R.id.designText);
        totalText = findViewById(R.id.totalText);

        checkoutButton = findViewById(R.id.checkoutButton);

        userEmail = getIntent().getStringExtra("userEmail");
        productName = getIntent().getStringExtra("productName");
        designNote = getIntent().getStringExtra("designNote");

        quantity = getIntent().getIntExtra("quantity", 0);
        total = getIntent().getIntExtra("total", 0);

        backButton.setOnClickListener(v -> finish());

        if (productName == null) {
            productName = "No Product Selected";
        }

        if (designNote == null) {
            designNote = "-";
        }

        productNameText.setText("Product: " + productName);
        quantityText.setText("Quantity: " + quantity);
        designText.setText("Design Note: " + designNote);
        totalText.setText("Total: Rs. " + total);

        checkoutButton.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            CartActivity.this,
                            CheckoutActivity.class
                    );

            intent.putExtra("userEmail", userEmail);
            intent.putExtra("productName", productName);
            intent.putExtra("quantity", quantity);
            intent.putExtra("total", total);

            startActivity(intent);
        });
    }
}