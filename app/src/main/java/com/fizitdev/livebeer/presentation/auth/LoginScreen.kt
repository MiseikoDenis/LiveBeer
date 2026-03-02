package com.fizitdev.livebeer.presentation.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fizitdev.livebeer.R
import com.fizitdev.livebeer.navigation.Routes
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory

@Composable
fun LoginScreen(
    navController: NavHostController,
    viewModel: LoginViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(state.success) {
        if (state.success) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.AUTH_CHOICE) { inclusive = true }
            }
            viewModel.onSuccessHandled()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        val backColor = MaterialTheme.colorScheme.inversePrimary

        IconButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                navController.popBackStack(Routes.AUTH_CHOICE, inclusive = false)
            }
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                    contentDescription = stringResource(R.string.auth_back),
                    tint = backColor
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.auth_back),
                    style = MaterialTheme.typography.bodyLarge,
                    color = backColor
                )
            }
        }

        Spacer(modifier = Modifier.height(56.dp))

        Text(
            text = stringResource(R.string.auth_login_title),
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Start
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.auth_phone_label),
            color = MaterialTheme.colorScheme.inverseSurface,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 4.dp)
        )

        TextField(
            value = state.phone,
            onValueChange = viewModel::onPhoneChanged,
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            singleLine = true,
            textStyle = MaterialTheme.typography.titleLarge,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                unfocusedIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                disabledIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                errorIndicatorColor = androidx.compose.ui.graphics.Color.Transparent,
                focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                disabledContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                errorContainerColor = androidx.compose.ui.graphics.Color.Transparent
            )
        )

        if (state.error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            val errorText = when (state.error) {
                LoginError.EMPTY_PHONE -> stringResource(R.string.auth_login_error_empty)
                LoginError.NOT_FOUND -> stringResource(R.string.auth_login_error_not_found)
                else -> ""
            }
            Text(
                text = errorText,
                color = MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            onClick = { viewModel.onSubmit() },
            enabled = !state.isSubmitting,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            shape = MaterialTheme.shapes.small
        ) {
            Text(text = stringResource(R.string.auth_login_button))
        }

        Spacer(modifier = Modifier.height(16.dp))

        val noAccountText = stringResource(R.string.auth_login_no_account)
        val registerText = stringResource(R.string.auth_register)
        val fullText = "$noAccountText $registerText"
        val start = fullText.indexOf(registerText)
        val annotated: AnnotatedString = if (start >= 0) {
            buildAnnotatedString {
                append(fullText)
                addStyle(
                    style = SpanStyle(color = MaterialTheme.colorScheme.inversePrimary),
                    start = start,
                    end = start + registerText.length
                )
            }
        } else {
            AnnotatedString(fullText)
        }

        Text(
            text = annotated,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { navController.navigate(Routes.REGISTER) },
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.Center
        )
    }
}
