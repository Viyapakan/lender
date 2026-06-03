package com.example.lender.data

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import java.util.UUID

object MockRepository {
    private val _userProfile = mutableStateOf(UserProfile())
    val userProfile: State<UserProfile> = _userProfile

    private val _borrowedItems = mutableStateListOf<BorrowedItem>()
    val borrowedItems: List<BorrowedItem> = _borrowedItems

    private val _appLanguage = mutableStateOf(AppLanguage.ENGLISH)
    val appLanguage: State<AppLanguage> = _appLanguage

    private val _items = mutableStateListOf<Item>()
    val items: List<Item> = _items

    init {
        initializeMockData()
    }

    fun setUserProfile(profile: UserProfile) {
        _userProfile.value = profile
    }

    fun setLanguage(language: AppLanguage) {
        _appLanguage.value = language
    }

    fun borrowItem(item: Item): Boolean {
        if (item.availableQuantity > 0) {
            val index = _items.indexOfFirst { it.id == item.id }
            if (index != -1) {
                _items[index] = _items[index].copy(availableQuantity = item.availableQuantity - 1)
                _borrowedItems.add(
                    BorrowedItem(
                        itemId = item.id,
                        title = item.title,
                        borrowDate = "2025-10-20", // Mock date
                        returnDate = "2025-11-03"  // Mock return date (2 weeks later)
                    )
                )
                return true
            }
        }
        return false
    }

    private fun initializeMockData() {
        val departments = listOf(
            "Civil Engineering",
            "Mechanical Engineering",
            "Computer Engineering",
            "Electrical and Electronic Engineering"
        )

        val labsPerDept = mapOf(
            "Civil Engineering" to listOf("Hydraulics Lab", "Structures Lab", "Geotechnical Lab", "Surveying Lab", "Environmental Lab"),
            "Mechanical Engineering" to listOf("Thermodynamics Lab", "Fluid Mechanics Lab", "Manufacturing Lab", "Mechanics of Machines Lab", "Automobile Lab"),
            "Computer Engineering" to listOf("Software Engineering Lab", "Networking Lab", "Embedded Systems Lab", "Hardware Lab", "AI & Robotics Lab"),
            "Electrical and Electronic Engineering" to listOf("High Voltage Lab", "Telecommunications Lab", "Power Electronics Lab", "Digital Electronics Lab", "Control Systems Lab")
        )

        val librarySections = listOf("Core Textbooks", "Past Exam Papers", "Reference Journals", "Research Papers", "General Reading")

        // Populate Department Labs
        departments.forEach { dept ->
            labsPerDept[dept]?.forEach { lab ->
                repeat(30) { i ->
                    _items.add(
                        Item(
                            id = UUID.randomUUID().toString(),
                            title = "$lab Equipment #${i + 1}",
                            imageUrl = "https://images.unsplash.com/photo-1581091226825-a6a2a5aee158?auto=format&fit=crop&q=80&w=400",
                            totalQuantity = 10,
                            availableQuantity = if (i % 5 == 0) 0 else (1..10).random(),
                            category = dept,
                            subCategory = lab
                        )
                    )
                }
            }
        }

        // Populate Library
        librarySections.forEach { section ->
            repeat(30) { i ->
                _items.add(
                    Item(
                        id = UUID.randomUUID().toString(),
                        title = "$section Book #${i + 1}",
                        imageUrl = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?auto=format&fit=crop&q=80&w=400",
                        totalQuantity = 5,
                        availableQuantity = if (i % 7 == 0) 0 else (1..5).random(),
                        category = "Library Access",
                        subCategory = section
                    )
                )
            }
        }
    }
}
