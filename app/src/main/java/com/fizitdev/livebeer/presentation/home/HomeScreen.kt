package com.fizitdev.livebeer.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fizitdev.livebeer.navigation.Routes
import com.fizitdev.livebeer.presentation.common.UnauthorizedMainScreen
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory

@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: HomeViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val content by viewModel.content.collectAsState()
    val isGuest by viewModel.isGuest.collectAsState()

    if (isGuest) {
        UnauthorizedMainScreen(
            onLoginClick = { navController.navigate(Routes.LOGIN) },
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(content)
        }
    }
}
