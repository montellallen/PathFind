package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.Sort
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.AttachMoney
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.CareerSortOption
import com.example.domain.LaborRuleSeverity
import com.example.domain.SalaryFilter
import com.example.model.CareerPath
import com.example.model.RecommendedCareer
import com.example.model.SurvivabilityTier
import com.example.ui.FILTER_ALL
import com.example.ui.FILTER_RECOMMENDED
import com.example.ui.PathFindUiState
import com.example.ui.components.ProfileAvatar
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val HOLD_TO_EXPAND_MS = 2000L
private const val HOLD_FEEDBACK_DELAY_MS = 120L

@Composable
fun HomeScreen(
    uiState: PathFindUiState,
    onSelectFieldFilter: (String) -> Unit,
    onSelectSalaryFilter: (SalaryFilter) -> Unit,
    onSelectSortOption: (CareerSortOption) -> Unit,
    onClearPathFilters: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onToggleCareer: (String) -> Unit,
    onOpenCareerDetail: (String) -> Unit,
    onClearSelection: () -> Unit,
    onFindJobsForCareer: (String) -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToCompare: () -> Unit,
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            HomeTopHeader(
                displayName = uiState.savedDisplayName,
                photoPath = uiState.profilePicturePath,
                userAge = uiState.userAge,
                userZip = uiState.userZip,
                onProfileClick = onNavigateToProfile,
            )
        },
        floatingActionButton = {
            AnimatedVisibility(
                visible = uiState.selectedCareerIds.isNotEmpty(),
                enter = fadeIn() + scaleIn(),
                exit = fadeOut() + scaleOut(),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        shadowElevation = 2.dp,
                    ) {
                        IconButton(
                            onClick = onClearSelection,
                            modifier = Modifier.testTag("clear_selection_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = stringResource(R.string.cd_clear_selection),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }

                    ExtendedFloatingActionButton(
                        onClick = onNavigateToCompare,
                        shape = MaterialTheme.shapes.large,
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        icon = {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.CompareArrows,
                                contentDescription = stringResource(R.string.cd_compare),
                            )
                        },
                        text = {
                            Text(
                                text = stringResource(
                                    R.string.home_compare_button_format,
                                    uiState.selectedCareerIds.size,
                                ),
                                style = MaterialTheme.typography.titleSmall,
                            )
                        },
                        modifier = Modifier.testTag("compare_button"),
                    )
                }
            }
        },
    ) { innerPadding ->
        val scanResult = uiState.resumeScanResult
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 760.dp),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 8.dp,
                    bottom = if (uiState.selectedCareerIds.isNotEmpty()) 96.dp else 24.dp,
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                item(key = "labor_banner") {
                    LaborRuleBanner(
                        badge = uiState.laborNotice.badge,
                        message = uiState.laborNotice.message,
                        severity = uiState.laborNotice.severity,
                    )
                }

                if (!uiState.hasResume) {
                    item(key = "resume_nudge") {
                        ResumeNudgeCard(onGoToProfile = onNavigateToProfile)
                    }
                }

                item(key = "path_search") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        OutlinedTextField(
                            value = uiState.pathSearchQuery,
                            onValueChange = onSearchQueryChange,
                            placeholder = { Text(stringResource(R.string.home_search_hint)) },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = null,
                                )
                            },
                            trailingIcon = {
                                if (uiState.pathSearchQuery.isNotEmpty()) {
                                    IconButton(onClick = { onSearchQueryChange("") }) {
                                        Icon(
                                            imageVector = Icons.Rounded.Close,
                                            contentDescription = null,
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = CircleShape,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("paths_search_input"),
                        )

                        PathsSortButton(
                            selectedSort = uiState.selectedSortOption,
                            hasResumeMatches = uiState.resumeScanResult != null,
                            onSelectSort = onSelectSortOption,
                        )
                    }
                }

                item(key = "salary_filters") {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(SalaryFilter.entries) { salaryFilter ->
                            val isSelected = salaryFilter == uiState.selectedSalaryFilter
                            val labelRes = when (salaryFilter) {
                                SalaryFilter.ANY -> R.string.home_salary_any
                                SalaryFilter.UNDER_45K -> R.string.home_salary_under_45k
                                SalaryFilter.AT_LEAST_45K -> R.string.home_salary_45k_plus
                                SalaryFilter.AT_LEAST_65K -> R.string.home_salary_65k_plus
                                SalaryFilter.AT_LEAST_85K -> R.string.home_salary_85k_plus
                                SalaryFilter.AT_LEAST_100K -> R.string.home_salary_100k_plus
                            }
                            FilterChip(
                                selected = isSelected,
                                onClick = { onSelectSalaryFilter(salaryFilter) },
                                shape = CircleShape,
                                leadingIcon = if (salaryFilter == SalaryFilter.ANY || isSelected) {
                                    {
                                        Icon(
                                            imageVector = Icons.Rounded.AttachMoney,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp),
                                        )
                                    }
                                } else {
                                    null
                                },
                                label = {
                                    Text(
                                        text = stringResource(labelRes),
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.tertiaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                    selectedLeadingIconColor = MaterialTheme.colorScheme.onTertiaryContainer,
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = isSelected,
                                    borderColor = MaterialTheme.colorScheme.outlineVariant,
                                ),
                                modifier = Modifier.testTag("salary_chip_${salaryFilter.name.lowercase()}"),
                            )
                        }
                    }
                }

                item(key = "hold_hint") {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TouchApp,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp),
                        )
                        Text(
                            text = stringResource(R.string.home_hold_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                if (uiState.availableFields.size > 2) {
                    item(key = "field_filters") {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(uiState.availableFields) { field ->
                                val isSelected = field == uiState.selectedFieldFilter
                                val isRecommendedChip = field == FILTER_RECOMMENDED
                                FilterChip(
                                    selected = isSelected,
                                    onClick = { onSelectFieldFilter(field) },
                                    shape = CircleShape,
                                    leadingIcon = if (isRecommendedChip) {
                                        {
                                            Icon(
                                                imageVector = Icons.Rounded.AutoAwesome,
                                                contentDescription = null,
                                                modifier = Modifier.size(16.dp),
                                            )
                                        }
                                    } else {
                                        null
                                    },
                                    label = {
                                        Text(
                                            text = when (field) {
                                                FILTER_ALL -> stringResource(R.string.home_filter_all)
                                                FILTER_RECOMMENDED -> stringResource(R.string.home_filter_recommended)
                                                else -> field
                                            },
                                            style = MaterialTheme.typography.labelLarge,
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = if (isRecommendedChip) {
                                            MaterialTheme.colorScheme.primaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.secondaryContainer
                                        },
                                        selectedLabelColor = if (isRecommendedChip) {
                                            MaterialTheme.colorScheme.onPrimaryContainer
                                        } else {
                                            MaterialTheme.colorScheme.onSecondaryContainer
                                        },
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                        labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = isSelected,
                                        borderColor = MaterialTheme.colorScheme.outlineVariant,
                                    ),
                                    modifier = Modifier.testTag("filter_chip_$field"),
                                )
                            }
                        }
                    }
                }

                item(key = "results_summary") {
                    val hasActiveFilters = uiState.selectedFieldFilter != FILTER_ALL ||
                        uiState.selectedSalaryFilter != SalaryFilter.ANY ||
                        uiState.selectedSortOption != CareerSortOption.SKILL_RELEVANCE ||
                        uiState.pathSearchQuery.isNotBlank()
                    val sortLabel = when (uiState.selectedSortOption) {
                        CareerSortOption.SKILL_RELEVANCE -> stringResource(R.string.home_sort_skills)
                        CareerSortOption.SALARY_LOW_TO_HIGH -> stringResource(R.string.home_sort_low_high)
                        CareerSortOption.SALARY_HIGH_TO_LOW -> stringResource(R.string.home_sort_high_low)
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "${stringResource(R.string.home_results_count_format, uiState.filteredCareers.size)} · $sortLabel",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        if (hasActiveFilters) {
                            TextButton(
                                onClick = onClearPathFilters,
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("clear_path_filters_button"),
                            ) {
                                Text(text = stringResource(R.string.home_clear_filters))
                            }
                        }
                    }
                }

                if (uiState.filteredCareers.isEmpty()) {
                    item(key = "empty_state") {
                        EmptyCareersCard(
                            isFilteredOut = uiState.unlockedCareersCount > 0,
                            onEditProfile = onNavigateToProfile,
                            onClearFilters = onClearPathFilters,
                        )
                    }
                } else {
                    items(
                        items = uiState.filteredCareers,
                        key = { it.id },
                    ) { career ->
                        val isSelected = career.id in uiState.selectedCareerIds
                        val canSelectMore = uiState.selectedCareerIds.size < 4 || isSelected
                        CareerPathCard(
                            career = career,
                            isSelected = isSelected,
                            canSelect = canSelectMore,
                            matchInfo = scanResult?.matchForCareer(career.id),
                            onToggle = { onToggleCareer(career.id) },
                            onOpenDetail = { onOpenCareerDetail(career.id) },
                            onFindJobs = { onFindJobsForCareer(career.title) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeTopHeader(
    displayName: String,
    photoPath: String?,
    userAge: Int,
    userZip: String,
    onProfileClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column(modifier = Modifier.weight(1f)) {
            if (displayName.isNotBlank()) {
                Text(
                    text = stringResource(R.string.home_greeting_format, displayName),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.home_title_format, userAge, userZip),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            } else {
                Text(
                    text = stringResource(R.string.home_title_format, userAge, userZip),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.home_rent_baseline),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        Spacer(modifier = Modifier.width(12.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = onProfileClick)
                .testTag("profile_button"),
        ) {
            ProfileAvatar(
                photoPath = photoPath,
                displayName = displayName,
                size = 44.dp,
                border = BorderStroke(2.dp, MaterialTheme.colorScheme.primaryContainer),
            )
        }
    }
}

@Composable
private fun LaborRuleBanner(
    badge: String,
    message: String,
    severity: LaborRuleSeverity,
) {
    val containerColor: Color
    val contentColor: Color
    when (severity) {
        LaborRuleSeverity.UNDERAGE -> {
            containerColor = MaterialTheme.colorScheme.errorContainer
            contentColor = MaterialTheme.colorScheme.onErrorContainer
        }
        LaborRuleSeverity.MINOR_14_15, LaborRuleSeverity.MINOR_16_17 -> {
            containerColor = MaterialTheme.colorScheme.tertiaryContainer
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer
        }
        LaborRuleSeverity.ADULT -> {
            containerColor = MaterialTheme.colorScheme.primaryContainer
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        }
    }

    Surface(
        shape = MaterialTheme.shapes.large,
        color = containerColor,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = contentColor.copy(alpha = 0.14f),
                modifier = Modifier.size(36.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Gavel,
                        contentDescription = stringResource(R.string.cd_labor_rule),
                        tint = contentColor,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelMedium,
                    color = contentColor,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = message,
                    style = MaterialTheme.typography.bodyMedium,
                    color = contentColor.copy(alpha = 0.9f),
                )
            }
        }
    }
}

@Composable
private fun ResumeNudgeCard(onGoToProfile: () -> Unit) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("resume_nudge_card"),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSecondaryContainer,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.home_upload_resume_nudge_title),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                )
                Text(
                    text = stringResource(R.string.home_upload_resume_nudge_body),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.85f),
                )
            }
            FilledTonalButton(
                onClick = onGoToProfile,
                shape = CircleShape,
                modifier = Modifier.height(48.dp),
            ) {
                Text(text = stringResource(R.string.home_upload_resume_nudge_button))
            }
        }
    }
}

@Composable
private fun CareerPathCard(
    career: CareerPath,
    isSelected: Boolean,
    canSelect: Boolean,
    matchInfo: RecommendedCareer?,
    onToggle: () -> Unit,
    onOpenDetail: () -> Unit,
    onFindJobs: () -> Unit,
) {
    val scope = rememberCoroutineScope()
    val haptics = LocalHapticFeedback.current
    val holdProgress = remember(career.id) { Animatable(0f) }
    var isHolding by remember(career.id) { mutableStateOf(false) }

    val currentCanSelect by rememberUpdatedState(canSelect)
    val currentOnToggle by rememberUpdatedState(onToggle)
    val currentOnOpenDetail by rememberUpdatedState(onOpenDetail)

    val borderColor by animateColorAsState(
        targetValue = when {
            isHolding -> MaterialTheme.colorScheme.primary
            isSelected -> MaterialTheme.colorScheme.primary
            else -> Color.Transparent
        },
        label = "card_border_color",
    )

    val containerColor by animateColorAsState(
        targetValue = when {
            isHolding -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.50f)
            isSelected -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            else -> MaterialTheme.colorScheme.surfaceContainerLow
        },
        label = "card_bg_color",
    )

    val (survBg, survText) = when (career.survivabilityTier) {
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

    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = if (isSelected || isHolding) BorderStroke(2.dp, borderColor) else null,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                val scale = 1f - (0.018f * holdProgress.value)
                scaleX = scale
                scaleY = scale
            }
            .pointerInput(career.id) {
                val touchSlop = viewConfiguration.touchSlop
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = true, pass = PointerEventPass.Main)
                    val startPosition = down.position
                    var completed = false
                    var movedBeyondSlop = false
                    var released = false

                    val holdJob = scope.launch {
                        try {
                            delay(HOLD_FEEDBACK_DELAY_MS)
                            isHolding = true
                            haptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            holdProgress.snapTo(0f)
                            holdProgress.animateTo(
                                targetValue = 1f,
                                animationSpec = tween(
                                    durationMillis = (HOLD_TO_EXPAND_MS - HOLD_FEEDBACK_DELAY_MS).toInt(),
                                    easing = LinearEasing,
                                ),
                            )
                            completed = true
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            isHolding = false
                            holdProgress.snapTo(0f)
                            currentOnOpenDetail()
                        } catch (_: CancellationException) {
                            // User released early or scrolled away
                        }
                    }

                    try {
                        while (!released && !completed) {
                            val event = awaitPointerEvent(PointerEventPass.Main)
                            val change = event.changes.firstOrNull { it.id == down.id }
                            if (change == null) {
                                break
                            }
                            if (!change.pressed) {
                                released = true
                                break
                            }
                            if ((change.position - startPosition).getDistance() > touchSlop) {
                                movedBeyondSlop = true
                                break
                            }
                        }
                    } finally {
                        holdJob.cancel()
                        if (!completed) {
                            isHolding = false
                            scope.launch { holdProgress.snapTo(0f) }
                            if (released && !movedBeyondSlop && currentCanSelect) {
                                currentOnToggle()
                            }
                        }
                    }
                }
            }
            .semantics { selected = isSelected }
            .testTag("career_card_${career.id}"),
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        if (matchInfo != null) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer,
                            ) {
                                Text(
                                    text = stringResource(R.string.card_match_format, matchInfo.matchPercent),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        ) {
                            Text(
                                text = career.field,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surfaceContainerHighest,
                        ) {
                            Text(
                                text = stringResource(R.string.card_min_age_format, career.minAge),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            )
                        }
                    }

                    Text(
                        text = career.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                    )

                    if (matchInfo != null && matchInfo.reason.isNotBlank()) {
                        Text(
                            text = matchInfo.reason,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }

                IconButton(
                    onClick = { if (canSelect) onToggle() },
                    modifier = Modifier.testTag("career_checkbox_${career.id}"),
                ) {
                    Icon(
                        imageVector = if (isSelected) {
                            Icons.Rounded.CheckCircle
                        } else {
                            Icons.Outlined.RadioButtonUnchecked
                        },
                        contentDescription = stringResource(R.string.cd_select_career),
                        tint = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.size(26.dp),
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column {
                    Text(
                        text = career.salaryRange,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = MaterialTheme.typography.labelMedium.fontFamily,
                            fontWeight = FontWeight.Bold,
                        ),
                        color = MaterialTheme.colorScheme.secondary,
                    )
                    Text(
                        text = career.hourly,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }

                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                ) {
                    Text(
                        text = "${stringResource(R.string.card_barrier_label)}: ${career.barrier}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                MetricPipIndicator(
                    label = stringResource(R.string.card_danger_label),
                    value = career.danger,
                    activeColor = if (career.danger >= 3) {
                        MaterialTheme.colorScheme.error
                    } else {
                        MaterialTheme.colorScheme.tertiary
                    },
                    modifier = Modifier.weight(1f),
                )
                MetricPipIndicator(
                    label = stringResource(R.string.card_stress_label),
                    value = career.stress,
                    activeColor = MaterialTheme.colorScheme.tertiary,
                    modifier = Modifier.weight(1f),
                )
            }

            Surface(
                shape = MaterialTheme.shapes.small,
                color = survBg,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = stringResource(R.string.card_survivability_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = survText.copy(alpha = 0.85f),
                    )
                    Text(
                        text = career.survivability,
                        style = MaterialTheme.typography.labelMedium,
                        color = survText,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.TrendingUp,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = "${stringResource(R.string.card_next_step_label)}: ${career.nextStep}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                }

                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocalLibrary,
                        contentDescription = stringResource(R.string.cd_resource),
                        tint = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier
                            .padding(top = 1.dp)
                            .size(16.dp),
                    )
                    Text(
                        text = "${stringResource(R.string.card_free_fuel_label)}: ${career.localResource}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FilledTonalButton(
                    onClick = onFindJobs,
                    shape = CircleShape,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("find_jobs_${career.id}"),
                ) {
                    Text(
                        text = stringResource(R.string.jobs_find_button),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                Surface(
                    shape = CircleShape,
                    color = if (isHolding) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHighest
                    },
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.TouchApp,
                            contentDescription = stringResource(R.string.cd_hold_progress),
                            tint = if (isHolding) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = if (isHolding) {
                                stringResource(
                                    R.string.card_holding_format,
                                    (holdProgress.value * 100).toInt().coerceIn(0, 100),
                                )
                            } else {
                                stringResource(R.string.card_hold_cue)
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isHolding) {
                                MaterialTheme.colorScheme.onPrimary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isHolding) FontWeight.Bold else FontWeight.Medium,
                        )
                    }
                }
            }
            }

            if (isHolding && holdProgress.value > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerHighest),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(holdProgress.value.coerceIn(0f, 1f))
                            .height(5.dp)
                            .background(MaterialTheme.colorScheme.primary),
                    )
                }
            }
        }
    }
}

@Composable
fun MetricPipIndicator(
    label: String,
    value: Int,
    activeColor: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = "$value/5",
                    style = MaterialTheme.typography.labelMedium,
                    color = activeColor,
                    fontWeight = FontWeight.Bold,
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                for (step in 1..5) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(
                                if (step <= value) activeColor else MaterialTheme.colorScheme.outlineVariant
                            )
                    )
                }
            }
        }
    }
}

@Composable
private fun PathsSortButton(
    selectedSort: CareerSortOption,
    hasResumeMatches: Boolean,
    onSelectSort: (CareerSortOption) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    val isCustomSort = selectedSort != CareerSortOption.SKILL_RELEVANCE

    Box {
        FilledTonalButton(
            onClick = { expanded = true },
            shape = CircleShape,
            contentPadding = PaddingValues(horizontal = 14.dp),
            colors = if (isCustomSort) {
                androidx.compose.material3.ButtonDefaults.filledTonalButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            } else {
                androidx.compose.material3.ButtonDefaults.filledTonalButtonColors()
            },
            modifier = Modifier
                .height(56.dp)
                .testTag("paths_sort_button"),
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Sort,
                contentDescription = stringResource(R.string.cd_sort_paths),
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = stringResource(R.string.home_sort_button),
                style = MaterialTheme.typography.labelLarge,
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            Text(
                text = stringResource(R.string.home_sort_menu_title),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f))

            val items = listOf(
                Triple(
                    CareerSortOption.SKILL_RELEVANCE,
                    R.string.home_sort_skills,
                    Icons.Rounded.AutoAwesome,
                ),
                Triple(
                    CareerSortOption.SALARY_LOW_TO_HIGH,
                    R.string.home_sort_low_high,
                    Icons.Rounded.ArrowUpward,
                ),
                Triple(
                    CareerSortOption.SALARY_HIGH_TO_LOW,
                    R.string.home_sort_high_low,
                    Icons.Rounded.ArrowDownward,
                ),
            )

            items.forEach { (option, labelRes, icon) ->
                val isSelected = option == selectedSort
                DropdownMenuItem(
                    text = {
                        Column {
                            Text(
                                text = stringResource(labelRes),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.onSurface
                                },
                            )
                            if (option == CareerSortOption.SKILL_RELEVANCE) {
                                Text(
                                    text = stringResource(
                                        if (hasResumeMatches) {
                                            R.string.home_sort_skills_hint_active
                                        } else {
                                            R.string.home_sort_skills_hint_no_resume
                                        }
                                    ),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.size(20.dp),
                        )
                    },
                    trailingIcon = if (isSelected) {
                        {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp),
                            )
                        }
                    } else {
                        null
                    },
                    onClick = {
                        onSelectSort(option)
                        expanded = false
                    },
                    modifier = Modifier.testTag("sort_option_${option.name.lowercase()}"),
                )
            }
        }
    }
}

@Composable
private fun EmptyCareersCard(
    isFilteredOut: Boolean,
    onEditProfile: () -> Unit,
    onClearFilters: () -> Unit,
) {
    Surface(
        shape = MaterialTheme.shapes.extraLarge,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = if (isFilteredOut) Icons.Rounded.Search else Icons.Rounded.LocalLibrary,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp),
            )
            Text(
                text = stringResource(
                    if (isFilteredOut) R.string.home_filtered_empty_title else R.string.home_empty_title
                ),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
            )
            Text(
                text = stringResource(
                    if (isFilteredOut) R.string.home_filtered_empty_subtitle else R.string.home_empty_subtitle
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(4.dp))
            FilledTonalButton(
                onClick = if (isFilteredOut) onClearFilters else onEditProfile,
                shape = CircleShape,
                modifier = Modifier.height(48.dp),
            ) {
                Text(
                    text = stringResource(
                        if (isFilteredOut) R.string.home_clear_filters else R.string.home_profile_button
                    )
                )
            }
        }
    }
}
