package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Redeem
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.DailyQuest
import com.example.data.model.MonthlyChartPoint
import com.example.data.model.SponsorshipEventEntity
import com.example.data.model.StitchImages
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.CanopyProgressRing
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.ForestJourneyPath
import com.example.ui.components.HotlinkImage
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.WeeklyStreakRail
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.formatRupees
import com.example.ui.navigation.ImpactRoutes
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.DeepForestShadow
import com.example.ui.theme.Emerald
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@Composable
fun HomeDashboardScreen(
    uiState: ImpactForestUiState,
    onNavigate: (String) -> Unit,
    onClaimQuest: (DailyQuest) -> Unit,
    onDismissMessage: () -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            // 1. Full-Bleed Obsidian Pine Hero + Overlapping 3D Plant CTA
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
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
                                .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 46.dp),
                        ) {
                            // Sleek Top Gamification Bar (Vasu + Streak + Gems)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(50))
                                        .clickable { onNavigate(ImpactRoutes.PROFILE) }
                                        .testTag("header_avatar"),
                                ) {
                                    HotlinkImage(
                                        url = StitchImages.AVATAR_VASU,
                                        contentDescription = "Vasu Dev profile avatar",
                                        fallbackRes = R.drawable.img_forest_mascot,
                                        modifier = Modifier
                                            .size(42.dp)
                                            .clip(CircleShape)
                                            .border(2.dp, impactColors.gold, CircleShape),
                                    )
                                    Column {
                                        Text(
                                            text = "Hi, ${uiState.profile.firstName}",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = PureWhite,
                                        )
                                        Text(
                                            text = uiState.profile.cardTierName,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = PureWhite.copy(alpha = 0.72f),
                                        )
                                    }
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                ) {
                                    // Glowing Streak Pill
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = PureWhite.copy(alpha = 0.12f),
                                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.18f)),
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.LocalFireDepartment,
                                                contentDescription = "Streak",
                                                tint = impactColors.flame,
                                                modifier = Modifier.size(16.dp),
                                            )
                                            Text(
                                                text = "${uiState.profile.streakDays}",
                                                style = MaterialTheme.typography.labelLarge,
                                                color = PureWhite,
                                            )
                                        }
                                    }

                                    // Points Gem Pill
                                    Surface(
                                        onClick = { onNavigate(ImpactRoutes.REWARDS) },
                                        shape = RoundedCornerShape(50),
                                        color = PureWhite.copy(alpha = 0.12f),
                                        border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.18f)),
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        ) {
                                            Icon(
                                                imageVector = Icons.Filled.Stars,
                                                contentDescription = "Forest Points",
                                                tint = impactColors.gold,
                                                modifier = Modifier.size(16.dp),
                                            )
                                            Text(
                                                text = formatIndianNumber(uiState.profile.forestPoints),
                                                style = MaterialTheme.typography.labelLarge,
                                                color = PureWhite,
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Asymmetric Editorial Forest Summary + Luxury Goal Ring
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Text(
                                        text = "VASU'S LIVING FOREST",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = impactColors.gold,
                                    )
                                    Row(
                                        verticalAlignment = Alignment.Bottom,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Text(
                                            text = formatIndianNumber(uiState.profile.totalTrees),
                                            style = MaterialTheme.typography.displayLarge,
                                            color = PureWhite,
                                        )
                                        Text(
                                            text = "trees",
                                            style = MaterialTheme.typography.titleLarge,
                                            color = PureWhite.copy(alpha = 0.72f),
                                            modifier = Modifier.padding(bottom = 5.dp),
                                        )
                                    }
                                    Text(
                                        text = "${uiState.estimatedCo2Tonnes} CO₂ / yr  ·  98.6% alive",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.78f),
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    // Minimal inline text link to Forest Map
                                    Row(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .background(PureWhite.copy(alpha = 0.14f))
                                            .clickable { onNavigate(ImpactRoutes.MY_FOREST) }
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                            .testTag("view_my_forest_button"),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    ) {
                                        Text(
                                            text = "Explore Canopy Map",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = PureWhite,
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = impactColors.gold,
                                            modifier = Modifier.size(14.dp),
                                        )
                                    }
                                }

                                CanopyProgressRing(
                                    progress = uiState.monthlyGoalProgressPercent / 100f,
                                    centerTitle = "${uiState.monthlyGoalProgressPercent}%",
                                    centerSubtitle = "DEC GOAL",
                                    size = 94.dp,
                                    strokeWidth = 9.dp,
                                    ringColor = impactColors.featherGreen,
                                    trackColor = PureWhite.copy(alpha = 0.15f),
                                    titleColor = PureWhite,
                                    subtitleColor = PureWhite.copy(alpha = 0.72f),
                                )
                            }
                        }
                    }

                    // Overlapping Sculptural 3D CTA breaking across the Hero Seam
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .offset(y = (-26).dp)
                            .padding(horizontal = 20.dp),
                    ) {
                        DuoButton(
                            onClick = { onNavigate(ImpactRoutes.ADD_TREES) },
                            containerColor = impactColors.featherGreen,
                            lipColor = impactColors.featherGreenDark,
                            contentColor = PureWhite,
                            lipHeight = 5.dp,
                            cornerRadius = 20.dp,
                            contentPadding = PaddingValues(vertical = 15.dp, horizontal = 20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("home_add_trees_cta"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = null,
                                modifier = Modifier.size(22.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "PLANT TREES",
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PureWhite.copy(alpha = 0.22f),
                            ) {
                                Text(
                                    text = "+20 PTS",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Status Feedback Banner (if quest claimed)
            if (uiState.statusBannerMessage != null) {
                item {
                    AnimatedVisibility(visible = true) {
                        DuoCard(
                            containerColor = impactColors.goldSoft,
                            borderColor = impactColors.gold,
                            lipColor = impactColors.goldDark,
                            lipHeight = 3.dp,
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                            modifier = Modifier.padding(horizontal = 20.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = uiState.statusBannerMessage,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = impactColors.onAccentContainer,
                                    modifier = Modifier.weight(1f),
                                )
                                IconButton(
                                    onClick = onDismissMessage,
                                    modifier = Modifier.size(28.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Close,
                                        contentDescription = "Dismiss",
                                        tint = impactColors.onAccentContainer,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 2. Signature Duolingo Winding Forest Trail!
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Canopy Trail",
                        subtitle = "${(200 - uiState.profile.totalTrees).coerceAtLeast(0)} trees to Sanctuary Chest",
                        trailingActionLabel = "View Map",
                        onTrailingClick = { onNavigate(ImpactRoutes.MY_FOREST) },
                    )
                    DuoCard(
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 14.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        ForestJourneyPath(
                            totalTrees = uiState.profile.totalTrees,
                            onNodeClick = { onNavigate(ImpactRoutes.ADD_TREES) },
                        )
                    }
                }
            }

            // 3. 7-Day Duolingo Streak Rail
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "${uiState.profile.streakDays}-Day Eco Streak",
                        subtitle = "Plant or care today to lock Sunday's flame",
                    )
                    DuoCard(
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        WeeklyStreakRail(streakDays = uiState.profile.streakDays)
                    }
                }
            }

            // 4. Clean Compact Metric Strip (4 quick jump destinations, restrained design)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    CompactQuickStat(
                        value = "${uiState.maintenanceGroups}",
                        label = "Care Groups",
                        icon = Icons.Filled.Spa,
                        tint = impactColors.skyBlueDark,
                        testTag = "stat_maintenance_groups",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.MAINTENANCE_PLANS) },
                    )
                    CompactQuickStat(
                        value = "#9",
                        label = "Emerald",
                        icon = Icons.Filled.EmojiEvents,
                        tint = impactColors.goldDark,
                        testTag = "stat_leaderboard_rank",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.LEADERBOARD) },
                    )
                    CompactQuickStat(
                        value = "+${uiState.profile.monthlyTrees}",
                        label = "This Month",
                        icon = Icons.Filled.Park,
                        tint = impactColors.featherGreenDark,
                        testTag = "stat_total_trees",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.MY_FOREST) },
                    )
                }
            }

            // 5. Daily Eco-Quests (Crisp, airy Duolingo Quest Chests)
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Daily Quests",
                        subtitle = "Claim bonus Forest Points",
                        trailingActionLabel = "Forest Shop",
                        onTrailingClick = { onNavigate(ImpactRoutes.REWARDS) },
                    )
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(18.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            uiState.dailyQuests.forEachIndexed { idx, quest ->
                                val isReady = quest.current >= quest.target && !quest.isClaimed
                                val barColor = when (idx) {
                                    0 -> impactColors.flame
                                    1 -> impactColors.featherGreen
                                    else -> impactColors.skyBlue
                                }
                                Column(verticalArrangement = Arrangement.spacedBy(7.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Text(
                                            text = quest.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f),
                                        )
                                        when {
                                            quest.isClaimed -> {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Filled.CheckCircle,
                                                        contentDescription = null,
                                                        tint = impactColors.featherGreen,
                                                        modifier = Modifier.size(16.dp),
                                                    )
                                                    Text(
                                                        text = "Done",
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = impactColors.featherGreenDark,
                                                    )
                                                }
                                            }
                                            isReady -> {
                                                DuoButton(
                                                    onClick = { onClaimQuest(quest) },
                                                    containerColor = impactColors.gold,
                                                    lipColor = impactColors.goldDark,
                                                    contentColor = DeepForestGreen,
                                                    lipHeight = 2.5.dp,
                                                    cornerRadius = 12.dp,
                                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                                    modifier = Modifier
                                                        .width(104.dp)
                                                        .testTag("claim_quest_${quest.id}"),
                                                ) {
                                                    Text(
                                                        text = "+${quest.rewardPoints} PTS",
                                                        style = MaterialTheme.typography.labelSmall,
                                                    )
                                                }
                                            }
                                            else -> {
                                                Text(
                                                    text = "${quest.current}/${quest.target}",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                        }
                                    }
                                    DuoProgressBar(
                                        progress = quest.current.toFloat() / quest.target.toFloat(),
                                        fillColor = barColor,
                                        height = 11.dp,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 6. Monthly Growth & Clean Editorial Activity Feed
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Monthly Growth",
                        subtitle = "${uiState.profile.monthlyTrees} of 25 saplings planted in Dec",
                    )
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(18.dp),
                    ) {
                        CleanMonthlyBarChart(points = uiState.chartPoints)

                        Spacer(modifier = Modifier.height(14.dp))
                        HorizontalDivider(color = impactColors.cardBorder)

                        val recentEvents = uiState.events.take(4)
                        recentEvents.forEachIndexed { index, event ->
                            EditorialActivityRow(event = event)
                            if (index < recentEvents.lastIndex) {
                                HorizontalDivider(
                                    color = impactColors.cardBorder.copy(alpha = 0.6f),
                                )
                            }
                        }
                    }
                }
            }

            // 7. Curated Quick Access: GreenForest Card & Forest Shop (Restrained Luxury Contrast)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    DuoCard(
                        onClick = { onNavigate(ImpactRoutes.GREENFOREST_CARD) },
                        containerColor = DeepForestGreen,
                        borderColor = Emerald.copy(alpha = 0.45f),
                        lipColor = DeepForestShadow,
                        lipHeight = 4.dp,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_card_greenforest"),
                        contentPadding = PaddingValues(16.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CreditCard,
                                contentDescription = null,
                                tint = impactColors.gold,
                                modifier = Modifier.size(22.dp),
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                contentDescription = null,
                                tint = PureWhite.copy(alpha = 0.7f),
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Green Card",
                            style = MaterialTheme.typography.titleMedium,
                            color = PureWhite,
                        )
                        Text(
                            text = uiState.profile.cardTierName,
                            style = MaterialTheme.typography.bodySmall,
                            color = impactColors.gold,
                        )
                    }

                    DuoCard(
                        onClick = { onNavigate(ImpactRoutes.REWARDS) },
                        containerColor = MaterialTheme.colorScheme.surface,
                        borderColor = impactColors.cardBorder,
                        lipColor = impactColors.cardLip,
                        lipHeight = 4.dp,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("quick_card_rewards"),
                        contentPadding = PaddingValues(16.dp),
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Redeem,
                                contentDescription = null,
                                tint = impactColors.goldDark,
                                modifier = Modifier.size(22.dp),
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Forest Shop",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = "${formatIndianNumber(uiState.profile.forestPoints)} pts ready",
                            style = MaterialTheme.typography.bodySmall,
                            color = impactColors.featherGreenDark,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CompactQuickStat(
    value: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    DuoCard(
        onClick = onClick,
        cornerRadius = 18.dp,
        lipHeight = 3.dp,
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 14.dp),
        modifier = modifier.testTag(testTag),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(20.dp),
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
        )
    }
}

@Composable
private fun CleanMonthlyBarChart(
    points: List<MonthlyChartPoint>,
) {
    val impactColors = LocalImpactColors.current
    val maxTrees = (points.maxOfOrNull { it.trees } ?: 25).coerceAtLeast(25)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(112.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        points.forEach { point ->
            val fraction = (point.trees.toFloat() / maxTrees.toFloat()).coerceIn(0.20f, 1.0f)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
            ) {
                Text(
                    text = "${point.trees}",
                    style = MaterialTheme.typography.labelSmall,
                    color = if (point.isCurrent) impactColors.featherGreenDark else MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.height(4.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.72f)
                            .fillMaxHeight(fraction)
                            .clip(RoundedCornerShape(topStart = 9.dp, topEnd = 9.dp, bottomStart = 4.dp, bottomEnd = 4.dp))
                            .background(
                                if (point.isCurrent) impactColors.featherGreen else impactColors.surfaceContainer,
                            ),
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = point.month,
                    style = if (point.isCurrent) MaterialTheme.typography.labelMedium else MaterialTheme.typography.bodySmall,
                    color = if (point.isCurrent) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun EditorialActivityRow(event: SponsorshipEventEntity) {
    val impactColors = LocalImpactColors.current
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
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .clip(CircleShape)
                    .background(if (event.isTreePlanting) impactColors.featherGreen else impactColors.skyBlue),
            )
            Column {
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = event.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        Text(
            text = if (event.amountRupees > 0) formatRupees(event.amountRupees) else "Free",
            style = MaterialTheme.typography.labelLarge,
            color = if (event.isTreePlanting) impactColors.featherGreenDark else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
