package com.fizitdev.livebeer.presentation.profile

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fizitdev.livebeer.BuildConfig
import com.fizitdev.livebeer.R
import com.fizitdev.livebeer.navigation.Routes
import com.fizitdev.livebeer.presentation.auth.BirthDatePicker
import com.fizitdev.livebeer.presentation.common.UnauthorizedMainScreen
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory
import com.fizitdev.livebeer.ui.theme.AppProfilePhoneBackground
import com.fizitdev.livebeer.ui.theme.AppProfilePhoneText
import com.fizitdev.livebeer.ui.theme.AppSwitchThumb
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavHostController,
    viewModel: ProfileViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val state by viewModel.uiState.collectAsState()
    val loggedOut by viewModel.loggedOut.collectAsState()
    val isGuest by viewModel.isGuest.collectAsState()

    LaunchedEffect(loggedOut) {
        if (loggedOut) {
            navController.navigate(Routes.AUTH_CHOICE) {
                popUpTo(Routes.AUTH_CHOICE) { inclusive = true }
            }
            viewModel.onLogoutHandled()
        }
    }

    if (isGuest) {
        UnauthorizedMainScreen(
            onLoginClick = { navController.navigate(Routes.LOGIN) },
        )
        return
    }

    val dateFormatter = remember {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    }
    val birthDateText = state.birthEpochDay?.let {
        val millis = TimeUnit.DAYS.toMillis(it)
        dateFormatter.format(Date(millis))
    } ?: ""

    var showDatePicker by remember { mutableStateOf(false) }

    BirthDatePicker(
        show = showDatePicker,
        initialEpochDay = state.birthEpochDay,
        onConfirm = { epochDay ->
            viewModel.onBirthDateChanged(epochDay)
        },
        onDismiss = { showDatePicker = false }
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            val context = LocalContext.current

            Image(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter),
                painter = painterResource(id = R.drawable.profile_top),
                contentDescription = null,
                contentScale = ContentScale.FillWidth
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(id = R.string.screen_profile),
                        style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = { viewModel.onLogoutClicked() }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.log_out),
                            contentDescription = stringResource(R.string.auth_logout),
                            tint = MaterialTheme.colorScheme.inverseSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    Text(
                        text = stringResource(R.string.auth_name_label),
                        color = MaterialTheme.colorScheme.inverseSurface,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp)
                    )
                    OutlinedTextField(
                        value = state.name,
                        onValueChange = viewModel::onNameChanged,
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.background,
                            unfocusedContainerColor = MaterialTheme.colorScheme.background,
                            disabledContainerColor = MaterialTheme.colorScheme.background,
                            errorContainerColor = MaterialTheme.colorScheme.background
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = stringResource(R.string.auth_birth_label),
                        color = MaterialTheme.colorScheme.inverseSurface,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp)
                    )
                    OutlinedTextField(
                        value = birthDateText,
                        onValueChange = {},
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showDatePicker = true },
                        enabled = false,
                        readOnly = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = MaterialTheme.colorScheme.background,
                            unfocusedContainerColor = MaterialTheme.colorScheme.background,
                            disabledContainerColor = MaterialTheme.colorScheme.background,
                            errorContainerColor = MaterialTheme.colorScheme.background
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = stringResource(R.string.auth_phone_label),
                        color = MaterialTheme.colorScheme.inverseSurface,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 4.dp)
                    )
                    OutlinedTextField(
                        value = state.phone,
                        onValueChange = {},
                        modifier = Modifier.fillMaxWidth(),
                        enabled = false,
                        readOnly = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = AppProfilePhoneBackground,
                            unfocusedContainerColor = AppProfilePhoneBackground,
                            disabledContainerColor = AppProfilePhoneBackground,
                            errorContainerColor = AppProfilePhoneBackground,
                            disabledTextColor = AppProfilePhoneText,
                            focusedTextColor = AppProfilePhoneText,
                            unfocusedTextColor = AppProfilePhoneText
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    val supportLink = stringResource(R.string.profile_phone_help_link)
                    val fullText = stringResource(R.string.profile_phone_help, supportLink)
                    val start = fullText.indexOf(supportLink)
                    val annotated: AnnotatedString = if (start >= 0) {
                        buildAnnotatedString {
                            append(fullText)
                            addStyle(
                                style = SpanStyle(color = MaterialTheme.colorScheme.inversePrimary),
                                start = start,
                                end = start + supportLink.length
                            )
                        }
                    } else {
                        AnnotatedString(fullText)
                    }

                    Text(
                        text = annotated,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.inverseSurface,
                        modifier = Modifier.clickable {
                            if (start >= 0) {
                                Toast
                                    .makeText(context, "Тех Поддержка", Toast.LENGTH_SHORT)
                                    .show()
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .background(AppProfilePhoneBackground)
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            modifier = Modifier.weight(1f),
                            text = stringResource(R.string.profile_sms_label),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Switch(
                            checked = state.smsNotificationsEnabled,
                            onCheckedChange = viewModel::onSmsNotificationsChanged,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = AppSwitchThumb,
                                checkedTrackColor = MaterialTheme.colorScheme.inversePrimary,
                                uncheckedThumbColor = AppSwitchThumb,
                                uncheckedTrackColor = MaterialTheme.colorScheme.outline
                            )
                        )
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(1.dp)
                            .background(AppProfilePhoneBackground)
                    )

                    Text(
                        text = stringResource(R.string.profile_delete_account),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error,
                        modifier = Modifier
                            .clickable { viewModel.onDeleteAccountClicked() }
                            .padding(vertical = 18.dp)
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        onClick = { viewModel.onSaveClicked() },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            text = stringResource(R.string.profile_save),
                            textAlign = TextAlign.Center,
                            fontSize = 16.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = stringResource(
                            R.string.profile_app_version,
                            BuildConfig.VERSION_NAME
                        ),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.inverseSurface,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp),
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}
