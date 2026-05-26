package com.example.app_doc_truyen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.app_doc_truyen.presentation.navigation.AppNavHost
import com.example.app_doc_truyen.ui.theme.AppdoctruyenTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AppdoctruyenTheme {
                AppNavHost()
            }
        }
    }
}