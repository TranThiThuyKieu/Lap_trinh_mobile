package com.example.app_doc_truyen.presentation.screens.profile

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_doc_truyen.presentation.screens.profile.components.*

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    onNavigateToInfo: () -> Unit = {}
) {

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(scrollState)
            .padding(bottom = 100.dp)
    ) {

        ProfileHeader()

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            StatCard(
                label = "ĐÃ ĐỌC",
                value = "12",
                icon = Icons.Default.MenuBook,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                label = "YÊU THÍCH",
                value = "48",
                icon = Icons.Default.FavoriteBorder,
                modifier = Modifier.weight(1f)
            )

            StatCard(
                label = "ĐÃ TẢI",
                value = "5",
                icon = Icons.Default.FileDownload,
                modifier = Modifier.weight(1f)
            )
        }

        SectionHeader("TÙY CHỈNH GIAO DIỆN")

        CustomizationPanel()

        SectionHeader("TÀI KHOẢN")

        MenuListItem(
            icon = Icons.Default.DriveFileRenameOutline,
            title = "Góc tác giả"
        )

        MenuListItem(
            icon = Icons.Default.PersonOutline,
            title = "Thông tin cá nhân",
            onClick = onNavigateToInfo
        )

        MenuListItem(
            icon = Icons.Default.ShieldMoon,
            title = "Mật khẩu & Bảo mật"
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),

            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.NotificationsNone,
                contentDescription = null,
                tint = Color(0xFF535CE5)
            )

            Text(
                text = "Thông báo",
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp),

                color = Color.Black,
                fontSize = 14.sp
            )

            Switch(
                checked = true,
                onCheckedChange = {},

                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = Color(0xFF535CE5)
                )
            )
        }

        SectionHeader("HỖ TRỢ")

        MenuListItem(
            icon = Icons.Default.HelpOutline,
            title = "Trung tâm hỗ trợ"
        )

        MenuListItem(
            icon = Icons.Default.Description,
            title = "Điều khoản sử dụng"
        )

        OutlinedButton(
            onClick = {},

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),

            shape = MaterialTheme.shapes.medium,

            border = BorderStroke(
                width = 1.dp,
                color = Color(0xFFF8BBD0)
            ),

            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFFC2185B)
            )
        ) {

            Icon(
                imageVector = Icons.Default.Logout,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Đăng xuất",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}