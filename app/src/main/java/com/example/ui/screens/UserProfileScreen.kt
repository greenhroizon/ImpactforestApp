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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.HelpOutline
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Redeem
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AchievementItem
import com.example.data.model.StitchImages
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.HotlinkImage
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.StarLevelBadge
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.formatRupees
import com.example.ui.navigation.ImpactRoutes
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfileScreen(
    uiState: ImpactForestUiState,
    onOpenWelcome: () -> Unit,
    onNavigate: (String) -> Unit,
    onToggleAutoRenew: (Boolean) -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
) {
    val impactColors = LocalImpactColors.current
    var showHistorySheet by rememberSaveable { mutableStateOf(false) }
    var showSettingsDialog by rememberSaveable { mutableStateOf(false) }
    var showHelpDialog by rememberSaveable { mutableStateOf(false) }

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
            // 1. Full-Bleed Obsidian Profile Hero + Overlapping Stat Strip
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
                                .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 44.dp),
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "Profile",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = PureWhite,
                                )
                                Surface(
                                    onClick = onOpenWelcome,
                                    shape = RoundedCornerShape(50),
                                    color = PureWhite.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f)),
                                    modifier = Modifier.testTag("profile_welcome_view_link"),
                                ) {
                                    Text(
                                        text = "Welcome Tour",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(20.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                            ) {
                                HotlinkImage(
                                    url = StitchImages.AVATAR_VASU,
                                    contentDescription = "Vasu Dev",
                                    fallbackRes = R.drawable.img_forest_mascot,
                                    modifier = Modifier
                                        .size(76.dp)
                                        .clip(CircleShape)
                                        .border(3.dp, impactColors.gold, CircleShape),
                                )
                                Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(
                                        text = uiState.profile.userName,
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = PureWhite,
                                    )
                                    Text(
                                        text = "${uiState.profile.handle} · Joined Jan 2026",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.76f),
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "${uiState.profile.cardTierName} · Emerald League",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = impactColors.gold,
                                    )
                                }
                            }
                        }
                    }

                    // Overlapping Crisp 4-Metric Summary Strip
                    DuoCard(
                        cornerRadius = 22.dp,
                        lipHeight = 4.dp,
                        contentPadding = PaddingValues(vertical = 14.dp, horizontal = 8.dp),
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
                            ProfileCompactMetric(
                                value = "${uiState.profile.streakDays}d",
                                label = "Streak",
                                accent = impactColors.flame,
                            )
                            VerticalDivider(
                                modifier = Modifier.height(26.dp),
                                color = impactColors.cardBorder,
                            )
                            ProfileCompactMetric(
                                value = formatIndianNumber(uiState.profile.totalTrees),
                                label = "Trees",
                                accent = impactColors.featherGreenDark,
                            )
                            VerticalDivider(
                                modifier = Modifier.height(26.dp),
                                color = impactColors.cardBorder,
                            )
                            ProfileCompactMetric(
                                value = formatIndianNumber(uiState.profile.forestPoints),
                                label = "Points",
                                accent = impactColors.skyBlueDark,
                            )
                            VerticalDivider(
                                modifier = Modifier.height(26.dp),
                                color = impactColors.cardBorder,
                            )
                            ProfileCompactMetric(
                                value = "#9",
                                label = "Rank",
                                accent = impactColors.goldDark,
                            )
                        }
                    }
                }
            }

            // 2. Duolingo Leveled Achievements
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(
                        title = "Achievements",
                        subtitle = "${uiState.achievements.size} milestones in progress",
                    )
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(18.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            uiState.achievements.forEachIndexed { idx, item ->
                                CleanAchievementRow(item = item)
                                if (idx < uiState.achievements.lastIndex) {
                                    HorizontalDivider(
                                        color = impactColors.cardBorder.copy(alpha = 0.6f),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 3. Clean Account & Ecosystem Settings List
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    SectionHeader(title = "Account & Perks")
                    DuoCard(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(0.dp),
                    ) {
                        ProfileNavRow(
                            icon = Icons.Filled.CreditCard,
                            iconTint = impactColors.goldDark,
                            title = "GreenForest Card",
                            testTag = "profile_nav_card",
                            onClick = { onNavigate(ImpactRoutes.GREENFOREST_CARD) },
                        )
                        ProfileDivider()
                        ProfileNavRow(
                            icon = Icons.Filled.Spa,
                            iconTint = impactColors.skyBlueDark,
                            title = "Care Plans (${uiState.maintenanceGroups} Groups)",
                            testTag = "profile_nav_maintenance",
                            onClick = { onNavigate(ImpactRoutes.MAINTENANCE_PLANS) },
                        )
                        ProfileDivider()
                        ProfileNavRow(
                            icon = Icons.Filled.Redeem,
                            iconTint = impactColors.purpleDark,
                            title = "Forest Shop",
                            testTag = "profile_nav_rewards",
                            onClick = { onNavigate(ImpactRoutes.REWARDS) },
                        )
                        ProfileDivider()
                        ProfileNavRow(
                            icon = Icons.Filled.ReceiptLong,
                            iconTint = impactColors.featherGreenDark,
                            title = "Contribution History",
                            trailingText = formatRupees(uiState.totalContributedRupees),
                            testTag = "profile_nav_history",
                            onClick = { showHistorySheet = true },
                        )
                        ProfileDivider()
                        ProfileNavRow(
                            icon = Icons.Filled.Settings,
                            iconTint = MaterialTheme.colorScheme.onSurfaceVariant,
                            title = "Preferences",
                            testTag = "profile_nav_settings",
                            onClick = { showSettingsDialog = true },
                        )
                        ProfileDivider()
                        ProfileNavRow(
                            icon = Icons.AutoMirrored.Outlined.HelpOutline,
                            iconTint = MaterialTheme.colorScheme.onSurfaceVariant,
                            title = "Help & Support",
                            testTag = "profile_nav_help",
                            onClick = { showHelpDialog = true },
                        )
                    }
                }
            }
        }
    }

    if (showHistorySheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showHistorySheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "Vasu's History",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = "${formatRupees(uiState.totalContributedRupees)} total",
                        style = MaterialTheme.typography.labelLarge,
                        color = impactColors.featherGreenDark,
                    )
                }
                uiState.events.forEachIndexed { index, event ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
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
                        Text(
                            text = if (event.amountRupees > 0) formatRupees(event.amountRupees) else "Free",
                            style = MaterialTheme.typography.titleMedium,
                            color = impactColors.featherGreenDark,
                        )
                    }
                    if (index < uiState.events.lastIndex) {
                        HorizontalDivider(color = impactColors.cardBorder.copy(alpha = 0.55f))
                    }
                }
            }
        }
    }

    if (showSettingsDialog) {
        AlertDialog(
            onDismissRequest = { showSettingsDialog = false },
            title = { Text("Preferences") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Auto-Renew Care Plans", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Keep 20-tree groups watered monthly",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = uiState.profile.autoRenewMaintenance,
                            onCheckedChange = onToggleAutoRenew,
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Streak Reminders", style = MaterialTheme.typography.titleMedium)
                            Text(
                                "Daily nudges from Leafy",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        Switch(
                            checked = uiState.profile.pushNotificationsEnabled,
                            onCheckedChange = onToggleNotifications,
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showSettingsDialog = false }) {
                    Text("Done")
                }
            },
        )
    }

    if (showHelpDialog) {
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text("Help & Support") },
            text = {
                Text(
                    "ImpactForest turns reforestation into a joyful daily habit for Vasu Dev. Sponsor native saplings at ₹25/tree (demo), complete Daily Quests for Forest Points, maintain 20-tree care groups, and climb the Emerald League.",
                )
            },
            confirmButton = {
                TextButton(onClick = { showHelpDialog = false }) {
                    Text("Got it")
                }
            },
        )
    }
}

@Composable
private fun ProfileCompactMetric(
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
private fun CleanAchievementRow(item: AchievementItem) {
    val impactColors = LocalImpactColors.current
    val (icon, tint) = when (item.iconKey) {
        "flame" -> Icons.Filled.LocalFireDepartment to impactColors.flame
        "water" -> Icons.Filled.WaterDrop to impactColors.skyBlue
        "eco" -> Icons.Filled.Eco to impactColors.featherGreenDark
        "park" -> Icons.Filled.Park to impactColors.purpleDark
        "star" -> Icons.Filled.Stars to impactColors.goldDark
        else -> Icons.Filled.WorkspacePremium to impactColors.goldDark
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(tint.copy(alpha = 0.13f)),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(22.dp),
            )
        }
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                StarLevelBadge(level = item.level, accent = tint)
            }
            Text(
                text = item.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            DuoProgressBar(
                progress = item.progress,
                fillColor = tint,
                height = 8.dp,
            )
        }
    }
}

@Composable
private fun ProfileNavRow(
    icon: ImageVector,
    iconTint: Color,
    title: String,
    trailingText: String? = null,
    testTag: String,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 15.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.weight(1f),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(22.dp),
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
        }
        if (trailingText != null) {
            Text(
                text = trailingText,
                style = MaterialTheme.typography.labelLarge,
                color = LocalImpactColors.current.featherGreenDark,
            )
        } else {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ProfileDivider() {
    HorizontalDivider(
        color = LocalImpactColors.current.cardBorder.copy(alpha = 0.65f),
    )
}
