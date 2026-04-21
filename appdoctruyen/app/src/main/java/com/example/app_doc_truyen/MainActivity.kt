package com.example.app_doc_truyen

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app_doc_truyen.ui.theme.AppdoctruyenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppdoctruyenTheme {
                Scaffold(
                    bottomBar = { BottomNavigationBar() }
                ) { innerPadding ->
                    ProfileScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .verticalScroll(scrollState)
    ) {
        // Thông tin người dùng
        ProfileHeader()

        // Thống kê
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard("ĐÃ ĐỌC", "12", Icons.Default.MenuBook, Modifier.weight(1f))
            StatCard("YÊU THÍCH", "48", Icons.Default.FavoriteBorder, Modifier.weight(1f))
            StatCard("ĐÃ TẢI", "5", Icons.Default.FileDownload, Modifier.weight(1f))
        }

        // Tùy chỉnh giao diện
        SectionHeader("TÙY CHỈNH GIAO DIỆN")
        CustomizationPanel()

        // Tài khoản -
        SectionHeader("TÀI KHOẢN")
        MenuListItem(Icons.Default.DriveFileRenameOutline, "Góc tác giả")
        MenuListItem(Icons.Default.PersonOutline, "Thông tin cá nhân")
        MenuListItem(Icons.Default.ShieldMoon, "Mật khẩu & Bảo mật")

        // Slider thông báo
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.NotificationsNone, contentDescription = null, tint = Color(0xFF535CE5))
            Text("Thông báo", modifier = Modifier.padding(start = 12.dp).weight(1f), color = Color.Black)
            Switch(checked = true, onCheckedChange = {}, colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = Color(0xFF535CE5)))
        }

        // Hỗ trợ
        SectionHeader("HỖ TRỢ")
        MenuListItem(Icons.Default.HelpOutline, "Trung tâm hỗ trợ")
        MenuListItem(Icons.Default.Description, "Điều khoản sử dụng")

        // Nút Đăng xuất
        OutlinedButton(
            onClick = { },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color(0xFFFFE0E0)),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFD32F2F))
        ) {
            Icon(Icons.Default.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(Modifier.width(8.dp))
            Text("Đăng xuất", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun ProfileHeader() {
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(contentAlignment = Alignment.BottomEnd) {
            Icon(
                Icons.Default.AccountCircle,
                contentDescription = null,
                modifier = Modifier.size(100.dp).clip(CircleShape).background(Color.LightGray)
            )
            Box(
                modifier = Modifier.size(28.dp).background(Color(0xFF535CE5), CircleShape).padding(4.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Edit, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
        Text("Nguyễn Minh Hậu", fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 16.dp), color = Color.Black)
        Text("23130096@st.hcmuaf.edu.vn", color = Color.Black, fontSize = 14.sp)
    }
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = Color(0xFF535CE5), modifier = Modifier.size(20.dp))
            Text(label, fontSize = 10.sp, color = Color(0xFF535CE5), fontWeight = FontWeight.Bold)
            Text(value, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        modifier = Modifier.padding(16.dp),
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Black
    )
}

@Composable
fun CustomizationPanel() {
    var sliderPosition by remember { mutableStateOf(1f) }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text("Kích cỡ chữ", fontSize = 14.sp, color = Color.Black)

        // Thanh Slider
        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it },
            valueRange = 0f..2f,
            steps = 1,

            colors = SliderDefaults.colors(
                thumbColor = Color.White,
                activeTrackColor = Color(0xFFE0E0E0),
                inactiveTrackColor = Color(0xFFE0E0E0),
                activeTickColor = Color.Transparent,
                inactiveTickColor = Color.Transparent
            ),


        )

        // 3 chữ "A" bên dưới
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text("A", fontSize = 12.sp, color = Color.Black)
            Text("A", fontSize = 18.sp, color = Color.Black)
            Text("A", fontSize = 24.sp, color = Color.Black)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text("Khoảng cách dòng", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp), color = Color.Black)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Dày", "Vừa", "Thưa").forEachIndexed { index, text ->
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = if(index == 1) Color(0xFF535CE5) else Color(0xFFF1F1F1)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(text, color = if(index == 1) Color.White else Color.Black, fontSize = 12.sp)
                }
            }
        }

        Text("Chế độ hiển thị", fontSize = 14.sp, modifier = Modifier.padding(vertical = 12.dp), color = Color.Black)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            DisplayModeItem("Cream", Color(0xFFFFF9F0), true, Modifier.weight(1f))
            DisplayModeItem("Sepia", Color(0xFFF4ECD8), false, Modifier.weight(1f))
            DisplayModeItem("Dark", Color(0xFF1A1A1A), false, Modifier.weight(1f))
        }
    }
}

@Composable
fun DisplayModeItem(label: String, bgColor: Color, isSelected: Boolean, modifier: Modifier) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier) {
        Box(
            modifier = Modifier
                .height(50.dp)
                .fillMaxWidth()
                .background(bgColor, RoundedCornerShape(8.dp))
                .border(if (isSelected) 2.dp else 0.dp, Color(0xFF535CE5), RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Aa", color = if (label == "Dark") Color.White else Color.Black, fontWeight = FontWeight.Bold)
        }
        Text(label, fontSize = 10.sp, modifier = Modifier.padding(top = 4.dp), color = Color.Black)
    }
}

@Composable
fun MenuListItem(icon: ImageVector, title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { }
            .padding(16.dp, 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon
        Icon(
            icon,
            contentDescription = null,
            tint = Color(0xFF535CE5),
            modifier = Modifier.size(20.dp)
        )

        // Chữ tiêu đề mục
        Text(
            text = title,
            modifier = Modifier
                .padding(start = 12.dp)
                .weight(1f),
            fontSize = 14.sp,
            color = Color.Black
        )

        // Mũi tên bên phải
        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = Color.Black
        )
    }
}

@Composable
fun BottomNavigationBar() {
    NavigationBar(containerColor = Color.White) {
        val items = listOf(
            Triple("Trang chủ", Icons.Default.Home, false),
            Triple("Khám phá", Icons.Default.Explore, false),
            Triple("Thư viện", Icons.Default.LibraryBooks, false),
            Triple("Hồ sơ", Icons.Default.Person, true)
        )

        items.forEach { (label, icon, isSelected) ->
            NavigationBarItem(
                selected = isSelected,
                onClick = {  },
                label = { Text(label, fontSize = 10.sp) },
                icon = { Icon(icon, contentDescription = null) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Color(0xFF535CE5),
                    selectedTextColor = Color(0xFF535CE5),
                    indicatorColor = Color(0xFFE8EAF6),

                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray
                )
            )
        }
    }
}