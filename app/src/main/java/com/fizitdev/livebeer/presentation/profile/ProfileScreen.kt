package com.fizitdev.livebeer.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fizitdev.livebeer.R
import com.fizitdev.livebeer.navigation.Routes
import com.fizitdev.livebeer.presentation.common.UnauthorizedMainScreen
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory

@Composable
fun ProfileScreen(
    navController: NavHostController,
    viewModel: ProfileViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val content by viewModel.content.collectAsState()
    val loggedOut by viewModel.loggedOut.collectAsState()
    val isGuest by viewModel.isGuest.collectAsState()

    LaunchedEffect(loggedOut) {
        if (loggedOut) {
            navController.navigate(Routes.AUTH_CHOICE)
            viewModel.onLogoutHandled()
        }
    }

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
            Text(
                text = content,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                modifier = Modifier
                    .fillMaxWidth(),
                onClick = { viewModel.onLogoutClicked() }
            ) {
                Text(stringResource(R.string.auth_logout))
            }
        }
    }
}
