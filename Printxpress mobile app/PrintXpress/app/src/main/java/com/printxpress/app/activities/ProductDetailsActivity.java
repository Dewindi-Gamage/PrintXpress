package com.printxpress.app.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.app.R;

public class ProductDetailsActivity extends AppCompatActivity {

    TextView backButton, productNameText, priceText, totalText;
    EditText quantityInput, designInput;
    Spinner paperSpinner, sizeSpinner;
    Button calculateButton, addToCartButton, uploadArtworkButton;
    ImageView productImage;

    String productName, userEmail;
    int price;
    Uri artworkUri = null;

    ActivityResultLauncher<String> pickArtwork;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_details);

        backButton = findViewById(R.id.backButton);
        productNameText = findViewById(R.id.productNameText);
        priceText = findViewById(R.id.priceText);
        totalText = findViewById(R.id.totalText);
        quantityInput = findViewById(R.id.quantityInput);
        designInput = findViewById(R.id.designInput);
        paperSpinner = findViewById(R.id.paperSpinner);
        sizeSpinner = findViewById(R.id.sizeSpinner);
        calculateButton = findViewById(R.id.calculateButton);
        addToCartButton = findViewById(R.id.addToCartButton);
        uploadArtworkButton = findViewById(R.id.uploadArtworkButton);
        productImage = findViewById(R.id.productImage);

        userEmail = getIntent().getStringExtra("userEmail");
        productName = getIntent().getStringExtra("productName");
        price = getIntent().getIntExtra("price", 0);

        backButton.setOnClickListener(v -> finish());

        productNameText.setText(productName);
        priceText.setText("Price: Rs. " + price);

        setProductImage();

        String[] paperTypes = {"Glossy Paper", "Matte Paper", "Normal Paper"};
        String[] sizes = {"A4", "A3", "Custom Size"};

        paperSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, paperTypes));
        sizeSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, sizes));

        pickArtwork = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        artworkUri = uri;
                        uploadArtworkButton.setText("Artwork Selected");
                        Toast.makeText(this, "Artwork Uploaded", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        uploadArtworkButton.setOnClickListener(v -> pickArtwork.launch("image/*"));

        calculateButton.setOnClickListener(v -> calculateTotal());
        addToCartButton.setOnClickListener(v -> addToCart());
    }

    private void setProductImage() {
        if (productName.equals("Business Card")) {
            productImage.setImageResource(R.drawable.businesscard);
        } else if (productName.equals("Flyer")) {
            productImage.setImageResource(R.drawable.flyer);
        } else if (productName.equals("Poster")) {
            productImage.setImageResource(R.drawable.poster);
        } else if (productName.equals("Banner")) {
            productImage.setImageResource(R.drawable.banner);
        } else if (productName.equals("T-Shirt Printing")) {
            productImage.setImageResource(R.drawable.tshirt);
        } else if (productName.equals("Mug Printing")) {
            productImage.setImageResource(R.drawable.mug);
        }
    }

    private void calculateTotal() {
        String quantityText = quantityInput.getText().toString().trim();

        if (quantityText.isEmpty()) {
            quantityInput.setError("Enter quantity");
            return;
        }

        int quantity = Integer.parseInt(quantityText);
        int total = quantity * price;

        totalText.setText("Total: Rs. " + total);
    }

    private void addToCart() {
        String quantityText = quantityInput.getText().toString().trim();
        String designNote = designInput.getText().toString().trim();

        if (quantityText.isEmpty()) {
            quantityInput.setError("Enter quantity");
            return;
        }

        int quantity = Integer.parseInt(quantityText);
        int total = quantity * price;

        String paperType = paperSpinner.getSelectedItem().toString();
        String size = sizeSpinner.getSelectedItem().toString();
        String artwork = artworkUri != null ? artworkUri.toString() : "No artwork uploaded";

        Intent intent = new Intent(ProductDetailsActivity.this, CartActivity.class);
        intent.putExtra("userEmail", userEmail);
        intent.putExtra("productName", productName);
        intent.putExtra("quantity", quantity);
        intent.putExtra("total", total);
        intent.putExtra("designNote", designNote);
        intent.putExtra("paperType", paperType);
        intent.putExtra("size", size);
        intent.putExtra("artworkUri", artwork);

        startActivity(intent);

        Toast.makeText(this, "Added To Cart", Toast.LENGTH_SHORT).show();
    }
}