package com.fizitdev.livebeer.navigation

import com.fizitdev.livebeer.R

val BOTTOM_BAR_ROUTES = setOf(
    "home_root",
    "info_root",
    "shop_root",
    "profile_root"
)

enum class NavTab(
    val route: String,
    val titleResId: Int
) {
    HOME("home", R.string.tab_home),
    INFO("info", R.string.tab_info),
    SHOP("shop", R.string.tab_shop),
    PROFILE("profile", R.string.tab_profile)
}

object Routes {
    const val AUTH_CHOICE = "auth_choice"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val INFO = "info"
    const val SHOP = "shop"
    const val PROFILE = "profile"
}
