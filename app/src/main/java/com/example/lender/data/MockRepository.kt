package com.example.lender.data

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

object MockRepository {
    private val _userProfile = mutableStateOf(UserProfile())
    val userProfile: State<UserProfile> = _userProfile

    private val _borrowedItems = mutableStateListOf<BorrowedItem>()
    val borrowedItems: List<BorrowedItem> = _borrowedItems

    private val _appLanguage = mutableStateOf(AppLanguage.ENGLISH)
    val appLanguage: State<AppLanguage> = _appLanguage

    private val _inventory = mutableStateListOf<InventoryItem>()
    val inventory: List<InventoryItem> = _inventory

    init {
        _inventory.addAll(InventoryRepository.allItems)
    }

    fun setUserProfile(profile: UserProfile) {
        _userProfile.value = profile
    }

    fun setLanguage(language: AppLanguage) {
        _appLanguage.value = language
    }

    fun borrowItem(item: InventoryItem): Boolean {
        if (item.availableCount > 0) {
            val index = _inventory.indexOfFirst { it.id == item.id }
            if (index != -1) {
                _inventory[index] = _inventory[index].copy(availableCount = item.availableCount - 1)
                _borrowedItems.add(
                    BorrowedItem(
                        itemId = item.id,
                        title = item.name,
                        borrowDate = "2025-10-20",
                        returnDate = "2025-11-03"
                    )
                )
                return true
            }
        }
        return false
    }
}
