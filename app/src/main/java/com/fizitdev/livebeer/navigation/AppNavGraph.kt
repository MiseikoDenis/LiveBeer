package com.fizitdev.livebeer.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.fizitdev.livebeer.screen.home.HomeScreen
import com.fizitdev.livebeer.screen.info.InfoScreen
import com.fizitdev.livebeer.screen.profile.ProfileScreen
import com.fizitdev.livebeer.screen.shop.ShopScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier
    ) {
        navigation(
            route = NavTab.HOME.route,
            startDestination = "home_root"
        ) {
            composable("home_root") { HomeScreen() }
        }

        navigation(
            route = NavTab.INFO.route,
            startDestination = "info_root"
        ) {
            composable("info_root") { InfoScreen() }
        }

        navigation(
            route = NavTab.SHOP.route,
            startDestination = "shop_root"
        ) {
            composable("shop_root") { ShopScreen() }
        }

        navigation(
            route = NavTab.PROFILE.route,
            startDestination = "profile_root"
        ) {
            composable("profile_root") { ProfileScreen() }
        }
    }
}
