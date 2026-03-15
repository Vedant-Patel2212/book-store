package com.example.onlinebookstore

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val orderId = intent.getStringExtra("ORDER_ID") ?: ""
        val name = intent.getStringExtra("NAME") ?: ""
        val address = intent.getStringExtra("ADDRESS") ?: ""

        findViewById<TextView>(R.id.successOrderId).text = "Order ID: $orderId"
        findViewById<TextView>(R.id.successName).text = "Customer: $name"
        findViewById<TextView>(R.id.successAddress).text = "Delivery Address: $address"

        findViewById<Button>(R.id.btnBackToHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
