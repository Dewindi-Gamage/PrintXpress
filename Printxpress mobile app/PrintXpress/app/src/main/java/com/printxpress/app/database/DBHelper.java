package com.printxpress.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "PrintXpress.db";
    private static final int DATABASE_VERSION = 5;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "email TEXT UNIQUE, " +
                "phone TEXT, " +
                "address TEXT, " +
                "password TEXT)");

        db.execSQL("CREATE TABLE products (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "category TEXT, " +
                "price REAL, " +
                "description TEXT)");

        db.execSQL("CREATE TABLE orders (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id INTEGER, " +
                "product_name TEXT, " +
                "quantity INTEGER, " +
                "total_price REAL, " +
                "delivery_type TEXT, " +
                "status TEXT, " +
                "order_date TEXT)");

        insertSampleProducts(db);
        insertDefaultUser(db);
    }

    private void insertSampleProducts(SQLiteDatabase db) {
        db.execSQL("INSERT INTO products (name, category, price, description) VALUES " +
                "('Business Card', 'Cards', 500, 'High quality business card printing')," +
                "('Flyer', 'Marketing', 1000, 'A4 flyer printing for promotions')," +
                "('Poster', 'Posters', 1500, 'Colour poster printing')," +
                "('Banner', 'Outdoor', 2500, 'Large banner printing')," +
                "('T-Shirt Printing', 'Merchandise', 1800, 'Custom t-shirt printing')," +
                "('Mug Printing', 'Merchandise', 1200, 'Personalized mug printing')");
    }

    private void insertDefaultUser(SQLiteDatabase db) {
        db.execSQL("INSERT INTO users (name, email, phone, address, password) VALUES " +
                "('Dewindi', 'tharushidewindi2003@gmail.com', '0779645977', 'Kurunegala', '123456')");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS users");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS orders");
        onCreate(db);
    }

    public boolean registerUser(String name, String email, String phone, String address, String password) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("email", email);
        values.put("phone", phone);
        values.put("address", address);
        values.put("password", password);

        long result = db.insert("users", null, values);
        return result != -1;
    }

    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email = ?",
                new String[]{email}
        );

        boolean exists = cursor.getCount() > 0;
        cursor.close();

        return exists;
    }

    public boolean checkUserLogin(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM users WHERE email = ? AND password = ?",
                new String[]{email, password}
        );

        boolean success = cursor.getCount() > 0;
        cursor.close();

        return success;
    }

    public int getUserId(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT id FROM users WHERE email = ?",
                new String[]{email}
        );

        int userId = 1;

        if (cursor.moveToFirst()) {
            userId = cursor.getInt(0);
        }

        cursor.close();
        return userId;
    }

    public Cursor getUserByEmail(String email) {
        SQLiteDatabase db = this.getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM users WHERE email = ?",
                new String[]{email}
        );
    }

    public Cursor getAllProducts() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM products", null);
    }

    public boolean placeOrder(int userId, String productName, int quantity, double totalPrice,
                              String deliveryType, String status, String orderDate) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("product_name", productName);
        values.put("quantity", quantity);
        values.put("total_price", totalPrice);
        values.put("delivery_type", deliveryType);
        values.put("status", status);
        values.put("order_date", orderDate);

        long result = db.insert("orders", null, values);
        return result != -1;
    }

    public Cursor getAllOrders() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM orders", null);
    }

    public boolean updateOrderStatus(int orderId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("status", newStatus);

        int result = db.update(
                "orders",
                values,
                "id = ?",
                new String[]{String.valueOf(orderId)}
        );

        return result > 0;
    }

    public boolean cancelOrder(int orderId) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("status", "Cancelled");

        int result = db.update(
                "orders",
                values,
                "id = ? AND status = ?",
                new String[]{String.valueOf(orderId), "Processing"}
        );

        return result > 0;
    }

    public boolean rescheduleOrder(int orderId, String newDate) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("order_date", newDate);

        int result = db.update(
                "orders",
                values,
                "id = ? AND status = ?",
                new String[]{String.valueOf(orderId), "Processing"}
        );

        return result > 0;
    }

    public boolean deleteOrder(int orderId) {
        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                "orders",
                "id = ?",
                new String[]{String.valueOf(orderId)}
        );

        return result > 0;
    }
}