package com.example.onlinebookstore

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import java.util.Locale

class OrderDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_detail)

        val toolbar = findViewById<MaterialToolbar>(R.id.orderDetailToolbar)
        toolbar.setNavigationOnClickListener { finish() }

        val order = intent.getSerializableExtra("ORDER") as? Order

        order?.let {
            findViewById<TextView>(R.id.odOrderId).text = "Order ID: ${it.orderId}"
            findViewById<TextView>(R.id.odCustomerName).text = "Name: ${it.customerName}"
            findViewById<TextView>(R.id.odPhoneNumber).text = "Phone: ${it.phoneNumber}"
            findViewById<TextView>(R.id.odFullAddress).text = it.address
            findViewById<TextView>(R.id.odBooks).text = it.books
            findViewById<TextView>(R.id.odTotalPrice).text = String.format(Locale.getDefault(), "₹%.2f", it.totalPrice)
        }
    }
}
