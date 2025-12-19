package com.example.homework3.data

import com.google.firebase.database.PropertyName

data class Product(
    @get:PropertyName("id") @set:PropertyName("id")
    var id: String? = null,
    @get:PropertyName("name") @set:PropertyName("name")
    var name: String? = null,
    @get:PropertyName("price") @set:PropertyName("price")
    var price: Double? = null,
    @get:PropertyName("description") @set:PropertyName("description")
    var description: String? = null
)