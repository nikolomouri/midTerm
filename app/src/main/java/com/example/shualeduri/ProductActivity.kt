package com.example.shualeduri

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.shualeduri.databinding.ActivityProductBinding

class ProductActivity : AppCompatActivity() {
    lateinit var binding: ActivityProductBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.apply {
            addToCartButton.setOnClickListener {
                val intent = Intent(this@ProductActivity, MyCartActivity::class.java)
                intent.putExtra("PRICENEW", priceNew.text.toString().toInt())
                intent.putExtra("IMAGESRC", R.drawable.oil)
                startActivity(intent)
            }
        }
    }
}