package com.example.retrofit_mvvm.Repository

import com.example.retrofit_mvvm.ApiService
import com.example.retrofit_mvvm.Product

class ProductRepository(private val api: ApiService) {
    suspend fun getProducts(): List<Product>{
        return api.getAllProducts() as List<Product>
    }
}