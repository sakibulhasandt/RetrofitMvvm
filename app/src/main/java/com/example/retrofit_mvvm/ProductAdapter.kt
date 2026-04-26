package com.example.retrofit_mvvm

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofit_mvvm.databinding.ItemProductBinding

class ProductAdapter(private val list: List<Product>) : RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemProductBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = list[position]

        holder.binding.tvTitle.text    = product.title
        holder.binding.tvPrice.text    = "$" + product.price
        holder.binding.tvCategory.text = product.category

        Glide.with(holder.itemView.context)
            .load(product.image)
            .into(holder.binding.ivProductImg)

        // 👇 This was missing in your adapter!
        holder.binding.root.setOnClickListener {
            val intent = Intent(holder.itemView.context, ProductDetails::class.java).apply {
                putExtra("title",       product.title)
                putExtra("price",       product.price)
                putExtra("category",    product.category)
                putExtra("description", product.description)
                putExtra("image",       product.image)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(val binding: ItemProductBinding) : RecyclerView.ViewHolder(binding.root)
}