package com.fizitdev.livebeer.presentation.info

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.fizitdev.livebeer.R
import com.fizitdev.livebeer.domain.model.InfoItem
import com.fizitdev.livebeer.presentation.util.LocalViewModelFactory
import com.fizitdev.livebeer.ui.theme.AppLabelGray
import com.fizitdev.livebeer.ui.theme.AppProfilePhoneBackground

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(
    viewModel: InfoViewModel = viewModel(factory = LocalViewModelFactory.current)
) {
    val state by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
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
                .padding(start = 24.dp, end = 24.dp, top = 24.dp)
        ) {
            Text(
                text = stringResource(R.string.screen_info),
                style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(16.dp))

            InfoTabs(
                selectedTab = state.selectedTab,
                onTabSelected = viewModel::onTabSelected
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (state.isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = stringResource(R.string.screen_info))
                }
            } else {
                val items = when (state.selectedTab) {
                    InfoTab.PROMOTIONS -> state.promotions
                    InfoTab.NEWS -> state.news
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        InfoListItem(
                            item = item,
                            onClick = { viewModel.onItemSelected(item, state.selectedTab) }
                        )
                    }
                }
            }
        }

        val selectedItem = state.selectedItem
        val selectedTab = state.selectedItemTab
        if (selectedItem != null && selectedTab != null) {
            val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
            ModalBottomSheet(
                onDismissRequest = { viewModel.onDetailClosed() },
                sheetState = sheetState,
                dragHandle = null,
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = { WindowInsets(0, 0, 0, 0) }
            ) {
                InfoDetailContent(
                    item = selectedItem,
                    tab = selectedTab,
                    onClose = { viewModel.onDetailClosed() }
                )
            }
        }
    }
}

@Composable
private fun InfoTabs(
    selectedTab: InfoTab,
    onTabSelected: (InfoTab) -> Unit
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxWidth()
            .height(32.dp)
            .background(AppProfilePhoneBackground, shape = MaterialTheme.shapes.medium)
            .padding(2.dp)
    ) {
        val tabWidth = maxWidth / 2
        val targetOffset = when (selectedTab) {
            InfoTab.PROMOTIONS -> 0.dp
            InfoTab.NEWS -> tabWidth
        }
        val animatedOffset = animateDpAsState(
            targetValue = targetOffset,
            animationSpec = tween(durationMillis = 250),
            label = "tabOffset"
        )

        Box(
            modifier = Modifier
                .offset(x = animatedOffset.value)
                .width(tabWidth)
                .height(28.dp)
                .background(
                    color = MaterialTheme.colorScheme.background,
                    shape = MaterialTheme.shapes.medium
                )
        )

        Row(
            modifier = Modifier
                .fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val selected = selectedTab == InfoTab.PROMOTIONS
            InfoTabLabel(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.info_tab_promotions),
                selected = selected,
                onClick = { onTabSelected(InfoTab.PROMOTIONS) }
            )

            InfoTabLabel(
                modifier = Modifier.weight(1f),
                text = stringResource(R.string.info_tab_news),
                selected = !selected,
                onClick = { onTabSelected(InfoTab.NEWS) }
            )
        }
    }
}

@Composable
private fun InfoTabLabel(
    modifier: Modifier,
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val textColor = if (selected) {
        MaterialTheme.colorScheme.onBackground
    } else {
        AppLabelGray
    }

    Box(
        modifier = modifier
            .fillMaxHeight()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1
        )
    }
}

@Composable
private fun InfoListItem(
    item: InfoItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .clickable { onClick() },
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = item.imageUrl,
                contentDescription = null,
                placeholder = painterResource(id = R.drawable.info_placeholder),
                error = painterResource(id = R.drawable.info_placeholder),
                modifier = Modifier
                    .padding(start = 16.dp)
                    .size(64.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = item.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = AppLabelGray,
                    fontSize = 12.sp
                )
            }
        }
    }
}
