package com.example.homework3

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework3.data.Product
import com.example.homework3.databinding.ActivityMainBinding
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.Locale


class MainActivity : AppCompatActivity(), OnProductClickListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var productAdapter: ProductAdapter
    private val productList = mutableListOf<Product>()


    private val database = FirebaseDatabase.getInstance()
    private val productsRef = database.getReference("products")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        fetchDataFromFirebase()
    }

    private fun setupRecyclerView() {

        productAdapter = ProductAdapter(productList, this)
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = productAdapter
        }
    }

    private fun fetchDataFromFirebase() {

        productsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val updatedList = mutableListOf<Product>()

                if (snapshot.exists()) {
                    for (productSnapshot in snapshot.children) {
                        val product = productSnapshot.getValue(Product::class.java)
                        product?.let {
                            updatedList.add(it)
                        }
                    }
                }


                productAdapter.updateData(updatedList)

                if (updatedList.isEmpty()) {
                    Log.d("FirebaseData", "პროდუქტები ვერ მოიძებნა.")
                }
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseError", "მონაცემების წამოღება გაუქმდა: ${error.message}")
                Toast.makeText(this@MainActivity, "შეცდომა RTDB-ში: ${error.message}", Toast.LENGTH_LONG).show()
            }
        })
    }


    override fun onProductClick(product: Product) {
        val priceFormatted = String.format(Locale.US, "%.2f $", product.price ?: 0.0)


        val message = "არჩეულია: ${product.name}\nფასი: $priceFormatted\nID: ${product.id ?: "N/A"}"

        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
        Log.d("ProductClick", "დაჭერილია: ${product.name}")
    }
}