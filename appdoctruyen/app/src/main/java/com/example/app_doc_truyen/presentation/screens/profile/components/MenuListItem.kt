package com.example.app_doc_truyen.presentation.screens.profile.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MenuListItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit = {}
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp),

        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            icon,
            contentDescription = null,
            tint = Color(0xFF535CE5),
            modifier = Modifier.size(20.dp)
        )

        Text(
            text = title,
            modifier = Modifier
                .padding(start = 12.dp)
                .weight(1f),

            fontSize = 14.sp,
            color = Color.Black
        )

        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color.Black
        )
    }
}