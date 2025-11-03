package com.example.gamerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.gamerapp.ui.screens.home.NewsFragment
import com.example.gamerapp.ui.theme.GamerAppTheme
import com.example.gamerapp.ui.theme.Primary
import com.example.gamerapp.ui.theme.Secondary
import com.example.gamerapp.ui.theme.White
import kotlinx.coroutines.launch

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GamerAppTheme {
                HomeScreen()
            }
        }
    }
}

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
) {
    object News : BottomNavItem("news", "News", Icons.Default.Newspaper)
    object Store : BottomNavItem("store", "Store", Icons.Default.Store)
    object Profile : BottomNavItem("profile", "Profile", Icons.Default.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    var selectedItem by remember { mutableStateOf("news") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val items = listOf(
        BottomNavItem.News,
        BottomNavItem.Store,
        BottomNavItem.Profile
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (selectedItem) {
                            "news" -> "News"
                            "store" -> "Store"
                            "profile" -> "Profile"
                            else -> "Gamer"
                        },
                        color = White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Primary
                ),
                actions = {
                    // Notification icon for all fragments
                    IconButton(
                        onClick = {
                            scope.launch {
                                snackbarHostState.showSnackbar("Coming soon")
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = White
                        )
                    }

                    // Shopping cart icon only for Store fragment
                    if (selectedItem == "store") {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    snackbarHostState.showSnackbar("Coming soon")
                                }
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.ShoppingCart,
                                contentDescription = "Shopping Cart",
                                tint = White
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Primary,
                contentColor = White
            ) {
                items.forEach { item ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.title,
                                tint = if (selectedItem == item.route) White else White.copy(alpha = 0.6f)
                            )
                        },
                        label = {
                            Text(
                                text = item.title,
                                color = if (selectedItem == item.route) White else White.copy(alpha = 0.6f)
                            )
                        },
                        selected = selectedItem == item.route,
                        onClick = {
                            selectedItem = item.route
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = White,
                            selectedTextColor = White,
                            indicatorColor = Primary,
                            unselectedIconColor = White.copy(alpha = 0.6f),
                            unselectedTextColor = White.copy(alpha = 0.6f)
                        )
                    )
                }
            }
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = Secondary,
                        contentColor = White
                    )
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedItem) {
                "news" -> NewsFragment()
                "store" -> com.example.gamerapp.ui.screens.home.StoreFragment()
                "profile" -> com.example.gamerapp.ui.screens.home.ProfileFragment()
            }
        }
    }
}