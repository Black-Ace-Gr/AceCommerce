package com.example.acecommerce.data.models
import androidx.room.Entity

@Entity(tableName ="products")
data class Product(
    val name: String = "",
    val price: String = "",
    val description: String = ""
)
