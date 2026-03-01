package com.fizitdev.livebeer.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.fizitdev.livebeer.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavBar(
    navController: NavController,
    tabs: List<NavTab> = NavTab.entries
) {
    val backStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = backStackEntry?.destination?.route
    val colorScheme = MaterialTheme.colorScheme

    CompositionLocalProvider(LocalRippleConfiguration provides null) {
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .height(82.dp)
                .shadow(8.dp, spotColor = Color.Black.copy(alpha = 0.3f)),
            containerColor = colorScheme.surfaceVariant,
            tonalElevation = 0.dp
        ) {
            tabs.forEachIndexed { index, tab ->
                val selected = currentRoute == tab.route || currentRoute == "${tab.route}_root"
                val edgePadding = when (index) {
                    0 -> Modifier.padding(start = 8.dp)
                    tabs.lastIndex -> Modifier.padding(end = 8.dp)
                    else -> Modifier
                }
                NavigationBarItem(
                    modifier = Modifier.weight(1f).then(edgePadding),
                    selected = selected,
                    onClick = {
                        if (!selected) {
                            navController.navigate(tab.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    icon = {
                        Icon(
                            imageVector = when (tab) {
                                NavTab.HOME -> ImageVector.vectorResource(R.drawable.home)
                                NavTab.INFO -> ImageVector.vectorResource(R.drawable.info)
                                NavTab.SHOP -> ImageVector.vectorResource(R.drawable.shopping_cart)
                                NavTab.PROFILE -> ImageVector.vectorResource(R.drawable.user)
                            },
                            contentDescription = stringResource(tab.titleResId)
                        )
                    },
                    label = { Text(stringResource(tab.titleResId)) },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent,
                        selectedIconColor = colorScheme.primary,
                        selectedTextColor = colorScheme.primary,
                        unselectedIconColor = colorScheme.onSurfaceVariant,
                        unselectedTextColor = colorScheme.onSurfaceVariant
                    ),
                )
            }
        }
    }
}
