package com.example.app_doc_truyen.presentation.screens.profile.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CustomizationPanel() {

    var sliderPosition by remember {
        mutableStateOf(1f)
    }

    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {

        Text(
            text = "Kích cỡ chữ",
            fontSize = 14.sp,
            color = Color.Black
        )

        Slider(
            value = sliderPosition,
            onValueChange = {
                sliderPosition = it
            },
            valueRange = 0f..2f,
            steps = 1,

            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = Color(0xFFE0E0E0),
                inactiveTrackColor = Color(0xFFE0E0E0)
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),

            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = "A",
                fontSize = 12.sp,
                color = Color.Black
            )

            Text(
                text = "A",
                fontSize = 18.sp,
                color = Color.Black
            )

            Text(
                text = "A",
                fontSize = 24.sp,
                color = Color.Black
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Khoảng cách dòng",
            fontSize = 14.sp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            listOf("Dày", "Vừa", "Thưa").forEachIndexed { index, text ->

                Button(
                    onClick = {},

                    modifier = Modifier.weight(1f),

                    shape = RoundedCornerShape(8.dp),

                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (index == 1)
                                Color(0xFF535CE5)
                            else
                                Color(0xFFF1F1F1)
                    )
                ) {

                    Text(
                        text = text,
                        color =
                            if (index == 1)
                                Color.White
                            else
                                Color.Black,

                        fontSize = 12.sp
                    )
                }
            }
        }

        Text(
            text = "Chế độ hiển thị",
            fontSize = 14.sp,
            color = Color.Black,
            modifier = Modifier.padding(vertical = 12.dp)
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            DisplayModeItem(
                label = "Cream",
                bgColor = Color(0xFFFFF9F0),
                isSelected = true,
                modifier = Modifier.weight(1f)
            )

            DisplayModeItem(
                label = "Sepia",
                bgColor = Color(0xFFF4ECD8),
                isSelected = false,
                modifier = Modifier.weight(1f)
            )

            DisplayModeItem(
                label = "Dark",
                bgColor = Color(0xFF1A1A1A),
                isSelected = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}