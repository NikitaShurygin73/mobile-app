package com.example.myapplication


import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String,
    val email: String,
    val password: String
) {
    companion object {
        fun empty() = User(
            username = "",
            email = "",
            password = ""
        )
    }
}

@Entity(tableName = "cars")
data class CAR(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val manufacturer: String,
    val price: Double,
    val imageUrl: String,
    val description: String
) {
    companion object {
        fun empty() = CAR(
            name = "",
            manufacturer = "",
            price = 0.0,
            imageUrl = "",
            description = ""
        )
    }
}

@Entity(
    tableName = "cart_items",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = CAR::class,
            parentColumns = ["id"],
            childColumns = ["carId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CartItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val userId: Int,
    val carId: Int,
    var quantity: Int = 1
)