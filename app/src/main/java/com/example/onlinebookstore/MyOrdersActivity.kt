package com.example.onlinebookstore

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class MyOrdersActivity : AppCompatActivity() {

    private lateinit var adapter: OrdersAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_orders)

        val toolbar = findViewById<MaterialToolbar>(R.id.ordersToolbar)
        toolbar.setNavigationOnClickListener { finish() }

        recyclerView = findViewById(R.id.ordersRecyclerView)
        emptyView = findViewById(R.id.emptyOrdersText)
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        loadOrders()
    }

    private fun loadOrders() {
        val dbHelper = DatabaseHelper(this)
        val orders = dbHelper.getAllOrders()
        
        if (orders.isEmpty()) {
            emptyView.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyView.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            adapter = OrdersAdapter(orders.reversed()) { order ->
                val intent = Intent(this, OrderDetailActivity::class.java)
                intent.putExtra("ORDER", order)
                startActivity(intent)
            }
            recyclerView.adapter = adapter
        }
    }
}
