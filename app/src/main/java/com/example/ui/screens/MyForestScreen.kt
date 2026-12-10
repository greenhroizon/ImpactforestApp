package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.outlined.SatelliteAlt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.StitchImages
import com.example.data.model.TreeFilter
import com.example.data.model.TreeRecordEntity
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.HotlinkImage
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.formatIndianNumber
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.MonoMdTextStyle
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyForestScreen(
    uiState: ImpactForestUiState,
    onSelectTree: (TreeRecordEntity?) -> Unit,
    onSelectFilter: (TreeFilter) -> Unit,
    onManageMaintenance: () -> Unit,
) {
    val impactColors = LocalImpactColors.current

    ResponsiveScreenContainer(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // 1. Immersive Full-Bleed Satellite Canopy Map Stage
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(292.dp),
                    ) {
                        val mapWidth = maxWidth
                        val mapHeight = maxHeight

                        HotlinkImage(
                            url = StitchImages.FOREST_MAP_CANOPY,
                            contentDescription = "Aerial canopy map of Vasu's planting zones",
                            fallbackRes = R.drawable.img_duo_forest_banner,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        0f to DeepForestGreen.copy(alpha = 0.72f),
                                        0.38f to DeepForestGreen.copy(alpha = 0.16f),
                                        0.80f to DeepForestGreen.copy(alpha = 0.25f),
                                        1f to DeepForestGreen.copy(alpha = 0.65f),
                                    ),
                                ),
                        )

                        // Map Title + Live Pill Overlay
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .statusBarsPadding()
                                .padding(horizontal = 20.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column {
                                Text(
                                    text = "${uiState.profile.firstName}'s Forest",
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = PureWhite,
                                )
                                Text(
                                    text = "${uiState.allTreesCount} active zones · Tap pins to inspect",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.84f),
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PureWhite.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.28f)),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.SatelliteAlt,
                                        contentDescription = null,
                                        tint = impactColors.gold,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = "Live",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                    )
                                }
                            }
                        }

                        // Tappable Tree Pins
                        uiState.trees.take(6).forEachIndexed { idx, tree ->
                            val isHighlighted = (uiState.selectedTree?.uid == tree.uid) ||
                                (uiState.selectedTree == null && idx == 0)
                            val xOffset = (mapWidth * tree.pinOffsetXFraction)
                                .coerceIn(14.dp, mapWidth - 110.dp)
                            val yOffset = (mapHeight * tree.pinOffsetYFraction)
                                .coerceIn(106.dp, mapHeight - 64.dp)

                            Surface(
                                onClick = { onSelectTree(tree) },
                                modifier = Modifier
                                    .offset(x = xOffset, y = yOffset)
                                    .minimumInteractiveComponentSize()
                                    .testTag("tree_pin_${tree.shortPin}"),
                                shape = RoundedCornerShape(50),
                                color = if (isHighlighted) impactColors.gold else PureWhite,
                                border = BorderStroke(
                                    2.dp,
                                    if (isHighlighted) PureWhite else impactColors.featherGreen,
                                ),
                                shadowElevation = 6.dp,
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Park,
                                        contentDescription = null,
                                        tint = if (isHighlighted) DeepForestGreen else impactColors.featherGreenDark,
                                        modifier = Modifier.size(14.dp),
                                    )
                                    Text(
                                        text = tree.shortPin,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DeepForestGreen,
                                    )
                                }
                            }
                        }
                    }

                    // Overlapping Floating Metric Summary Card
                    DuoCard(
                        cornerRadius = 22.dp,
                        lipHeight = 4.dp,
                        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = (-24).dp)
                            .padding(horizontal = 20.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            ForestMetricColumn(
                                value = formatIndianNumber(uiState.profile.totalTrees),
                                label = "Trees",
                                accent = impactColors.featherGreenDark,
                            )
                            VerticalDivider(
                                modifier = Modifier.height(28.dp),
                                color = impactColors.cardBorder,
                            )
                            ForestMetricColumn(
                                value = "98.6%",
                                label = "Survival",
                                accent = impactColors.skyBlueDark,
                            )
                            VerticalDivider(
                                modifier = Modifier.height(28.dp),
                                color = impactColors.cardBorder,
                            )
                            ForestMetricColumn(
                                value = uiState.estimatedCo2Tonnes,
                                label = "CO₂ / yr",
                                accent = impactColors.goldDark,
                            )
                        }
                    }
                }
            }

            // 2. Clean Filter Pills
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    TreeFilter.entries.forEach { filter ->
                        val isSelected = uiState.selectedTreeFilter == filter
                        DuoButton(
                            onClick = { onSelectFilter(filter) },
                            containerColor = if (isSelected) DeepForestGreen else MaterialTheme.colorScheme.surface,
                            lipColor = if (isSelected) impactColors.obsidianHeroShadow else impactColors.cardLip,
                            borderColor = if (isSelected) null else impactColors.cardBorder,
                            contentColor = if (isSelected) PureWhite else MaterialTheme.colorScheme.onSurface,
                            lipHeight = 3.dp,
                            cornerRadius = 14.dp,
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 9.dp),
                            modifier = Modifier.testTag("forest_filter_${filter.name.lowercase()}"),
                        ) {
                            Text(
                                text = filter.label,
                                style = MaterialTheme.typography.labelMedium,
                            )
                        }
                    }
                }
            }

            // 3. Collection Header
            item {
                SectionHeader(
                    title = "Tree Collection",
                    subtitle = "${uiState.trees.size} verified records · Tap to inspect",
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }

            // 4. Clean Editorial Tree Record Cards
            itemsIndexed(uiState.trees, key = { _, item -> item.uid }) { index, tree ->
                val statusColor = when (tree.statusBadge.lowercase()) {
                    "thriving" -> impactColors.featherGreenDark
                    "verified" -> impactColors.skyBlueDark
                    else -> impactColors.goldDark
                }
                val statusBg = when (tree.statusBadge.lowercase()) {
                    "thriving" -> MaterialTheme.colorScheme.primaryContainer
                    "verified" -> impactColors.skyBlueSoft
                    else -> impactColors.goldSoft
                }

                DuoCard(
                    onClick = { onSelectTree(tree) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("tree_card_$index"),
                    contentPadding = PaddingValues(16.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tree.code,
                                style = MonoMdTextStyle,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = tree.species,
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = statusBg,
                        ) {
                            Text(
                                text = tree.statusBadge,
                                style = MaterialTheme.typography.labelSmall,
                                color = statusColor,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        DuoProgressBar(
                            progress = tree.healthPercent / 100f,
                            fillColor = impactColors.featherGreen,
                            height = 8.dp,
                            modifier = Modifier.weight(1f),
                        )
                        Text(
                            text = "${tree.healthPercent}% · ${tree.heightMeters}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = impactColors.cardBorder.copy(alpha = 0.65f))
                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text(
                            text = "${tree.locationLabel} · ${tree.maintenanceLabel}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = tree.plantingDate,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Planting zones and health data shown are illustrative demo records.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                )
            }
        }
    }

    val selectedTree = uiState.selectedTree
    if (selectedTree != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { onSelectTree(null) },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = selectedTree.code,
                            style = MonoMdTextStyle,
                            color = impactColors.featherGreenDark,
                        )
                        Text(
                            text = selectedTree.species,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    Surface(
                        onClick = { onSelectTree(null) },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(34.dp),
                        shape = CircleShape,
                        color = impactColors.surfaceContainerLow,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Close tree details",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(impactColors.surfaceContainerLow)
                        .padding(16.dp),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            DetailCell(
                                label = "Status",
                                value = selectedTree.detailStatus,
                                valueColor = impactColors.featherGreenDark,
                                modifier = Modifier.weight(1f),
                            )
                            DetailCell(
                                label = "Height & Health",
                                value = "${selectedTree.heightMeters} · ${selectedTree.healthPercent}%",
                                valueColor = impactColors.skyBlueDark,
                                modifier = Modifier.weight(1f),
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            DetailCell(
                                label = "Planted",
                                value = selectedTree.plantingDate,
                                valueColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f),
                            )
                            DetailCell(
                                label = "Zone",
                                value = selectedTree.locationLabel,
                                valueColor = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }

                DuoButton(
                    onClick = {
                        onSelectTree(null)
                        onManageMaintenance()
                    },
                    containerColor = impactColors.featherGreen,
                    lipColor = impactColors.featherGreenDark,
                    contentColor = PureWhite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("manage_maintenance_button"),
                ) {
                    Text(
                        text = "MANAGE CARE PLAN",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun ForestMetricColumn(
    value: String,
    label: String,
    accent: Color,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = accent,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun DetailCell(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = valueColor,
        )
    }
}
