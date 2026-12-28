package com.printxpress.app.activities;

import android.app.DatePickerDialog;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.printxpress.app.R;
import com.printxpress.app.database.DBHelper;

import java.util.Calendar;

public class OrderTrackingActivity extends AppCompatActivity {

    TextView backButton, orderDetailsText;
    Button cancelOrderButton, rescheduleButton, deleteOrderButton;
    EditText deleteOrderIdInput;

    DBHelper dbHelper;

    int latestOrderId = -1;
    String latestOrderStatus = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);

        backButton = findViewById(R.id.backButton);
        orderDetailsText = findViewById(R.id.orderDetailsText);
        cancelOrderButton = findViewById(R.id.cancelOrderButton);
        rescheduleButton = findViewById(R.id.rescheduleButton);
        deleteOrderButton = findViewById(R.id.deleteOrderButton);
        deleteOrderIdInput = findViewById(R.id.deleteOrderIdInput);

        dbHelper = new DBHelper(this);

        backButton.setOnClickListener(v -> finish());

        loadOrderHistory();

        cancelOrderButton.setOnClickListener(v -> cancelLatestOrder());
        rescheduleButton.setOnClickListener(v -> showDatePicker());
        deleteOrderButton.setOnClickListener(v -> deleteSelectedOrder());
    }

    private void loadOrderHistory() {
        Cursor cursor = dbHelper.getAllOrders();

        if (cursor == null || cursor.getCount() == 0) {
            orderDetailsText.setText("No orders found");
            latestOrderId = -1;
            latestOrderStatus = "";
            updateButtons();
            return;
        }

        StringBuilder builder = new StringBuilder();

        latestOrderId = -1;
        latestOrderStatus = "";

        while (cursor.moveToNext()) {
            int orderId = cursor.getInt(0);
            String product = cursor.getString(2);
            int quantity = cursor.getInt(3);
            double total = cursor.getDouble(4);
            String delivery = cursor.getString(5);
            String status = cursor.getString(6);
            String date = cursor.getString(7);

            builder.append("Order ID: ").append(orderId).append("\n");
            builder.append("Product: ").append(product).append("\n");
            builder.append("Quantity: ").append(quantity).append("\n");
            builder.append("Total: Rs. ").append(total).append("\n");
            builder.append("Delivery Type: ").append(delivery).append("\n");
            builder.append("Status: ").append(status).append("\n");
            builder.append("Order Date: ").append(date).append("\n");
            builder.append("-----------------------------\n\n");

            latestOrderId = orderId;
            latestOrderStatus = status;
        }

        orderDetailsText.setText(builder.toString());
        cursor.close();
        updateButtons();
    }

    private void updateButtons() {
        boolean canChange = latestOrderStatus.equals("Processing");

        cancelOrderButton.setEnabled(canChange);
        rescheduleButton.setEnabled(canChange);
    }

    private void cancelLatestOrder() {
        if (latestOrderId == -1) {
            Toast.makeText(this, "No order selected", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!latestOrderStatus.equals("Processing")) {
            Toast.makeText(this, "Cannot cancel after printing begins", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = dbHelper.cancelOrder(latestOrderId);

        if (success) {
            Toast.makeText(this, "Latest order cancelled", Toast.LENGTH_SHORT).show();
            loadOrderHistory();
        } else {
            Toast.makeText(this, "Cancel failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void showDatePicker() {
        if (latestOrderId == -1) {
            Toast.makeText(this, "No order selected", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!latestOrderStatus.equals("Processing")) {
            Toast.makeText(this, "Cannot reschedule after printing begins", Toast.LENGTH_SHORT).show();
            return;
        }

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String newDate = year + "-" + (month + 1) + "-" + dayOfMonth;
                    rescheduleLatestOrder(newDate);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }

    private void rescheduleLatestOrder(String newDate) {
        boolean success = dbHelper.rescheduleOrder(latestOrderId, newDate);

        if (success) {
            Toast.makeText(this, "Latest order rescheduled", Toast.LENGTH_SHORT).show();
            loadOrderHistory();
        } else {
            Toast.makeText(this, "Reschedule failed", Toast.LENGTH_SHORT).show();
        }
    }

    private void deleteSelectedOrder() {
        String orderIdText = deleteOrderIdInput.getText().toString().trim();

        if (orderIdText.isEmpty()) {
            deleteOrderIdInput.setError("Enter Order ID");
            return;
        }

        int orderId = Integer.parseInt(orderIdText);

        boolean success = dbHelper.deleteOrder(orderId);

        if (success) {
            Toast.makeText(this, "Order deleted", Toast.LENGTH_SHORT).show();
            deleteOrderIdInput.setText("");
            loadOrderHistory();
        } else {
            Toast.makeText(this, "Order ID not found", Toast.LENGTH_SHORT).show();
        }
    }
}