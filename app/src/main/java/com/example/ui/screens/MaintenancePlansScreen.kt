package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.CareTier
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.CanopyProgressRing
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.ImpactBackIconButton
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.formatRupees
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.DeepForestShadow
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@Composable
fun MaintenancePlansScreen(
    uiState: ImpactForestUiState,
    onBack: () -> Unit,
    onSelectCareTier: (Int) -> Unit,
) {
    val impactColors = LocalImpactColors.current
    val tiers = CareTier.entries

    ResponsiveScreenContainer(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // 1. Full-Bleed Obsidian Care Shield Hero with Survival Ring
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)),
                ) {
                    BotanicalHeroBackdrop(modifier = Modifier.matchParentSize())

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .statusBarsPadding()
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(18.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                            ) {
                                ImpactBackIconButton(onClick = onBack, onDark = true)
                                Text(
                                    text = "Care Plans",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = PureWhite,
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = if (uiState.profile.autoRenewMaintenance) {
                                    impactColors.featherGreen.copy(alpha = 0.22f)
                                } else {
                                    impactColors.flame.copy(alpha = 0.25f)
                                },
                                border = BorderStroke(
                                    1.dp,
                                    if (uiState.profile.autoRenewMaintenance) impactColors.featherGreen else impactColors.flame,
                                ),
                            ) {
                                Text(
                                    text = if (uiState.profile.autoRenewMaintenance) "Auto-Renew" else "Paused",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.WaterDrop,
                                        contentDescription = null,
                                        tint = impactColors.skyBlue,
                                        modifier = Modifier.size(15.dp),
                                    )
                                    Text(
                                        text = "${uiState.maintenanceGroups} ACTIVE GROUPS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = impactColors.gold,
                                    )
                                }
                                Text(
                                    text = "${formatRupees(uiState.monthlyMaintenanceCost)}/mo",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = PureWhite,
                                )
                                Text(
                                    text = "Next ranger visit · 01 Jan 2027",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.78f),
                                )
                            }

                            CanopyProgressRing(
                                progress = 0.986f,
                                centerTitle = "98.6%",
                                centerSubtitle = "ALIVE",
                                size = 88.dp,
                                strokeWidth = 8.dp,
                                ringColor = impactColors.skyBlue,
                                trackColor = PureWhite.copy(alpha = 0.16f),
                                titleColor = PureWhite,
                                subtitleColor = PureWhite.copy(alpha = 0.72f),
                            )
                        }

                        Spacer(modifier = Modifier.height(2.dp))
                    }
                }
            }

            // 2. Care Tier 2x2 Selector
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Care Intensity",
                        subtitle = "Per 20-tree group · Structured watering lifts survival from 45% to 98%+",
                    )
                    tiers.chunked(2).forEach { rowTiers ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            rowTiers.forEach { tier ->
                                val isSelected = uiState.profile.maintenanceTierRate == tier.ratePerGroup
                                DuoCard(
                                    onClick = { onSelectCareTier(tier.ratePerGroup) },
                                    containerColor = if (isSelected) DeepForestGreen else MaterialTheme.colorScheme.surface,
                                    borderColor = if (isSelected) impactColors.featherGreen else impactColors.cardBorder,
                                    lipColor = if (isSelected) DeepForestShadow else impactColors.cardLip,
                                    cornerRadius = 18.dp,
                                    lipHeight = 3.dp,
                                    contentPadding = PaddingValues(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("care_tier_${tier.ratePerGroup}"),
                                ) {
                                    Text(
                                        text = if (isSelected) "${tier.label} · Active" else tier.label,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) impactColors.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${formatRupees(tier.ratePerGroup)}/mo",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = if (isSelected) PureWhite else MaterialTheme.colorScheme.onSurface,
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = tier.tagline,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isSelected) PureWhite.copy(alpha = 0.78f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Regional Zone Health Tracker
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Zone Health",
                        subtitle = "Live ranger telemetry across your 4 zones",
                    )
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(18.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            uiState.maintenanceZones.forEach { zone ->
                                val fillColor = when (zone.accentKind) {
                                    "blue" -> impactColors.skyBlue
                                    "gold" -> impactColors.gold
                                    "purple" -> impactColors.purple
                                    else -> impactColors.featherGreen
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Text(
                                            text = zone.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                        Text(
                                            text = "${zone.healthyCount}/${zone.totalCount}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    DuoProgressBar(
                                        progress = zone.healthyCount.toFloat() / zone.totalCount.toFloat(),
                                        fillColor = fillColor,
                                        height = 10.dp,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 4. Clean Ranger Care Log
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Ranger Log",
                        subtitle = "${uiState.maintenanceLogs.size} verified field visits",
                    )
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 6.dp),
                    ) {
                        uiState.maintenanceLogs.forEachIndexed { idx, log ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    modifier = Modifier.weight(1f),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.CheckCircle,
                                        contentDescription = null,
                                        tint = impactColors.featherGreen,
                                        modifier = Modifier.size(19.dp),
                                    )
                                    Column {
                                        Text(
                                            text = log.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                        Text(
                                            text = log.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                }
                                Text(
                                    text = log.status,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = impactColors.featherGreenDark,
                                )
                            }
                            if (idx < uiState.maintenanceLogs.lastIndex) {
                                HorizontalDivider(
                                    color = impactColors.cardBorder.copy(alpha = 0.65f),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
