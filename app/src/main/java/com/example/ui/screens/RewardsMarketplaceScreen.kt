package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.RewardCategory
import com.example.data.model.RewardOffer
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.DuoProgressBar
import com.example.ui.components.HotlinkImage
import com.example.ui.components.ImpactBackIconButton
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.formatIndianNumber
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.DeepForestShadow
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.ImpactForestUiState

@Composable
fun RewardsMarketplaceScreen(
    uiState: ImpactForestUiState,
    onBack: () -> Unit,
    onSelectCategory: (RewardCategory) -> Unit,
    onRedeemOffer: (RewardOffer) -> Unit,
    onOpenGreenForestCard: () -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            // 1. Full-Bleed Dark Botanical Shop Header + 2x Quest Progress
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(bottomStart = 30.dp, bottomEnd = 30.dp)),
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
                                modifier = Modifier.weight(1f),
                            ) {
                                ImpactBackIconButton(onClick = onBack, onDark = true)
                                Column {
                                    Text(
                                        text = "Forest Shop",
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = PureWhite,
                                    )
                                    Text(
                                        text = "Redeem points for eco perks",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.75f),
                                    )
                                }
                            }

                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PureWhite.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, impactColors.gold.copy(alpha = 0.5f)),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                        .testTag("rewards_points_badge"),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Stars,
                                        contentDescription = null,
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

                        // Integrated December 2x Bonus Bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .background(PureWhite.copy(alpha = 0.10f))
                                .border(1.dp, PureWhite.copy(alpha = 0.16f), RoundedCornerShape(20.dp))
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(end = 12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Text(
                                    text = "2× Points Quest · ${uiState.monthlyGoalProgressPercent}%",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = impactColors.gold,
                                )
                                Text(
                                    text = "Reach 25 trees this month for double rewards.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.82f),
                                )
                                DuoProgressBar(
                                    progress = uiState.monthlyGoalProgressPercent / 100f,
                                    fillColor = impactColors.gold,
                                    trackColor = PureWhite.copy(alpha = 0.2f),
                                    height = 9.dp,
                                )
                            }
                            Image(
                                painter = painterResource(id = R.drawable.img_forest_mascot),
                                contentDescription = "Leafy mascot",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                                    .border(2.dp, impactColors.gold, CircleShape),
                            )
                        }
                    }
                }
            }

            // Status Feedback Banner
            if (uiState.statusBannerMessage != null) {
                item {
                    AnimatedVisibility(visible = true) {
                        DuoCard(
                            containerColor = impactColors.goldSoft,
                            borderColor = impactColors.gold,
                            lipColor = impactColors.goldDark,
                            lipHeight = 3.dp,
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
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
                                        contentDescription = "Dismiss notification",
                                        tint = impactColors.onAccentContainer,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Category Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    RewardCategory.entries.forEach { category ->
                        val isSelected = uiState.selectedRewardCategory == category
                        DuoButton(
                            onClick = { onSelectCategory(category) },
                            containerColor = if (isSelected) DeepForestGreen else MaterialTheme.colorScheme.surface,
                            lipColor = if (isSelected) DeepForestShadow else impactColors.cardLip,
                            borderColor = if (isSelected) null else impactColors.cardBorder,
                            contentColor = if (isSelected) PureWhite else MaterialTheme.colorScheme.onSurface,
                            lipHeight = 3.dp,
                            cornerRadius = 14.dp,
                            contentPadding = PaddingValues(horizontal = 15.dp, vertical = 9.dp),
                            modifier = Modifier.testTag("reward_cat_${category.name.lowercase()}"),
                        ) {
                            Text(
                                text = category.label,
                                style = MaterialTheme.typography.labelMedium,
                            )
                        }
                    }
                }
            }

            // 8 Editorial Product Offer Cards in 2-Column Grid
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    uiState.rewardOffers.chunked(2).forEach { rowOffers ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            rowOffers.forEach { offer ->
                                val isRedeemed = uiState.redeemedOfferIds.contains(offer.id)
                                EditorialRewardCard(
                                    offer = offer,
                                    isRedeemed = isRedeemed,
                                    onRedeem = { onRedeemOffer(offer) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            if (rowOffers.size == 1) {
                                Spacer(modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            }

            // GreenForest Card Perk Strip
            item {
                DuoCard(
                    onClick = onOpenGreenForestCard,
                    containerColor = DeepForestGreen,
                    borderColor = impactColors.gold.copy(alpha = 0.55f),
                    lipColor = DeepForestShadow,
                    lipHeight = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("rewards_card_perk_strip"),
                    contentPadding = PaddingValues(16.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.weight(1f),
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CreditCard,
                                contentDescription = null,
                                tint = impactColors.gold,
                                modifier = Modifier.size(24.dp),
                            )
                            Column {
                                Text(
                                    text = "GreenForest Card",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PureWhite,
                                )
                                Text(
                                    text = "Extra 10% cashback · ${uiState.profile.cardTierName}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = impactColors.gold,
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = null,
                            tint = PureWhite.copy(alpha = 0.75f),
                        )
                    }
                }
            }

            item {
                Text(
                    text = "Partner offers shown are illustrative demo rewards.",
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
}

@Composable
private fun EditorialRewardCard(
    offer: RewardOffer,
    isRedeemed: Boolean,
    onRedeem: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val impactColors = LocalImpactColors.current

    DuoCard(
        modifier = modifier,
        cornerRadius = 20.dp,
        lipHeight = 3.dp,
        contentPadding = PaddingValues(0.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(112.dp),
        ) {
            HotlinkImage(
                url = offer.imageUrl,
                contentDescription = offer.title,
                fallbackRes = R.drawable.img_duo_forest_banner,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0.45f to Color.Transparent,
                            1.0f to DeepForestGreen.copy(alpha = 0.65f),
                        ),
                    ),
            )
            Text(
                text = offer.tag,
                style = MaterialTheme.typography.labelSmall,
                color = PureWhite,
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 10.dp, vertical = 7.dp),
            )
        }

        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(
                text = offer.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = offer.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Spacer(modifier = Modifier.height(8.dp))
            DuoButton(
                onClick = onRedeem,
                enabled = !isRedeemed,
                containerColor = if (isRedeemed) impactColors.surfaceContainerLow else impactColors.featherGreen,
                lipColor = if (isRedeemed) impactColors.cardLip else impactColors.featherGreenDark,
                contentColor = if (isRedeemed) MaterialTheme.colorScheme.onSurfaceVariant else PureWhite,
                lipHeight = 3.dp,
                cornerRadius = 12.dp,
                contentPadding = PaddingValues(vertical = 8.dp, horizontal = 8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("redeem_${offer.id}"),
            ) {
                Text(
                    text = if (isRedeemed) "UNLOCKED" else "${offer.pointsCost} PTS",
                    style = MaterialTheme.typography.labelMedium,
                )
            }
        }
    }
}
