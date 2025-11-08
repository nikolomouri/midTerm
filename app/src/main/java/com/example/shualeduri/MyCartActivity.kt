package com.example.shualeduri

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.shualeduri.databinding.ActivityMyCartBinding

class MyCartActivity : AppCompatActivity() {
    lateinit var binding: ActivityMyCartBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyCartBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val priceNew = intent.extras?.getInt("PRICENEW",0)
        val imageSRCl3 = intent.getIntExtra("IMAGESRC",0)
        binding.apply {
            productImage.setImageResource(imageSRCl3)
            productPrice.text = priceNew.toString()
            btnMinus.setOnClickListener {
                if (tvQuantity.text.toString().toInt() > 1) {
                    tvQuantity.text = (tvQuantity.text.toString().toInt() - 1).toString()
                    tvSubtotal.text = tvQuantity.text.toString()
                    tvTotal.text = (priceNew?.times(tvQuantity.text.toString().toInt())).toString()
                }
            }
            btnPlus.setOnClickListener {
                tvQuantity.text = (tvQuantity.text.toString().toInt() + 1).toString()
                tvSubtotal.text = tvQuantity.text.toString()
                tvTotal.text = (priceNew?.times(tvQuantity.text.toString().toInt())).toString()
            }
            btnBack.setOnClickListener {
                finish()
            }
            btnPlaceOrder.setOnClickListener {
                val intent = Intent(this@MyCartActivity, SuccesfulPaymentActivity::class.java)
                startActivity(intent)
            }
        }
    }
}