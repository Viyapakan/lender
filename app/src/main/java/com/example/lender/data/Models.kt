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
data class InventoryItem(
    val id: String,
    val name: String,
    val imageUrl: String,
    val totalCount: Int,
    val availableCount: Int,
    val department: String,
    val laboratory: String,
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
