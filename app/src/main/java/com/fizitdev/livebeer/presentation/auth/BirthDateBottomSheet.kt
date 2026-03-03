package com.fizitdev.livebeer.presentation.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fizitdev.livebeer.R
import java.util.Calendar
import java.util.Locale
import java.util.concurrent.TimeUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BirthDatePicker(
    show: Boolean,
    initialEpochDay: Long?,
    onConfirm: (Long) -> Unit,
    onDismiss: () -> Unit,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        val blurRadius = if (show) 16.dp else 0.dp

        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(blurRadius)
        ) {
            content()
        }

        if (show) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = onDismiss,
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.background
            ) {
                BirthDateBottomSheetContent(
                    initialEpochDay = initialEpochDay,
                    onConfirm = {
                        onConfirm(it)
                        onDismiss()
                    },
                    onCancel = onDismiss
                )
            }
        }
    }
}

@Composable
private fun BirthDateBottomSheetContent(
    initialEpochDay: Long?,
    onConfirm: (Long) -> Unit,
    onCancel: () -> Unit
) {
    val todayCal = remember { Calendar.getInstance() }
    val currentYear = todayCal.get(Calendar.YEAR)

    val initialCal = remember(initialEpochDay) {
        Calendar.getInstance().apply {
            timeInMillis = if (initialEpochDay != null) {
                TimeUnit.DAYS.toMillis(initialEpochDay)
            } else {
                todayCal.timeInMillis
            }
        }
    }

    var selectedDay by remember { mutableIntStateOf(initialCal.get(Calendar.DAY_OF_MONTH)) }
    var selectedMonth by remember { mutableIntStateOf(initialCal.get(Calendar.MONTH) + 1) }
    var selectedYear by remember { mutableIntStateOf(initialCal.get(Calendar.YEAR)) }

    val years = remember {
        (currentYear - 100..currentYear).toList()
    }

    val months = remember {
        val cal = Calendar.getInstance()
        val locale = Locale.getDefault()
        (0..11).map { monthIndex ->
            cal.set(Calendar.MONTH, monthIndex)
            cal.set(Calendar.DAY_OF_MONTH, 1)
            cal.getDisplayName(Calendar.MONTH, Calendar.SHORT, locale) ?: (monthIndex + 1).toString()
        }
    }

    val daysInMonth = remember(selectedYear, selectedMonth) {
        val cal = Calendar.getInstance().apply {
            set(Calendar.YEAR, selectedYear)
            set(Calendar.MONTH, selectedMonth - 1)
        }
        cal.getActualMaximum(Calendar.DAY_OF_MONTH)
    }

    if (selectedDay > daysInMonth) {
        selectedDay = daysInMonth
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onCancel) {
                Text(
                    text = stringResource(android.R.string.cancel),
                    color = MaterialTheme.colorScheme.inversePrimary
                )
            }

            Text(
                text = stringResource(R.string.birth_date_title),
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            TextButton(onClick = {
                val cal = Calendar.getInstance().apply {
                    set(Calendar.YEAR, selectedYear)
                    set(Calendar.MONTH, selectedMonth - 1)
                    set(Calendar.DAY_OF_MONTH, selectedDay)
                }
                val epochDay = TimeUnit.MILLISECONDS.toDays(cal.timeInMillis)
                onConfirm(epochDay)
            }) {
                Text(
                    text = stringResource(R.string.birth_date_done),
                    color = MaterialTheme.colorScheme.inversePrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DateWheel(
                modifier = Modifier.weight(1f),
                items = (1..daysInMonth).map { it.toString() },
                selectedIndex = selectedDay - 1,
                onItemSelected = { selectedDay = it + 1 }
            )

            DateWheel(
                modifier = Modifier.weight(1f),
                items = months,
                selectedIndex = selectedMonth - 1,
                onItemSelected = { selectedMonth = it + 1 }
            )

            DateWheel(
                modifier = Modifier.weight(1f),
                items = years.map { it.toString() },
                selectedIndex = years.indexOf(selectedYear),
                onItemSelected = { selectedYear = years[it] }
            )
        }
    }
}

@Composable
private fun DateWheel(
    modifier: Modifier,
    items: List<String>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit
) {
    val safeIndex = selectedIndex.coerceIn(0, (items.size - 1).coerceAtLeast(0))
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = safeIndex)

    LaunchedEffect(safeIndex, items.size) {
        if (items.isNotEmpty()) {
            listState.scrollToItem(safeIndex)
        }
    }

    LazyColumn(
        modifier = modifier.height(180.dp),
        state = listState,
        contentPadding = PaddingValues(vertical = 72.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(items.indices.toList()) { index ->
            val isSelected = index == safeIndex
            Text(
                text = items[index],
                fontSize = if (isSelected) 20.sp else 16.sp,
                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                color = if (isSelected) MaterialTheme.colorScheme.onBackground
                else MaterialTheme.colorScheme.inverseSurface,
                modifier = Modifier
                    .padding(vertical = 4.dp)
                    .clickable { onItemSelected(index) }
            )
        }
    }
}
