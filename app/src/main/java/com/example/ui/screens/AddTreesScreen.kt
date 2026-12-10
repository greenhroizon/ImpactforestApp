package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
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
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.TreeSpeciesChoice
import com.example.ui.components.BotanicalHeroBackdrop
import com.example.ui.components.DuoButton
import com.example.ui.components.DuoCard
import com.example.ui.components.ImpactBackIconButton
import com.example.ui.components.ResponsiveScreenContainer
import com.example.ui.components.SectionHeader
import com.example.ui.components.formatIndianNumber
import com.example.ui.components.formatRupees
import com.example.ui.navigation.ImpactRoutes
import com.example.ui.theme.DeepForestGreen
import com.example.ui.theme.LocalImpactColors
import com.example.ui.theme.MonoMdTextStyle
import com.example.ui.theme.PureWhite

private val PRESET_QUANTITIES = listOf(1, 5, 10, 20, 50, 100)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTreesScreen(
    onBack: () -> Unit,
    onConfirmPlanting: (quantity: Int, species: TreeSpeciesChoice, targetRoute: String) -> Unit,
) {
    val impactColors = LocalImpactColors.current
    var quantityText by rememberSaveable { mutableStateOf("40") }
    var selectedSpeciesName by rememberSaveable { mutableStateOf(TreeSpeciesChoice.NEEM.name) }
    var showCheckoutSheet by rememberSaveable { mutableStateOf(false) }

    val selectedSpecies = TreeSpeciesChoice.valueOf(selectedSpeciesName)
    val quantity = (quantityText.toIntOrNull() ?: 1).coerceIn(1, 10000)
    val totalAmount = quantity * 25
    val maintenanceGroups = (quantity + 19) / 20
    val co2Kg = quantity * selectedSpecies.co2PerYearKg
    val pointsEarned = quantity * 20

    fun setQty(newQty: Int) {
        quantityText = newQty.coerceIn(1, 10000).toString()
    }

    ResponsiveScreenContainer(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
        ) {
            // Full-bleed Dark Botanical Header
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
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        ImpactBackIconButton(onClick = onBack, onDark = true)
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = PureWhite.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.22f)),
                        ) {
                            Text(
                                text = "₹25 / tree · +20 pts",
                                style = MaterialTheme.typography.labelMedium,
                                color = impactColors.gold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_forest_mascot),
                            contentDescription = "Leafy mascot",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .border(2.5.dp, impactColors.gold, CircleShape),
                        )
                        Column {
                            Text(
                                text = "Plant Native Saplings",
                                style = MaterialTheme.typography.headlineLarge,
                                color = PureWhite,
                            )
                            Text(
                                text = "Geo-tagged & cared for by local rangers",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.78f),
                            )
                        }
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                // Native Species Carousel
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "Select Species",
                        subtitle = "Native Indian trees matched to region",
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        TreeSpeciesChoice.entries.forEach { species ->
                            val isSelected = species == selectedSpecies
                            DuoCard(
                                onClick = { selectedSpeciesName = species.name },
                                containerColor = if (isSelected) DeepForestGreen else MaterialTheme.colorScheme.surface,
                                borderColor = if (isSelected) impactColors.featherGreen else impactColors.cardBorder,
                                lipColor = if (isSelected) impactColors.obsidianHeroShadow else impactColors.cardLip,
                                cornerRadius = 18.dp,
                                lipHeight = 3.dp,
                                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                                modifier = Modifier
                                    .width(138.dp)
                                    .testTag("species_${species.name.lowercase()}"),
                            ) {
                                Text(
                                    text = species.commonName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = if (isSelected) PureWhite else MaterialTheme.colorScheme.onSurface,
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = species.regionTag,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isSelected) PureWhite.copy(alpha = 0.75f) else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "${species.co2PerYearKg} kg CO₂/yr",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isSelected) impactColors.gold else impactColors.featherGreenDark,
                                )
                            }
                        }
                    }
                }

                // Sculptural Quantity Selector Card
                DuoCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(20.dp),
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        DuoButton(
                            onClick = { setQty(quantity - 1) },
                            containerColor = impactColors.surfaceContainerLow,
                            lipColor = impactColors.cardLip,
                            borderColor = impactColors.cardBorder,
                            contentColor = MaterialTheme.colorScheme.onSurface,
                            lipHeight = 3.dp,
                            cornerRadius = 16.dp,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(52.dp)
                                .testTag("qty_minus_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Remove,
                                contentDescription = "Decrease quantity",
                                modifier = Modifier.size(24.dp),
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            BasicTextField(
                                value = quantityText,
                                onValueChange = { raw ->
                                    quantityText = raw.filter { it.isDigit() }.take(5)
                                },
                                singleLine = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                textStyle = MaterialTheme.typography.displayLarge.copy(
                                    color = MaterialTheme.colorScheme.onSurface,
                                    textAlign = TextAlign.Center,
                                ),
                                cursorBrush = SolidColor(impactColors.featherGreen),
                                modifier = Modifier
                                    .width(126.dp)
                                    .testTag("tree_qty_input"),
                            )
                            Text(
                                text = "${selectedSpecies.commonName} ${if (quantity == 1) "sapling" else "saplings"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        DuoButton(
                            onClick = { setQty(quantity + 1) },
                            containerColor = impactColors.featherGreen,
                            lipColor = impactColors.featherGreenDark,
                            contentColor = PureWhite,
                            lipHeight = 3.dp,
                            cornerRadius = 16.dp,
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(52.dp)
                                .testTag("qty_plus_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = "Increase quantity",
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        PRESET_QUANTITIES.chunked(3).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                rowItems.forEach { preset ->
                                    val isSelected = quantity == preset
                                    DuoButton(
                                        onClick = { setQty(preset) },
                                        containerColor = if (isSelected) impactColors.featherGreen else MaterialTheme.colorScheme.surface,
                                        lipColor = if (isSelected) impactColors.featherGreenDark else impactColors.cardLip,
                                        borderColor = if (isSelected) null else impactColors.cardBorder,
                                        contentColor = if (isSelected) PureWhite else MaterialTheme.colorScheme.onSurface,
                                        lipHeight = 3.dp,
                                        cornerRadius = 14.dp,
                                        contentPadding = PaddingValues(vertical = 10.dp, horizontal = 6.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("preset_$preset"),
                                    ) {
                                        Text(
                                            text = "$preset",
                                            style = MaterialTheme.typography.labelLarge,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Clean Editorial Sponsorship Receipt
                DuoCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(18.dp),
                ) {
                    ReceiptRow("Calculation", "${formatIndianNumber(quantity)} × ₹25", mono = true)
                    ReceiptRow("Care groups", "$maintenanceGroups ${if (maintenanceGroups == 1) "group" else "groups"} (20/group)")
                    ReceiptRow("CO₂ offset", "~${formatIndianNumber(co2Kg)} kg / yr", valueColor = impactColors.featherGreenDark)
                    ReceiptRow("Points earned", "+${formatIndianNumber(pointsEarned)} pts", valueColor = impactColors.goldDark)

                    Spacer(modifier = Modifier.height(10.dp))
                    HorizontalDivider(color = impactColors.cardBorder)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "Total",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = formatRupees(totalAmount),
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                }

                Column(
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    DuoButton(
                        onClick = { showCheckoutSheet = true },
                        containerColor = impactColors.featherGreen,
                        lipColor = impactColors.featherGreenDark,
                        contentColor = PureWhite,
                        lipHeight = 5.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("add_trees_continue_button"),
                    ) {
                        Text(
                            text = "PLANT ${formatIndianNumber(quantity)} ${if (quantity == 1) "TREE" else "TREES"} · ${formatRupees(totalAmount)}",
                            style = MaterialTheme.typography.labelLarge,
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                    }
                    Text(
                        text = "Demo checkout · Instant streak +1 & forest allocation",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }

    if (showCheckoutSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showCheckoutSheet = false },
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
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = null,
                            tint = impactColors.featherGreen,
                            modifier = Modifier.size(28.dp),
                        )
                        Text(
                            text = "Ready to plant, Vasu!",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    Surface(
                        onClick = { showCheckoutSheet = false },
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .size(34.dp),
                        shape = CircleShape,
                        color = impactColors.surfaceContainerLow,
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "Close",
                                tint = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    }
                }

                DuoCard(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    borderColor = impactColors.featherGreen,
                    lipColor = impactColors.featherGreenDark,
                    lipHeight = 3.dp,
                    contentPadding = PaddingValues(14.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Stars,
                            contentDescription = null,
                            tint = impactColors.goldDark,
                            modifier = Modifier.size(26.dp),
                        )
                        Text(
                            text = "${formatIndianNumber(quantity)} ${selectedSpecies.commonName} trees (${formatRupees(totalAmount)}) earns +${formatIndianNumber(pointsEarned)} Forest Points & +1 streak day.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    DuoButton(
                        onClick = {
                            showCheckoutSheet = false
                            onConfirmPlanting(quantity, selectedSpecies, ImpactRoutes.MAINTENANCE_PLANS)
                        },
                        containerColor = impactColors.featherGreen,
                        lipColor = impactColors.featherGreenDark,
                        contentColor = PureWhite,
                        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("confirm_set_maintenance_button"),
                    ) {
                        Text(
                            text = "SET CARE",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    DuoButton(
                        onClick = {
                            showCheckoutSheet = false
                            onConfirmPlanting(quantity, selectedSpecies, ImpactRoutes.MY_FOREST)
                        },
                        containerColor = DeepForestGreen,
                        lipColor = impactColors.obsidianHeroShadow,
                        contentColor = PureWhite,
                        contentPadding = PaddingValues(vertical = 12.dp, horizontal = 10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("confirm_view_forest_button"),
                    ) {
                        Text(
                            text = "VIEW FOREST",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ReceiptRow(
    label: String,
    value: String,
    mono: Boolean = false,
    valueColor: Color = MaterialTheme.colorScheme.onSurface,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = if (mono) MonoMdTextStyle else MaterialTheme.typography.titleMedium,
            color = valueColor,
        )
    }
}
