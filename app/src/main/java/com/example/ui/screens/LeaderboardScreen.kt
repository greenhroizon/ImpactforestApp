package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MilitaryTech
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.LeaderboardEntry
import com.example.data.model.LeaderboardScope
import com.example.data.model.StitchImages
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.DuoCard
import com.example.ui.components.HotlinkImage
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.formatIndianNumber
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@Composable
fun LeaderboardScreen(
    uiState: ImpactForestUiState,
    onSelectScope: (LeaderboardScope) -> Unit,
) {
    val impactColors = LocalImpactColors.current
    val first = uiState.podium.getOrNull(0)
    val second = uiState.podium.getOrNull(1)
    val third = uiState.podium.getOrNull(2)

    ResponsiveScreenContainer(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // 1. Full-Bleed Obsidian Arena + True Stepped 3D Podium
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
                            .padding(start = 20.dp, end = 20.dp, top = 16.dp),
                    ) {
                        // League Header
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = uiState.leaderboardScope.leagueTitle,
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = PureWhite,
                                )
                                Text(
                                    text = "Top 10 advance · 3 days left",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.76f),
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = impactColors.gold.copy(alpha = 0.18f),
                                border = BorderStroke(1.dp, impactColors.gold.copy(alpha = 0.45f)),
                            ) {
                                Box(
                                    modifier = Modifier.size(44.dp),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.EmojiEvents,
                                        contentDescription = "League Trophy",
                                        tint = impactColors.gold,
                                        modifier = Modifier.size(24.dp),
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Sleek Glass Segmented Control
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .background(PureWhite.copy(alpha = 0.10f))
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            LeaderboardScope.entries.forEach { scope ->
                                val isSelected = uiState.leaderboardScope == scope
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSelected) PureWhite else Color.Transparent)
                                        .clickable { onSelectScope(scope) }
                                        .padding(vertical = 8.dp)
                                        .testTag("lb_tab_${scope.name.lowercase()}"),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = scope.label,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) DeepForestGreen else PureWhite.copy(alpha = 0.8f),
                                        maxLines = 1,
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(22.dp))

                        // True Stepped 3D Podium Pedestals!
                        if (first != null && second != null && third != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.Bottom,
                            ) {
                                PodiumPedestalColumn(
                                    entry = second,
                                    pedestalHeight = 76.dp,
                                    ringColor = Color(0xFFCBD5E1),
                                    pedestalBrush = Brush.verticalGradient(
                                        listOf(Color(0xFF334155), Color(0xFF1E293B)),
                                    ),
                                    rankLabel = "2",
                                    avatarSize = 52.dp,
                                    modifier = Modifier.weight(1f),
                                )
                                PodiumPedestalColumn(
                                    entry = first,
                                    pedestalHeight = 104.dp,
                                    ringColor = impactColors.gold,
                                    pedestalBrush = Brush.verticalGradient(
                                        listOf(impactColors.gold, impactColors.goldDark),
                                    ),
                                    rankLabel = "1",
                                    avatarSize = 64.dp,
                                    isChampion = true,
                                    modifier = Modifier.weight(1.1f),
                                )
                                PodiumPedestalColumn(
                                    entry = third,
                                    pedestalHeight = 62.dp,
                                    ringColor = Color(0xFFEA8C55),
                                    pedestalBrush = Brush.verticalGradient(
                                        listOf(Color(0xFF7C4426), Color(0xFF532B17)),
                                    ),
                                    rankLabel = "3",
                                    avatarSize = 50.dp,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                }
            }

            // 2. Vasu Dev Rank Spotlight
            item {
                DuoCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    borderColor = impactColors.featherGreen,
                    lipColor = impactColors.featherGreenDark,
                    lipHeight = 3.dp,
                    contentPadding = PaddingValues(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Text(
                                text = uiState.leaderboardScope.userRank,
                                style = MaterialTheme.typography.headlineMedium,
                                color = DeepForestGreen,
                                modifier = Modifier.testTag("your_rank_text"),
                            )
                            HotlinkImage(
                                url = StitchImages.AVATAR_VASU,
                                contentDescription = "Vasu Dev avatar",
                                fallbackRes = R.drawable.img_forest_mascot,
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, impactColors.featherGreenDark, CircleShape),
                            )
                            Column {
                                Text(
                                    text = "You · ${uiState.profile.userName}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepForestGreen,
                                )
                                Text(
                                    text = "${formatIndianNumber(uiState.profile.totalTrees)} trees · ${uiState.profile.streakDays}d streak",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = impactColors.featherGreenDark,
                                )
                            }
                        }
                        Text(
                            text = "${formatIndianNumber(uiState.profile.forestPoints)} pts",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepForestGreen,
                        )
                    }
                }
            }

            // 3. Ranked League Table (#4-#12)
            item {
                DuoCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    contentPadding = PaddingValues(0.dp),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(impactColors.surfaceContainerLow)
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ArrowUpward,
                            contentDescription = null,
                            tint = impactColors.featherGreenDark,
                            modifier = Modifier.size(15.dp),
                        )
                        Text(
                            text = "PROMOTION ZONE · TOP 10 ADVANCE",
                            style = MaterialTheme.typography.labelSmall,
                            color = impactColors.featherGreenDark,
                        )
                    }

                    uiState.rankedList.forEachIndexed { index, entry ->
                        RankedLeaderRow(entry = entry)
                        if (entry.rank == 10 && index < uiState.rankedList.lastIndex) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(impactColors.flameSoft)
                                    .padding(horizontal = 16.dp, vertical = 6.dp),
                                horizontalArrangement = Arrangement.Center,
                            ) {
                                Text(
                                    text = "SAFE ZONE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = impactColors.flameDark,
                                )
                            }
                        } else if (index < uiState.rankedList.lastIndex) {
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

@Composable
private fun PodiumPedestalColumn(
    entry: LeaderboardEntry,
    pedestalHeight: Dp,
    ringColor: Color,
    pedestalBrush: Brush,
    rankLabel: String,
    avatarSize: Dp,
    isChampion: Boolean = false,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        if (isChampion) {
            Icon(
                imageVector = Icons.Filled.EmojiEvents,
                contentDescription = "First place crown",
                tint = ringColor,
                modifier = Modifier.size(22.dp),
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
        HotlinkImage(
            url = entry.avatarUrl,
            contentDescription = entry.name,
            fallbackRes = R.drawable.img_forest_mascot,
            modifier = Modifier
                .size(avatarSize)
                .clip(CircleShape)
                .border(3.dp, ringColor, CircleShape),
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = entry.shortName,
            style = MaterialTheme.typography.titleMedium,
            color = PureWhite,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
        )
        Text(
            text = "${entry.livingTrees} trees",
            style = MaterialTheme.typography.labelSmall,
            color = ringColor,
            maxLines = 1,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(pedestalHeight)
                .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .background(pedestalBrush),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier.padding(top = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "#$rankLabel",
                    style = MaterialTheme.typography.headlineMedium,
                    color = if (isChampion) DeepForestGreen else PureWhite,
                )
                Text(
                    text = "${formatIndianNumber(entry.points)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isChampion) DeepForestGreen.copy(alpha = 0.8f) else PureWhite.copy(alpha = 0.8f),
                )
            }
        }
    }
}

@Composable
private fun RankedLeaderRow(entry: LeaderboardEntry) {
    val impactColors = LocalImpactColors.current
    val badgeIcon = when (entry.badgeType) {
        "eco" -> Icons.Filled.Eco
        "military_tech" -> Icons.Filled.MilitaryTech
        else -> Icons.Filled.Verified
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                if (entry.isCurrentUser) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                } else {
                    Color.Transparent
                },
            )
            .padding(horizontal = 16.dp, vertical = 13.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.weight(1f),
        ) {
            Text(
                text = "${entry.rank}",
                style = MaterialTheme.typography.titleMedium,
                color = if (entry.isCurrentUser) impactColors.featherGreenDark else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(24.dp),
                textAlign = TextAlign.Center,
            )
            HotlinkImage(
                url = entry.avatarUrl,
                contentDescription = entry.name,
                fallbackRes = R.drawable.img_forest_mascot,
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .border(
                        1.5.dp,
                        if (entry.isCurrentUser) impactColors.featherGreen else impactColors.cardBorder,
                        CircleShape,
                    ),
            )
            Column {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = entry.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Icon(
                        imageVector = badgeIcon,
                        contentDescription = null,
                        tint = impactColors.skyBlue,
                        modifier = Modifier.size(14.dp),
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = "${entry.livingTrees} trees",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.LocalFireDepartment,
                            contentDescription = null,
                            tint = impactColors.flame,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = "${entry.streakDays}d",
                            style = MaterialTheme.typography.labelSmall,
                            color = impactColors.flameDark,
                        )
                    }
                }
            }
        }
        Text(
            text = "${formatIndianNumber(entry.points)} pts",
            style = MaterialTheme.typography.titleMedium,
            color = if (entry.isCurrentUser) impactColors.featherGreenDark else MaterialTheme.colorScheme.onSurface,
        )
    }
}
