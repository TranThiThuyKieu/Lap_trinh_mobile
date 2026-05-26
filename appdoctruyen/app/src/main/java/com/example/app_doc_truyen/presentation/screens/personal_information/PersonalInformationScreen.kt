package com.example.app_doc_truyen.presentation.screens.personal_information

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.app_doc_truyen.presentation.screens.personal_information.components.InfoInputField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalInformationScreen(
    onBackClick: () -> Unit = {}
) {

    val scrollState = rememberScrollState()

    var fullName by remember {
        mutableStateOf("Nguyễn Minh Hậu")
    }

    var email by remember {
        mutableStateOf("23130096@st.hcmuaf.edu.vn")
    }

    var phone by remember {
        mutableStateOf("+84 123 456 789")
    }

    var birthDate by remember {
        mutableStateOf("24/10/2005")
    }

    var gender by remember {
        mutableStateOf("Nam")
    }

    Scaffold(
        topBar = {
            TopAppBar(
                windowInsets = WindowInsets(0, 0, 0, 0),
                title = {
                    Text(
                        text = "Thông tin cá nhân",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color(0xFF535CE5)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Color.White
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(24.dp))

            // Avatar
            Box(
                contentAlignment = Alignment.BottomEnd
            ) {
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .background(Color.LightGray)
                )
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .background(
                            color = Color(0xFF535CE5),
                            shape = CircleShape
                        )
                        .clickable { },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Text(
                text = "Nguyễn Minh Hậu",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black,
                modifier = Modifier.padding(
                    top = 16.dp,
                    bottom = 24.dp
                )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text(
                    text = "THÔNG TIN CHI TIẾT",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF535CE5)
                )

                InfoInputField(
                    label = "HỌ VÀ TÊN",
                    value = fullName,
                    onValueChange = { fullName = it }
                )

                InfoInputField(
                    label = "EMAIL",
                    value = email,
                    onValueChange = { email = it }
                )

                InfoInputField(
                    label = "SỐ ĐIỆN THOẠI",
                    value = phone,
                    onValueChange = { phone = it }
                )

                InfoInputField(
                    label = "NGÀY SINH",
                    value = birthDate,
                    onValueChange = { birthDate = it }
                )

                InfoInputField(
                    label = "GIỚI TÍNH",
                    value = gender,
                    onValueChange = { gender = it }
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF7C83FD)
                ),
                shape = RoundedCornerShape(24.dp),
                contentPadding = PaddingValues(vertical = 14.dp)
            ) {
                Text(
                    text = "Lưu thay đổi",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}