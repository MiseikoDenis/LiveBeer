package com.fizitdev.livebeer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.fizitdev.livebeer.navigation.AppNavGraph
import com.fizitdev.livebeer.navigation.BOTTOM_BAR_ROUTES
import com.fizitdev.livebeer.navigation.BottomNavBar
import androidx.compose.runtime.CompositionLocalProvider
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory
import com.fizitdev.livebeer.ui.theme.LiveBeerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val appComponent = (application as LiveBeerApplication).appComponent
        appComponent.inject(this)
        val viewModelFactory = appComponent.viewModelFactory()
        enableEdgeToEdge()
        setContent {
            LiveBeerTheme {
                CompositionLocalProvider(LocalViewModelFactory provides viewModelFactory) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
private fun MainScreen() {
    val navController = rememberNavController()
    val currentBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = currentBackStackEntry?.destination?.route
    val showBottomBar = currentRoute in BOTTOM_BAR_ROUTES

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(navController = navController)
            }
        }
    ) { innerPadding ->
        AppNavGraph(
            navController = navController,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
