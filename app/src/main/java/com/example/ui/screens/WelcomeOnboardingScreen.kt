package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.DuoButton
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.Emerald
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite

@Composable
fun WelcomeOnboardingScreen(
    onGetStarted: () -> Unit,
    onExploreForest: () -> Unit,
) {
    val impactColors = LocalImpactColors.current
    val bounceTransition = rememberInfiniteTransition(label = "mascot_bounce")
    val mascotFloat by bounceTransition.animateFloat(
        initialValue = 0f,
        targetValue = -8f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1250, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "mascot_y",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 560.dp)
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Full-bleed Obsidian Botanical Hero Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 36.dp, bottomEnd = 36.dp)),
            ) {
                BotanicalHeroBackdrop(modifier = Modifier.matchParentSize())

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 22.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // Minimal Brand Top Bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(9.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(impactColors.featherGreen),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Forest,
                                    contentDescription = "ImpactForest logo",
                                    tint = PureWhite,
                                    modifier = Modifier.size(21.dp),
                                )
                            }
                            Text(
                                text = "ImpactForest",
                                style = MaterialTheme.typography.titleLarge,
                                color = PureWhite,
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(50),
                            color = PureWhite.copy(alpha = 0.12f),
                            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.2f)),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.LocalFireDepartment,
                                    contentDescription = null,
                                    tint = impactColors.flame,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = "14d streak",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite,
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))

                    // Speech Bubble from Leafy
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = PureWhite,
                        shadowElevation = 6.dp,
                    ) {
                        Text(
                            text = "Hey Vasu! Let's grow your living forest.",
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepForestGreen,
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 10.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Bouncing Mascot Portrait with Soft Ambient Glow Ring
                    Box(
                        modifier = Modifier
                            .size(164.dp)
                            .offset(y = mascotFloat.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(164.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        listOf(
                                            impactColors.featherGreen.copy(alpha = 0.35f),
                                            Color.Transparent,
                                        ),
                                    ),
                                ),
                        )
                        Image(
                            painter = painterResource(id = R.drawable.img_forest_mascot),
                            contentDescription = "Leafy the ImpactForest sprout mascot",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(134.dp)
                                .clip(CircleShape)
                                .border(4.dp, PureWhite, CircleShape)
                                .border(2.dp, impactColors.gold, CircleShape),
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Subtle Landscape Preview Pill
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(78.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .border(1.5.dp, PureWhite.copy(alpha = 0.22f), RoundedCornerShape(20.dp)),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_duo_forest_banner),
                            contentDescription = "Lush digital forest preview",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize(),
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0f to DeepForestGreen.copy(alpha = 0.72f),
                                        0.6f to Color.Transparent,
                                    ),
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(horizontal = 16.dp),
                        ) {
                            Text(
                                text = "145 Living Trees",
                                style = MaterialTheme.typography.titleMedium,
                                color = PureWhite,
                            )
                            Text(
                                text = "Aravalli · Western Ghats · Sundarbans",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.85f),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            // Editorial Content Area on Crisp Warm Porcelain
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "Real trees.\nJoyful daily impact.",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Sponsor native saplings, keep your streak alive, climb the Emerald League, and unlock eco rewards.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )

                Spacer(modifier = Modifier.height(22.dp))

                // Clean Typographic Metric Strip (Zero pastel boxes!)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(impactColors.surfaceContainerLow)
                        .padding(vertical = 14.dp, horizontal = 12.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    EditorialMetricItem(value = "₹25", label = "Per sapling")
                    VerticalDivider(
                        modifier = Modifier.height(28.dp),
                        color = impactColors.cardBorder,
                    )
                    EditorialMetricItem(value = "98.6%", label = "Survival")
                    VerticalDivider(
                        modifier = Modifier.height(28.dp),
                        color = impactColors.cardBorder,
                    )
                    EditorialMetricItem(value = "3 Tiers", label = "Green Card")
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Sculptural 3D Duolingo CTAs
                DuoButton(
                    onClick = onGetStarted,
                    containerColor = impactColors.featherGreen,
                    lipColor = impactColors.featherGreenDark,
                    contentColor = PureWhite,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("get_started_button"),
                ) {
                    Text(
                        text = "GET STARTED",
                        style = MaterialTheme.typography.labelLarge,
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                DuoButton(
                    onClick = onExploreForest,
                    containerColor = MaterialTheme.colorScheme.surface,
                    lipColor = impactColors.cardLip,
                    borderColor = impactColors.cardBorder,
                    contentColor = DeepForestGreen,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("explore_forest_button"),
                ) {
                    Text(
                        text = "EXPLORE VASU'S FOREST",
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun EditorialMetricItem(
    value: String,
    label: String,
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = Emerald,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}
