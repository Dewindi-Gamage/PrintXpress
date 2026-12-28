package com.printxpress.app.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.app.R;
import com.printxpress.app.database.DBHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    TextView backButton;
    TextView orderSummaryText;

    RadioButton pickupRadio;
    RadioButton deliveryRadio;

    Button placeOrderButton;

    DBHelper dbHelper;

    String userEmail;
    String productName;

    int quantity;
    int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        backButton = findViewById(R.id.backButton);
        orderSummaryText = findViewById(R.id.orderSummaryText);

        pickupRadio = findViewById(R.id.pickupRadio);
        deliveryRadio = findViewById(R.id.deliveryRadio);

        placeOrderButton = findViewById(R.id.placeOrderButton);

        dbHelper = new DBHelper(this);

        userEmail = getIntent().getStringExtra("userEmail");
        productName = getIntent().getStringExtra("productName");

        quantity = getIntent().getIntExtra("quantity", 0);
        total = getIntent().getIntExtra("total", 0);

        backButton.setOnClickListener(v -> finish());

        orderSummaryText.setText(
                "Product: " + productName +
                        "\n\nQuantity: " + quantity +
                        "\n\nTotal: Rs. " + total
        );

        placeOrderButton.setOnClickListener(v -> placeOrder());
    }

    private void placeOrder() {

        String deliveryType;

        if (pickupRadio.isChecked()) {
            deliveryType = "Pickup";
        } else if (deliveryRadio.isChecked()) {
            deliveryType = "Delivery";
        } else {
            Toast.makeText(
                    this,
                    "Please select Pickup or Delivery",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String orderDate =
                new SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                ).format(new Date());

        int userId = dbHelper.getUserId(userEmail);

        boolean success = dbHelper.placeOrder(
                userId,
                productName,
                quantity,
                total,
                deliveryType,
                "Processing",
                orderDate
        );

        if (success) {

            Toast.makeText(
                    this,
                    "Order Placed Successfully",
                    Toast.LENGTH_SHORT
            ).show();

            Intent intent =
                    new Intent(
                            CheckoutActivity.this,
                            OrderTrackingActivity.class
                    );

            intent.putExtra("userEmail", userEmail);

            startActivity(intent);
            finish();

        } else {

            Toast.makeText(
                    this,
                    "Failed To Place Order",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}