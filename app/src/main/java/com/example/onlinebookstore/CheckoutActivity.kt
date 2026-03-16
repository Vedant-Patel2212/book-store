package com.example.onlinebookstore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.textfield.TextInputEditText
import java.util.Locale
import kotlin.random.Random

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        val toolbar = findViewById<MaterialToolbar>(R.id.checkoutToolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val totalPrice = CartManager.getTotalPrice()
        findViewById<TextView>(R.id.checkoutTotalPrice).text = String.format(Locale.getDefault(), "Total Amount: ₹%.2f", totalPrice)

        val etFullName = findViewById<TextInputEditText>(R.id.etFullName)
        val etPhoneNumber = findViewById<TextInputEditText>(R.id.etPhoneNumber)
        val etAddress = findViewById<TextInputEditText>(R.id.etAddress)
        val etCity = findViewById<TextInputEditText>(R.id.etCity)
        val etPincode = findViewById<TextInputEditText>(R.id.etPincode)
        val btnPayNow = findViewById<Button>(R.id.payNowButton)

        btnPayNow.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val phone = etPhoneNumber.text.toString().trim()
            val address = etAddress.text.toString().trim()
            val city = etCity.text.toString().trim()
            val pincode = etPincode.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty() || city.isEmpty() || pincode.isEmpty()) {
                Toast.makeText(this, "Please fill all details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simulate Payment
            Toast.makeText(this, "Payment Successful", Toast.LENGTH_SHORT).show()

            // Generate Order ID
            val orderId = "ORD" + Random.nextInt(10000, 99999)
            val fullAddress = "$address, $city, $pincode"
            
            // Get books as string
            val booksSummary = CartManager.getCartItems().joinToString { "${it.book.title} (x${it.quantity})" }

            // Create Order Object
            val order = Order(
                orderId = orderId,
                customerName = name,
                phoneNumber = phone,
                address = fullAddress,
                books = booksSummary,
                totalPrice = totalPrice
            )

            // Save to SQLite
            val dbHelper = DatabaseHelper(this)
            val result = dbHelper.addOrder(order)

            if (result != -1L) {
                // Clear Cart
                CartManager.clearCart()

                // Go to Success Screen
                val intent = Intent(this, OrderSuccessActivity::class.java).apply {
                    putExtra("ORDER_ID", orderId)
                    putExtra("NAME", name)
                    putExtra("ADDRESS", fullAddress)
                }
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Error saving order", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
