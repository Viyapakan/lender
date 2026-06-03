package com.example.lender.screens.catalog

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.lender.R
import com.example.lender.ui.components.FrostedGlassCard
import com.example.lender.ui.theme.DarkGlassBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubCategoryScreen(
    category: String,
    onNavigateToCatalog: (String) -> Unit,
    onBack: () -> Unit
) {
    val subCategories = when (category) {
        "Civil Engineering Department" -> listOf("Hydraulics Lab", "Structures Lab", "Geotechnical Lab", "Surveying Lab", "Environmental Lab")
        "Mechanical Engineering Department" -> listOf("Thermodynamics Lab", "Fluid Mechanics Lab", "Manufacturing Lab", "Mechanics of Machines Lab", "Automobile Lab")
        "Computer Engineering Department" -> listOf("Software Engineering Lab", "Networking Lab", "Embedded Systems Lab", "Hardware Lab", "AI & Robotics Lab")
        "Electrical and Electronic Engineering Department" -> listOf("High Voltage Lab", "Telecommunications Lab", "Power Electronics Lab", "Digital Electronics Lab", "Control Systems Lab")
        "Library Access" -> listOf("Core Textbooks", "Past Exam Papers", "Reference Journals", "Research Papers", "General Reading")
        else -> listOf("General Area")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(category) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            val backgroundImage = if (category == "Library Access") {
                R.drawable.bg_library
            } else {
                R.drawable.bg_home // Use the FOE image as fallback/default for labs
            }

            AsyncImage(
                model = backgroundImage,
                contentDescription = null,
                modifier = Modifier.fillMaxSize().blur(10.dp),
                contentScale = ContentScale.Crop
            )

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Task 4: Instruction Text
                item {
                    Text(
                        text = "Select the laboratory!",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }

                items(subCategories) { sub ->
                    FrostedGlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigateToCatalog(sub) },
                        backgroundColor = DarkGlassBackground
                    ) {
                        Text(
                            text = sub,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }
    }
}
