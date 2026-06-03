package com.example.lender.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.lender.R
import com.example.lender.data.AppLanguage
import com.example.lender.data.AppStrings
import com.example.lender.data.MockRepository
import com.example.lender.ui.components.FrostedGlassCard
import com.example.lender.ui.theme.DarkGlassBackground
import com.example.lender.ui.theme.EmeraldGreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onNavigateToSubCategory: (String) -> Unit) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val userProfile by MockRepository.userProfile
    val lang by MockRepository.appLanguage

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                DrawerContent(userProfile, lang)
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text(AppStrings.get("app_name", lang)) },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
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
                AsyncImage(
                    model = R.drawable.bg_home,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp)
                ) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "${AppStrings.get("welcome", lang)}, ${userProfile.name}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Surface(
                        color = Color.Black.copy(alpha = 0.4f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = AppStrings.get("home_title", lang),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))

                    val sectors = listOf(
                        AppStrings.get("civil", lang),
                        AppStrings.get("mech", lang),
                        AppStrings.get("comp", lang),
                        AppStrings.get("elec", lang),
                        AppStrings.get("library", lang)
                    )

                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(bottom = 32.dp)
                    ) {
                        items(sectors) { sector ->
                            val isLibrary = sector == AppStrings.get("library", lang)
                            SectorCard(
                                title = sector,
                                isHighlighted = isLibrary,
                                onClick = {
                                    val routeCategory = if (isLibrary) "Library Access" else sector
                                    onNavigateToSubCategory(routeCategory)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SectorCard(title: String, isHighlighted: Boolean, onClick: () -> Unit) {
    FrostedGlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        backgroundColor = if (isHighlighted) EmeraldGreen.copy(alpha = 0.4f) else DarkGlassBackground
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onPrimary,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun DrawerContent(userProfile: com.example.lender.data.UserProfile, lang: AppLanguage) {
    var showProfile by remember { mutableStateOf(false) }
    var showBorrowings by remember { mutableStateOf(false) }
    var showSettings by remember { mutableStateOf(false) }

    Column(modifier = Modifier.padding(16.dp)) {
        // Task 5: Profile Picture Placeholder
        Surface(
            modifier = Modifier.size(64.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = userProfile.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(text = userProfile.regNumber, style = MaterialTheme.typography.bodyMedium)
        Text(text = userProfile.academicYear, style = MaterialTheme.typography.bodySmall)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        NavigationDrawerItem(
            label = { Text(AppStrings.get("profile", lang)) },
            selected = showProfile,
            onClick = { showProfile = true; showBorrowings = false; showSettings = false }
        )
        NavigationDrawerItem(
            label = { Text(AppStrings.get("my_borrowings", lang)) },
            selected = showBorrowings,
            onClick = { showBorrowings = true; showProfile = false; showSettings = false }
        )
        NavigationDrawerItem(
            label = { Text(AppStrings.get("settings", lang)) },
            selected = showSettings,
            onClick = { showSettings = true; showProfile = false; showBorrowings = false }
        )

        if (showProfile) {
            AlertDialog(onDismissRequest = { showProfile = false }, confirmButton = { TextButton(onClick = { showProfile = false }) { Text("Close") } },
                title = { Text(AppStrings.get("profile", lang)) },
                text = {
                    Column {
                        Text("Department: ${userProfile.department}")
                        Text("Email: ${userProfile.email}")
                        Text("Mobile: ${userProfile.mobile}")
                    }
                }
            )
        }

        if (showBorrowings) {
            AlertDialog(onDismissRequest = { showBorrowings = false }, confirmButton = { TextButton(onClick = { showBorrowings = false }) { Text("Close") } },
                title = { Text(AppStrings.get("my_borrowings", lang)) },
                text = {
                    LazyColumn {
                        val items = MockRepository.borrowedItems
                        if (items.isEmpty()) {
                            item { Text("No items borrowed yet.") }
                        } else {
                            items(items) { item ->
                                Column(modifier = Modifier.padding(vertical = 4.dp)) {
                                    Text(item.title, fontWeight = FontWeight.Bold)
                                    Text("Return by: ${item.returnDate}", style = MaterialTheme.typography.bodySmall)
                                    HorizontalDivider()
                                }
                            }
                        }
                    }
                }
            )
        }

        if (showSettings) {
            AlertDialog(onDismissRequest = { showSettings = false }, confirmButton = { TextButton(onClick = { showSettings = false }) { Text("Close") } },
                title = { Text(AppStrings.get("settings", lang)) },
                text = {
                    Column {
                        Text(AppStrings.get("language", lang))
                        Row {
                            RadioButton(selected = lang == AppLanguage.ENGLISH, onClick = { MockRepository.setLanguage(AppLanguage.ENGLISH) })
                            Text("English", modifier = Modifier.padding(top = 12.dp))
                        }
                        Row {
                            RadioButton(selected = lang == AppLanguage.SINHALA, onClick = { MockRepository.setLanguage(AppLanguage.SINHALA) })
                            Text("සිංහල", modifier = Modifier.padding(top = 12.dp))
                        }
                        Row {
                            RadioButton(selected = lang == AppLanguage.TAMIL, onClick = { MockRepository.setLanguage(AppLanguage.TAMIL) })
                            Text("தமிழ்", modifier = Modifier.padding(top = 12.dp))
                        }
                    }
                }
            )
        }
    }
}
