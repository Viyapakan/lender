package com.example.lender.screens.catalog

import androidx.lifecycle.ViewModel
import com.example.lender.data.InventoryItem
import com.example.lender.data.MockRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class InventoryViewModel : ViewModel() {
    private val _items = MutableStateFlow<List<InventoryItem>>(emptyList())
    val items: StateFlow<List<InventoryItem>> = _items.asStateFlow()

    fun getItemsForLab(departmentName: String, labName: String) {
        // Filter from the central repository state
        val filtered = MockRepository.inventory.filter {
            it.department == departmentName && it.laboratory == labName
        }
        _items.value = filtered
    }
}
