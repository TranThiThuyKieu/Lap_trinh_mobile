package com.example.app_doc_truyen.presentation.screens.profile.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DisplayModeItem(
    label: String,
    bgColor: Color,
    isSelected: Boolean,
    modifier: Modifier = Modifier
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        Box(
            modifier = Modifier
                .height(50.dp)
                .fillMaxWidth()
                .background(
                    bgColor,
                    RoundedCornerShape(8.dp)
                )
                .border(
                    width = if (isSelected) 2.dp else 0.dp,
                    color = Color(0xFF535CE5),
                    shape = RoundedCornerShape(8.dp)
                ),

            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Aa",
                color = if (label == "Dark") Color.White else Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = label,
            fontSize = 10.sp,
            color = Color.Black,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}