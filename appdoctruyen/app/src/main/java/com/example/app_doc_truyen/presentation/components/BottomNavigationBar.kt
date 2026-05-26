package com.example.app_doc_truyen.presentation.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BottomNavigationBar() {
    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 0.dp
    ) {
        val items = listOf(
            Triple("Trang chủ", Icons.Default.Home, false),
            Triple("Khám phá", Icons.Default.Explore, false),
            Triple("Thư viện", Icons.Default.LibraryBooks, false),
            Triple("Hồ sơ", Icons.Default.Person, true)
        )

        items.forEach { (label, icon, isSelected) ->
            NavigationBarItem(
                selected = isSelected,
                onClick = {},
                label = {
                    Text(
                        text = label,
                        fontSize = 10.sp,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = if (isSelected) androidx.compose.ui.text.font.FontWeight.Bold else androidx.compose.ui.text.font.FontWeight.Medium
                        )
                    )
                },
                icon = {
                    Icon(
                        icon,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF535CE5),
                    selectedTextColor = Color(0xFF535CE5),
                    indicatorColor = Color.White,

                    unselectedIconColor = Color(0xFF7A869A),
                    unselectedTextColor = Color(0xFF7A869A)
                )
            )
        }
    }
}