package com.kickzone.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kickzone.app.ui.screens.*
import com.kickzone.app.ui.theme.CardDark
import com.kickzone.app.ui.theme.MatteBlack
import com.kickzone.app.ui.theme.NeonGreen
import com.kickzone.app.ui.theme.TextSecondary
import com.kickzone.app.viewmodel.KickzoneViewModel

sealed class Screen(val route: String, val title: String) {
    data object Splash : Screen("splash", "البداية")
    data object Auth : Screen("auth", "الدخول")
    data object Home : Screen("home", "الرئيسية")
    data object PitchDetails : Screen("pitch_details", "تفاصيل الملعب")
    data object BookingCheckout : Screen("booking_checkout", "الحجز")
    data object MyBookings : Screen("my_bookings", "حجوزاتي")
    data object Profile : Screen("profile", "حسابي")
}

@Composable
fun KickzoneNavGraph(viewModel: KickzoneViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomNavRoutes = listOf(Screen.Home.route, Screen.MyBookings.route, Screen.Profile.route)
    val showBottomBar = currentRoute in bottomNavRoutes

    Scaffold(
        containerColor = MatteBlack,
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(containerColor = CardDark) {
                    NavigationBarItem(
                        selected = currentRoute == Screen.Home.route,
                        onClick = {
                            navController.navigate(Screen.Home.route) {
                                popUpTo(Screen.Home.route) { inclusive = true }
                            }
                        },
                        icon = { Icon(Icons.Default.Home, contentDescription = null) },
                        label = { Text("الرئيسية") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MatteBlack,
                            indicatorColor = NeonGreen,
                            selectedTextColor = NeonGreen,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.MyBookings.route,
                        onClick = {
                            navController.navigate(Screen.MyBookings.route) {
                                popUpTo(Screen.Home.route)
                            }
                        },
                        icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
                        label = { Text("حجوزاتي") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MatteBlack,
                            indicatorColor = NeonGreen,
                            selectedTextColor = NeonGreen,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                    NavigationBarItem(
                        selected = currentRoute == Screen.Profile.route,
                        onClick = {
                            navController.navigate(Screen.Profile.route) {
                                popUpTo(Screen.Home.route)
                            }
                        },
                        icon = { Icon(Icons.Default.Person, contentDescription = null) },
                        label = { Text("حسابي") },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MatteBlack,
                            indicatorColor = NeonGreen,
                            selectedTextColor = NeonGreen,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    onTimeout = {
                        navController.navigate(Screen.Auth.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Auth.route) {
                AuthScreen(
                    viewModel = viewModel,
                    onAuthSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Auth.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    viewModel = viewModel,
                    onPitchClick = { pitchId ->
                        viewModel.selectPitchForDetails(pitchId)
                        navController.navigate(Screen.PitchDetails.route)
                    }
                )
            }
            composable(Screen.PitchDetails.route) {
                PitchDetailsScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onProceedToBooking = {
                        navController.navigate(Screen.BookingCheckout.route)
                    }
                )
            }
            composable(Screen.BookingCheckout.route) {
                BookingCheckoutScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onBookingConfirmed = {
                        navController.navigate(Screen.MyBookings.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                )
            }
            composable(Screen.MyBookings.route) {
                MyBookingsScreen(viewModel = viewModel)
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    viewModel = viewModel,
                    onLogout = {
                        viewModel.logout()
                        navController.navigate(Screen.Auth.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
