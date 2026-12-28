package com.printxpress.app.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.app.R;

public class DesignSupportActivity extends AppCompatActivity {

    TextView backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_design_support);

        backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());
    }
}