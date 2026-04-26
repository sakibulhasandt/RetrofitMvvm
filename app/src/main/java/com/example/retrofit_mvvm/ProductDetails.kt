package com.example.retrofit_mvvm

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.retrofit_mvvm.databinding.ActivityProductDetailsBinding

class ProductDetails : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProductDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get data from intent
        val title       = intent.getStringExtra("title") ?: ""
        val price       = intent.getDoubleExtra("price", 0.0)
        val category    = intent.getStringExtra("category") ?: ""
        val description = intent.getStringExtra("description") ?: ""
        val imageUrl    = intent.getStringExtra("image") ?: ""

        // Bind data
        binding.tvTitle.text       = title
        binding.tvPrice.text       = "$$price"
        binding.tvCategory.text    = category
        binding.tvDescription.text = description

        // Load image
        Glide.with(this)
            .load(imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(binding.ivProduct)

        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}