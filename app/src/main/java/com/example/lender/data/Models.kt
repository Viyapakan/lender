package com.example.lender.data

import androidx.compose.runtime.Immutable

@Immutable
data class UserProfile(
    val name: String = "",
    val regNumber: String = "",
    val mobile: String = "",
    val department: String = "",
    val email: String = "",
    val academicYear: String = ""
)

@Immutable
data class Item(
    val id: String,
    val title: String,
    val imageUrl: String,
    val totalQuantity: Int,
    val availableQuantity: Int,
    val category: String,
    val subCategory: String,
    val description: String = "High-quality professional equipment for university laboratory use."
)

@Immutable
data class BorrowedItem(
    val itemId: String,
    val title: String,
    val borrowDate: String,
    val returnDate: String
)

enum class AppLanguage {
    ENGLISH, SINHALA, TAMIL
}
