package com.fizitdev.livebeer.presentation.auth

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBackIos
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.fizitdev.livebeer.R
import com.fizitdev.livebeer.navigation.Routes
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    navController: NavHostController,
    viewModel: RegisterViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val state by viewModel.uiState.collectAsState()
    val dateFormatter = remember {
        SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
    }
    val birthDateText = state.birthEpochDay?.let {
        val millis = TimeUnit.DAYS.toMillis(it)
        dateFormatter.format(Date(millis))
    } ?: ""

    LaunchedEffect(state.success) {
        if (state.success) {
            navController.navigate(Routes.HOME) {
                popUpTo(Routes.AUTH_CHOICE) { inclusive = true }
            }
            viewModel.onSuccessHandled()
        }
    }

    var showDatePicker by remember { mutableStateOf(false) }

    val context = LocalContext.current

    BirthDatePicker(
        show = showDatePicker,
        initialEpochDay = state.birthEpochDay,
        onConfirm = { epochDay ->
            viewModel.onBirthDateSelected(epochDay)
        },
        onDismiss = { showDatePicker = false }
    ) {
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
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBackIos,
                        contentDescription = stringResource(R.string.auth_back),
                        tint = backColor
                    )
                    Text(
                        text = stringResource(R.string.auth_back),
                        style = MaterialTheme.typography.bodyLarge,
                        color = backColor,
                    )
                }
            }

            Spacer(modifier = Modifier.height(56.dp))

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = stringResource(R.string.auth_register_title),
                    style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.auth_register_text),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.inverseSurface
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
                OutlinedTextField(
                    value = state.phone,
                    onValueChange = viewModel::onPhoneChanged,
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.number_placeholder),
                            color = MaterialTheme.colorScheme.inverseSurface
                        )
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.auth_name_label),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp)
                )
                OutlinedTextField(
                    value = state.name,
                    onValueChange = viewModel::onNameChanged,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.name_placeholder),
                            color = MaterialTheme.colorScheme.inverseSurface
                        )
                    }
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = stringResource(R.string.auth_birth_label),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    style = MaterialTheme.typography.bodySmall,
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
                    placeholder = {
                        Text(
                            text = stringResource(R.string.date_placeholder),
                            color = MaterialTheme.colorScheme.inverseSurface
                        )
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = state.isAgreementChecked,
                        onCheckedChange = viewModel::onAgreementChanged,
                        colors = CheckboxDefaults.colors(
                            checkedColor = MaterialTheme.colorScheme.primary,
                            uncheckedColor = MaterialTheme.colorScheme.outline,
                            checkmarkColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )

                    val fullText = stringResource(R.string.auth_agreement)
                    val linkText = stringResource(R.string.auth_agreement_link)
                    val start = fullText.indexOf(linkText)
                    val annotated: AnnotatedString = if (start >= 0) {
                        buildAnnotatedString {
                            append(fullText)
                            addStyle(
                                style = SpanStyle(color = MaterialTheme.colorScheme.inversePrimary),
                                start = start,
                                end = start + linkText.length
                            )
                        }
                    } else {
                        AnnotatedString(fullText)
                    }

                    Text(
                        text = annotated,
                        modifier = Modifier
                            .weight(1f)
                            .clickable {
                                if (start >= 0) {
                                    Toast.makeText(
                                        context,
                                        context.getString(R.string.auth_agreement_toast),
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                if (state.hasValidationError) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.auth_form_error),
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
                    Text(text = stringResource(R.string.auth_register_button))
                }
            }
        }
    }
}
