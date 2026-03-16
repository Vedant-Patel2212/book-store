package com.example.onlinebookstore

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "OnlineBookStore.db"
        private const val DATABASE_VERSION = 2 // Incremented version
        private const val TABLE_ORDERS = "orders"
        
        private const val COLUMN_ID = "order_id"
        private const val COLUMN_NAME = "customer_name"
        private const val COLUMN_PHONE = "phone_number"
        private const val COLUMN_ADDRESS = "address"
        private const val COLUMN_BOOKS = "books"
        private const val COLUMN_PRICE = "total_price"
        private const val COLUMN_STATUS = "payment_status"

        // Users table
        private const val TABLE_USERS = "users"
        private const val COLUMN_USER_ID = "id"
        private const val COLUMN_USERNAME = "username"
        private const val COLUMN_PASSWORD = "password"
        private const val COLUMN_IS_ADMIN = "is_admin"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createOrdersTable = ("CREATE TABLE " + TABLE_ORDERS + "("
                + COLUMN_ID + " TEXT PRIMARY KEY,"
                + COLUMN_NAME + " TEXT,"
                + COLUMN_PHONE + " TEXT,"
                + COLUMN_ADDRESS + " TEXT,"
                + COLUMN_BOOKS + " TEXT,"
                + COLUMN_PRICE + " REAL,"
                + COLUMN_STATUS + " TEXT" + ")")
        db.execSQL(createOrdersTable)

        val createUsersTable = ("CREATE TABLE " + TABLE_USERS + "("
                + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USERNAME + " TEXT UNIQUE,"
                + COLUMN_PASSWORD + " TEXT,"
                + COLUMN_IS_ADMIN + " INTEGER" + ")")
        db.execSQL(createUsersTable)

        // Insert Admin
        val adminValues = ContentValues()
        adminValues.put(COLUMN_USERNAME, "admin")
        adminValues.put(COLUMN_PASSWORD, "1234")
        adminValues.put(COLUMN_IS_ADMIN, 1)
        db.insert(TABLE_USERS, null, adminValues)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        if (oldVersion < 2) {
            val createUsersTable = ("CREATE TABLE " + TABLE_USERS + "("
                    + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                    + COLUMN_USERNAME + " TEXT UNIQUE,"
                    + COLUMN_PASSWORD + " TEXT,"
                    + COLUMN_IS_ADMIN + " INTEGER" + ")")
            db.execSQL(createUsersTable)

            val adminValues = ContentValues()
            adminValues.put(COLUMN_USERNAME, "admin")
            adminValues.put(COLUMN_PASSWORD, "1234")
            adminValues.put(COLUMN_IS_ADMIN, 1)
            db.insert(TABLE_USERS, null, adminValues)
        }
    }

    // User operations
    fun addUser(user: User): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_USERNAME, user.username)
        values.put(COLUMN_PASSWORD, user.password)
        values.put(COLUMN_IS_ADMIN, if (user.isAdmin) 1 else 0)
        val success = db.insert(TABLE_USERS, null, values)
        db.close()
        return success
    }

    fun checkUser(username: String, password: String): User? {
        val db = this.readableDatabase
        val cursor = db.query(TABLE_USERS, null, "$COLUMN_USERNAME=? AND $COLUMN_PASSWORD=?", arrayOf(username, password), null, null, null)
        var user: User? = null
        if (cursor.moveToFirst()) {
            user = User(
                username = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USERNAME)),
                password = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_PASSWORD)),
                isAdmin = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_ADMIN)) == 1
            )
        }
        cursor.close()
        db.close()
        return user
    }

    // Order operations
    fun addOrder(order: Order): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(COLUMN_ID, order.orderId)
        values.put(COLUMN_NAME, order.customerName)
        values.put(COLUMN_PHONE, order.phoneNumber)
        values.put(COLUMN_ADDRESS, order.address)
        values.put(COLUMN_BOOKS, order.books)
        values.put(COLUMN_PRICE, order.totalPrice)
        values.put(COLUMN_STATUS, order.paymentStatus)

        val success = db.insert(TABLE_ORDERS, null, values)
        db.close()
        return success
    }

    fun getAllOrders(): List<Order> {
        val orderList = mutableListOf<Order>()
        val db = this.readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_ORDERS", null)

        if (cursor.moveToFirst()) {
            do {
                val order = Order(
                    orderId = cursor.getString(0),
                    customerName = cursor.getString(1),
                    phoneNumber = cursor.getString(2),
                    address = cursor.getString(3),
                    books = cursor.getString(4),
                    totalPrice = cursor.getDouble(5),
                    paymentStatus = cursor.getString(6)
                )
                orderList.add(order)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return orderList
    }
}
