package com.example.kotlin_shualeduri

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MyCartActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MyCartActivity"
    }

    private var productPrice: Double = 0.0
    private var currentQuantity: Int = 1

    private lateinit var quantityTextView: TextView
    private lateinit var totalValueTextView: TextView
    private lateinit var subtotalLabel: TextView // Reference for Subtotal (X items)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.my_cart_activity)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        quantityTextView = findViewById(R.id.oilCount)
        totalValueTextView = findViewById(R.id.totalValue)
        subtotalLabel = findViewById(R.id.subtotalLabel)

        val receivedIntent = intent

        productPrice = receivedIntent.getDoubleExtra(
            ProductActivity.EXTRA_PRODUCT_PRICE,
            0.0
        )

        quantityTextView.text = currentQuantity.toString()
        updateCartSummary()


        findViewById<ImageButton>(R.id.backButton).setOnClickListener {
            finish()
        }

        findViewById<ImageButton>(R.id.plusButton).setOnClickListener {
            currentQuantity++
            quantityTextView.text = currentQuantity.toString()
            updateCartSummary()
        }

        findViewById<ImageButton>(R.id.minusButton).setOnClickListener {
            if (currentQuantity > 1) {
                currentQuantity--
                quantityTextView.text = currentQuantity.toString()
                updateCartSummary()
            }
        }

        findViewById<Button>(R.id.placeOrderButton).setOnClickListener {
            val successIntent = Intent(this, SuccessActivity::class.java)
            startActivity(successIntent)
        }
    }

    private fun updateCartSummary() {
        val total = currentQuantity * productPrice

        val formattedTotal = String.format("%.2f $", total)
        totalValueTextView.text = formattedTotal

        val subtotalText = resources.getQuantityString(
            R.plurals.cart_item_count,
            currentQuantity,
            currentQuantity
        )
        subtotalLabel.text = subtotalText

    }
}