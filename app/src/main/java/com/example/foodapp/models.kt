package com.example.foodapp

data class Category(
    val name: String,
    val imageUrl: String
)

data class Restaurant(
    val name: String,
    val imageUrl: String
)

data class Food(
    val name: String,
    val imageUrl: String,
    val price: Double,
    val rating: Double
)
