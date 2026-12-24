package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CareerPath
import com.example.model.SurvivabilityTier

@Composable
fun CompareScreen(
    selectedCareers: List<CareerPath>,
    onBack: () -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
            ) {
                Text(
                    text = stringResource(R.string.compare_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Text(
                    text = stringResource(R.string.compare_subtitle),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
    ) { innerPadding ->
        if (selectedCareers.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    shape = MaterialTheme.shapes.extraLarge,
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.widthIn(max = 420.dp),
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(64.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.CompareArrows,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(32.dp),
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.compare_empty_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = stringResource(R.string.compare_empty_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = onBack,
                            shape = CircleShape,
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("back_to_paths_button"),
                        ) {
                            Text(text = stringResource(R.string.compare_browse_button))
                        }
                    }
                }
            }
        } else {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                val horizontalPadding = 16.dp
                val columnGap = 12.dp
                val count = selectedCareers.size.coerceAtLeast(1)
                val availableWidth = maxWidth - (horizontalPadding * 2) - (columnGap * (count - 1))
                val columnWidth: Dp = if (count == 1) {
                    availableWidth.coerceAtMost(420.dp)
                } else {
                    val fitted = availableWidth / count
                    if (fitted >= 164.dp) fitted else 196.dp
                }

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = horizontalPadding, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(columnGap),
                ) {
                    selectedCareers.forEach { career ->
                        CareerComparisonColumn(
                            career = career,
                            width = columnWidth,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CareerComparisonColumn(
    career: CareerPath,
    width: Dp,
) {
    val isTopTier = career.survivabilityTier == SurvivabilityTier.THRIVING
    val (survBg, survFg) = when (career.survivabilityTier) {
        SurvivabilityTier.THRIVING -> {
            MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        }
        SurvivabilityTier.MODERATE -> {
            MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        }
        SurvivabilityTier.BURDENED -> {
            MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        }
        SurvivabilityTier.LOW -> {
            MaterialTheme.colorScheme.errorContainer to MaterialTheme.colorScheme.onErrorContainer
        }
    }

    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = if (isTopTier) BorderStroke(2.dp, MaterialTheme.colorScheme.secondary) else null,
        modifier = Modifier
            .width(width)
            .testTag("compare_column_${career.id}"),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                ) {
                    Text(
                        text = career.field,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    )
                }
                Text(
                    text = career.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    minLines = 2,
                )
            }

            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

            ComparisonStatBlock(
                label = stringResource(R.string.card_pay_label),
                value = career.salaryRange,
                valueColor = MaterialTheme.colorScheme.secondary,
                mono = true,
            )

            ComparisonStatBlock(
                label = stringResource(R.string.compare_hourly_label),
                value = career.hourly,
                valueColor = MaterialTheme.colorScheme.onSurface,
                mono = true,
            )

            ComparisonStatBlock(
                label = stringResource(R.string.card_barrier_label),
                value = career.barrier,
                valueColor = MaterialTheme.colorScheme.onSurface,
            )

            MetricPipIndicator(
                label = stringResource(R.string.card_danger_label),
                value = career.danger,
                activeColor = if (career.danger >= 3) {
                    MaterialTheme.colorScheme.error
                } else {
                    MaterialTheme.colorScheme.tertiary
                },
                modifier = Modifier.fillMaxWidth(),
            )

            MetricPipIndicator(
                label = stringResource(R.string.card_stress_label),
                value = career.stress,
                activeColor = MaterialTheme.colorScheme.tertiary,
                modifier = Modifier.fillMaxWidth(),
            )

            Surface(
                shape = MaterialTheme.shapes.small,
                color = survBg,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    Text(
                        text = stringResource(R.string.card_survivability_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = survFg.copy(alpha = 0.85f),
                    )
                    Text(
                        text = career.survivability,
                        style = MaterialTheme.typography.labelMedium,
                        color = survFg,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            ComparisonStatBlock(
                label = stringResource(R.string.card_next_step_label),
                value = career.nextStep,
                valueColor = MaterialTheme.colorScheme.primary,
            )

            ComparisonStatBlock(
                label = stringResource(R.string.card_free_fuel_label),
                value = career.localResource,
                valueColor = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun ComparisonStatBlock(
    label: String,
    value: String,
    valueColor: Color,
    mono: Boolean = false,
) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Text(
            text = value,
            style = if (mono) {
                MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            } else {
                MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium)
            },
            color = valueColor,
        )
    }
}
