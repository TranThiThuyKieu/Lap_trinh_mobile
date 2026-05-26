package com.example.app_doc_truyen.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.app_doc_truyen.presentation.components.BottomNavigationBar
import com.example.app_doc_truyen.presentation.screens.personal_information.PersonalInformationScreen
import com.example.app_doc_truyen.presentation.screens.profile.ProfileScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()
    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val showBottomBar = currentRoute == Routes.PROFILE

    Scaffold(
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = fadeIn(),
                exit = fadeOut()
            ) {
                BottomNavigationBar()
            }
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = Routes.PROFILE,
            modifier = Modifier
        ) {
            composable(
                route = Routes.PROFILE,
                popEnterTransition = {
                    slideInHorizontally(initialOffsetX = { -it })
                },
                popExitTransition = {
                    slideOutHorizontally(targetOffsetX = { it })
                }
            ) {
                ProfileScreen(
                    modifier = Modifier.padding(innerPadding),
                    onNavigateToInfo = {
                        navController.navigate(Routes.PERSONAL_INFORMATION)
                    }
                )
            }

            composable(
                route = Routes.PROFILE,
                popEnterTransition = {
                    slideInHorizontally(initialOffsetX = { -it })
                },
                popExitTransition = {
                    slideOutHorizontally(targetOffsetX = { it })
                }
            ) {
                ProfileScreen(
                    onNavigateToInfo = {
                        navController.navigate(Routes.PERSONAL_INFORMATION)
                    }
                )
            }

            composable(
                route = Routes.PERSONAL_INFORMATION,
                enterTransition = {
                    slideInHorizontally(initialOffsetX = { it })
                },
                exitTransition = {
                    slideOutHorizontally(targetOffsetX = { -it })
                },
                popEnterTransition = {
                    slideInHorizontally(initialOffsetX = { -it })
                },
                popExitTransition = {
                    slideOutHorizontally(targetOffsetX = { it })
                }
            ) {
                PersonalInformationScreen(
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}