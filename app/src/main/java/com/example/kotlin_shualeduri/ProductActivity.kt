package com.example.kotlin_shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_PRODUCT_PRICE = "com.example.kotlin_shualeduri.EXTRA_PRODUCT_PRICE"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val addToCartButton = findViewById<Button>(R.id.addToCartButton)

        addToCartButton.setOnClickListener {
            val productPrice = 120.0
            val cartIntent = Intent(this, MyCartActivity::class.java)
            cartIntent.putExtra(EXTRA_PRODUCT_PRICE, productPrice)
            startActivity(cartIntent)
        }
    }
}