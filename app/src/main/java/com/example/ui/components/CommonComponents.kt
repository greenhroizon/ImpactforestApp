package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Park
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.ui.navigation.ImpactRoutes
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.PureWhite
import java.text.NumberFormat
import java.util.Locale

fun formatIndianNumber(value: Int): String {
    val formatter = NumberFormat.getIntegerInstance(Locale("en", "IN"))
    return formatter.format(value)
}

fun formatRupees(value: Int): String = "₹${formatIndianNumber(value)}"

@Composable
fun ResponsiveScreenContainer(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 560.dp),
            content = content,
        )
    }
}

/**
 * Premium sculptural Duolingo-style 3D button with crisp top specular rim and spring press depth.
 */
@Composable
fun DuoButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = LocalImpactColors.current.featherGreen,
    lipColor: Color = LocalImpactColors.current.featherGreenDark,
    contentColor: Color = PureWhite,
    borderColor: Color? = null,
    enabled: Boolean = true,
    lipHeight: Dp = 4.dp,
    cornerRadius: Dp = 18.dp,
    contentPadding: PaddingValues = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
    content: @Composable RowScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) lipHeight else 0.dp,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessHigh),
        label = "duo_button_press",
    )

    val effectiveContainer = if (enabled) containerColor else MaterialTheme.colorScheme.surfaceVariant
    val effectiveLip = if (enabled) lipColor else MaterialTheme.colorScheme.outlineVariant
    val effectiveContent = if (enabled) contentColor else MaterialTheme.colorScheme.onSurfaceVariant
    val shape = RoundedCornerShape(cornerRadius)
    val showGloss = enabled && borderColor == null

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .padding(bottom = lipHeight),
    ) {
        // 3D Bottom Shadow Base
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(y = lipHeight)
                .clip(shape)
                .background(effectiveLip),
        )
        // Sculptural Pressable Face with Top Specular Rim
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = pressOffset)
                .clip(shape)
                .background(effectiveContainer)
                .drawWithContent {
                    drawContent()
                    if (showGloss) {
                        // Subtle premium top light edge
                        drawRoundRect(
                            brush = Brush.verticalGradient(
                                0f to PureWhite.copy(alpha = 0.24f),
                                0.35f to Color.Transparent,
                            ),
                            topLeft = Offset.Zero,
                            size = Size(size.width, size.height * 0.45f),
                            cornerRadius = CornerRadius(cornerRadius.toPx(), cornerRadius.toPx()),
                        )
                    }
                }
                .then(
                    if (borderColor != null) {
                        Modifier.border(1.5.dp, borderColor, shape)
                    } else {
                        Modifier
                    },
                )
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    enabled = enabled,
                    onClick = onClick,
                )
                .padding(contentPadding),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CompositionLocalProvider(LocalContentColor provides effectiveContent) {
                content()
            }
        }
    }
}

/**
 * Refined Tactile Surface Card — crisp 1.5dp neutral stone outline with optional subtle 3D depth lip.
 * Avoids heavy cartoonish borders when used for clean premium content.
 */
@Composable
fun DuoCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = LocalImpactColors.current.cardBorder,
    lipColor: Color = LocalImpactColors.current.cardLip,
    cornerRadius: Dp = 22.dp,
    lipHeight: Dp = 3.dp,
    onClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape: Shape = RoundedCornerShape(cornerRadius)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && onClick != null) lipHeight else 0.dp,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessHigh),
        label = "duo_card_press",
    )

    Box(
        modifier = modifier.padding(bottom = lipHeight),
    ) {
        if (lipHeight > 0.dp) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(y = lipHeight)
                    .clip(shape)
                    .background(lipColor),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = pressOffset)
                .clip(shape)
                .background(containerColor)
                .border(1.5.dp, borderColor, shape)
                .then(
                    if (onClick != null) {
                        Modifier.clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onClick,
                        )
                    } else {
                        Modifier
                    },
                )
                .padding(contentPadding),
            content = content,
        )
    }
}

/**
 * Clean Editorial Section Header — breaks up card monotony with crisp typography and optional action.
 */
@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    trailingActionLabel: String? = null,
    onTrailingClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        if (trailingActionLabel != null && onTrailingClick != null) {
            Text(
                text = trailingActionLabel,
                style = MaterialTheme.typography.labelMedium,
                color = LocalImpactColors.current.skyBlueDark,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onTrailingClick)
                    .padding(horizontal = 6.dp, vertical = 4.dp),
            )
        }
    }
}

/**
 * Smooth animated glossy Duolingo progress bar with soft specular pill reflection.
 */
@Composable
fun DuoProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    fillColor: Color = LocalImpactColors.current.featherGreen,
    trackColor: Color = LocalImpactColors.current.surfaceContainer,
    height: Dp = 13.dp,
) {
    val animatedProgress by animateFloatAsState(
        targetValue = progress.coerceIn(0.06f, 1f),
        animationSpec = spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow),
        label = "duo_progress_fill",
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(50))
            .background(trackColor),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animatedProgress)
                .fillMaxHeight()
                .clip(RoundedCornerShape(50))
                .background(fillColor),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 7.dp, vertical = (height * 0.22f))
                    .height(height * 0.26f)
                    .clip(RoundedCornerShape(50))
                    .background(PureWhite.copy(alpha = 0.36f)),
            )
        }
    }
}

@Composable
fun ImpactBackIconButton(
    onClick: () -> Unit,
    contentDescription: String = "Back",
    modifier: Modifier = Modifier,
    onDark: Boolean = false,
) {
    val impactColors = LocalImpactColors.current
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 2.5.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "back_press",
    )

    val faceBg = if (onDark) PureWhite.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface
    val border = if (onDark) PureWhite.copy(alpha = 0.24f) else impactColors.cardBorder
    val lip = if (onDark) Color.Black.copy(alpha = 0.28f) else impactColors.cardLip
    val iconTint = if (onDark) PureWhite else MaterialTheme.colorScheme.onSurface

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .size(44.dp)
            .padding(bottom = 3.dp)
            .testTag("back_button"),
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(y = 3.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(lip),
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .offset(y = pressOffset)
                .clip(RoundedCornerShape(14.dp))
                .background(faceBg)
                .border(1.5.dp, border, RoundedCornerShape(14.dp))
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick,
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = contentDescription,
                tint = iconTint,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Composable
fun HotlinkImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
    @DrawableRes fallbackRes: Int = R.drawable.img_duo_forest_banner,
) {
    val context = LocalContext.current
    val fallbackPainter = painterResource(id = fallbackRes)
    AsyncImage(
        model = ImageRequest.Builder(context)
            .data(url)
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        placeholder = fallbackPainter,
        error = fallbackPainter,
        contentScale = contentScale,
        modifier = modifier,
    )
}

@Composable
fun ImpactBottomNavBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val impactColors = LocalImpactColors.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 10.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding(),
        ) {
            HorizontalDivider(
                thickness = 1.dp,
                color = impactColors.cardBorder,
            )
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 560.dp)
                        .padding(horizontal = 8.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    PremiumBottomNavItem(
                        label = "Home",
                        selected = currentRoute == ImpactRoutes.HOME,
                        selectedIcon = Icons.Filled.Home,
                        unselectedIcon = Icons.Outlined.Home,
                        activeColor = impactColors.featherGreenDark,
                        activeBg = MaterialTheme.colorScheme.primaryContainer,
                        testTag = "nav_home",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.HOME) },
                    )
                    PremiumBottomNavItem(
                        label = "Forest",
                        selected = currentRoute == ImpactRoutes.MY_FOREST,
                        selectedIcon = Icons.Filled.Park,
                        unselectedIcon = Icons.Outlined.Park,
                        activeColor = impactColors.featherGreenDark,
                        activeBg = MaterialTheme.colorScheme.primaryContainer,
                        testTag = "nav_my_forest",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.MY_FOREST) },
                    )
                    CenterPlantNavButton(
                        selected = currentRoute == ImpactRoutes.ADD_TREES,
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.ADD_TREES) },
                    )
                    PremiumBottomNavItem(
                        label = "League",
                        selected = currentRoute == ImpactRoutes.LEADERBOARD,
                        selectedIcon = Icons.Filled.EmojiEvents,
                        unselectedIcon = Icons.Outlined.EmojiEvents,
                        activeColor = impactColors.goldDark,
                        activeBg = impactColors.goldSoft,
                        testTag = "nav_leaderboard",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.LEADERBOARD) },
                    )
                    PremiumBottomNavItem(
                        label = "Profile",
                        selected = currentRoute == ImpactRoutes.PROFILE,
                        selectedIcon = Icons.Filled.Person,
                        unselectedIcon = Icons.Outlined.Person,
                        activeColor = impactColors.skyBlueDark,
                        activeBg = impactColors.skyBlueSoft,
                        testTag = "nav_profile",
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigate(ImpactRoutes.PROFILE) },
                    )
                }
            }
        }
    }
}

@Composable
private fun PremiumBottomNavItem(
    label: String,
    selected: Boolean,
    selectedIcon: ImageVector,
    unselectedIcon: ImageVector,
    activeColor: Color,
    activeBg: Color,
    testTag: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val iconScale by animateFloatAsState(
        targetValue = if (selected) 1.08f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "nav_scale",
    )
    val tint = if (selected) activeColor else MaterialTheme.colorScheme.onSurfaceVariant

    Column(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 2.dp)
            .testTag(testTag),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(if (selected) activeBg else Color.Transparent)
                .padding(horizontal = 12.dp, vertical = 5.dp),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = if (selected) selectedIcon else unselectedIcon,
                contentDescription = label,
                tint = tint,
                modifier = Modifier
                    .size(22.dp)
                    .scale(iconScale),
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = tint,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
private fun CenterPlantNavButton(
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val impactColors = LocalImpactColors.current
    val faceColor = if (selected) impactColors.gold else impactColors.featherGreen
    val lipColor = if (selected) impactColors.goldDark else impactColors.featherGreenDark
    val iconColor = if (selected) impactColors.onAccent else PureWhite
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 3.dp else 0.dp,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "center_add_press",
    )

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            )
            .testTag("nav_add_trees"),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(width = 56.dp, height = 46.dp)
                .padding(bottom = 4.dp),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(y = 4.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(lipColor),
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .offset(y = pressOffset)
                    .clip(RoundedCornerShape(16.dp))
                    .background(faceColor),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription = "Plant Trees",
                    tint = iconColor,
                    modifier = Modifier.size(26.dp),
                )
            }
        }
    }
}
