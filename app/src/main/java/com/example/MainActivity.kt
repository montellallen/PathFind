package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ai.configureAppCheck
import com.example.data.CareerCatalog
import com.example.ui.JobsViewModel
import com.example.ui.PathFindViewModel
import com.example.ui.screens.CareerDetailScreen
import com.example.ui.screens.CompareScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.JobsScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.theme.PathFindTheme

const val ROUTE_ONBOARDING = "onboarding"
const val ROUTE_HOME = "home"
const val ROUTE_JOBS = "jobs"
const val ROUTE_COMPARE = "compare"
const val ROUTE_PROFILE = "profile"
const val ROUTE_CAREER_DETAIL = "career_detail/{careerId}"

private data class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val TOP_LEVEL_DESTINATIONS = listOf(
    TopLevelDestination(
        route = ROUTE_HOME,
        labelRes = R.string.nav_paths,
        selectedIcon = Icons.Rounded.Explore,
        unselectedIcon = Icons.Outlined.Explore,
        testTag = "nav_paths",
    ),
    TopLevelDestination(
        route = ROUTE_JOBS,
        labelRes = R.string.nav_jobs,
        selectedIcon = Icons.Rounded.Work,
        unselectedIcon = Icons.Outlined.WorkOutline,
        testTag = "nav_jobs",
    ),
    TopLevelDestination(
        route = ROUTE_COMPARE,
        labelRes = R.string.nav_compare,
        selectedIcon = Icons.AutoMirrored.Rounded.CompareArrows,
        unselectedIcon = Icons.AutoMirrored.Outlined.CompareArrows,
        testTag = "nav_compare",
    ),
    TopLevelDestination(
        route = ROUTE_PROFILE,
        labelRes = R.string.nav_profile,
        selectedIcon = Icons.Rounded.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "nav_profile",
    ),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Configure Firebase App Check with launch intent before any UI or Firebase calls.
        configureAppCheck(this, intent)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
            navigationBarStyle = SystemBarStyle.auto(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
        )
        setContent {
            PathFindTheme {
                PathFindApp()
            }
        }
    }
}

@Composable
fun PathFindApp(
    viewModel: PathFindViewModel = viewModel(),
    jobsViewModel: JobsViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val jobsUiState by jobsViewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentAlignment = Alignment.Center,
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
        return
    }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showNavigationChrome = currentRoute in TOP_LEVEL_DESTINATIONS.map { it.route }
    val startDestination = if (uiState.hasCompletedOnboarding) ROUTE_HOME else ROUTE_ONBOARDING

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showNavigationChrome && !useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                    ) {
                        TOP_LEVEL_DESTINATIONS.forEach { dest ->
                            val isSelected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    DestinationIcon(
                                        dest = dest,
                                        isSelected = isSelected,
                                        compareCount = uiState.selectedCareerIds.size,
                                    )
                                },
                                label = { Text(text = stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }
            },
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
            ) {
                if (showNavigationChrome && useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxHeight(),
                    ) {
                        TOP_LEVEL_DESTINATIONS.forEach { dest ->
                            val isSelected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { navigateToTab(dest.route) },
                                icon = {
                                    DestinationIcon(
                                        dest = dest,
                                        isSelected = isSelected,
                                        compareCount = uiState.selectedCareerIds.size,
                                    )
                                },
                                label = { Text(text = stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag),
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = startDestination,
                    enterTransition = {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(220),
                        )
                    },
                    exitTransition = {
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Left,
                            animationSpec = tween(220),
                        )
                    },
                    popEnterTransition = {
                        slideIntoContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(220),
                        )
                    },
                    popExitTransition = {
                        slideOutOfContainer(
                            towards = AnimatedContentTransitionScope.SlideDirection.Right,
                            animationSpec = tween(220),
                        )
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    composable(route = ROUTE_ONBOARDING) {
                        OnboardingScreen(
                            uiState = uiState,
                            situationOptions = viewModel.situationOptions,
                            onDisplayNameChange = viewModel::onDisplayNameChange,
                            onBirthMonthChange = viewModel::onBirthMonthChange,
                            onBirthDayChange = viewModel::onBirthDayChange,
                            onBirthYearChange = viewModel::onBirthYearChange,
                            onZipChange = viewModel::onZipChange,
                            onSituationChange = viewModel::onSituationChange,
                            onSubmit = {
                                viewModel.saveProfile {
                                    navController.navigate(ROUTE_HOME) {
                                        popUpTo(ROUTE_ONBOARDING) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            },
                        )
                    }

                    composable(route = ROUTE_HOME) {
                        HomeScreen(
                            uiState = uiState,
                            onSelectFieldFilter = viewModel::onFieldFilterSelected,
                            onSelectSalaryFilter = viewModel::onSalaryFilterSelected,
                            onSelectSortOption = viewModel::onSortOptionSelected,
                            onClearPathFilters = viewModel::clearPathFilters,
                            onSearchQueryChange = viewModel::onPathSearchQueryChange,
                            onToggleCareer = viewModel::onToggleCareerSelection,
                            onOpenCareerDetail = { careerId ->
                                navController.navigate("career_detail/$careerId") {
                                    launchSingleTop = true
                                }
                            },
                            onClearSelection = viewModel::clearSelection,
                            onFindJobsForCareer = { careerTitle ->
                                jobsViewModel.searchForCareer(careerTitle)
                                navigateToTab(ROUTE_JOBS)
                            },
                            onNavigateToProfile = { navigateToTab(ROUTE_PROFILE) },
                            onNavigateToCompare = { navigateToTab(ROUTE_COMPARE) },
                        )
                    }

                    composable(
                        route = ROUTE_CAREER_DETAIL,
                        arguments = listOf(navArgument("careerId") { type = NavType.StringType }),
                        enterTransition = {
                            scaleIn(initialScale = 0.90f, animationSpec = tween(260)) +
                                fadeIn(animationSpec = tween(220))
                        },
                        exitTransition = {
                            fadeOut(animationSpec = tween(180))
                        },
                        popEnterTransition = {
                            fadeIn(animationSpec = tween(180))
                        },
                        popExitTransition = {
                            scaleOut(targetScale = 0.92f, animationSpec = tween(220)) +
                                fadeOut(animationSpec = tween(180))
                        },
                    ) { entry ->
                        val careerId = entry.arguments?.getString("careerId").orEmpty()
                        val career = CareerCatalog.findById(careerId)
                        val isSelectedForCompare = careerId in uiState.selectedCareerIds
                        val canSelectMore = uiState.selectedCareerIds.size < 4 || isSelectedForCompare
                        CareerDetailScreen(
                            career = career,
                            matchInfo = career?.let { uiState.resumeScanResult?.matchForCareer(it.id) },
                            isSelectedForCompare = isSelectedForCompare,
                            canSelectMoreForCompare = canSelectMore,
                            onBack = { navController.popBackStack() },
                            onToggleCompare = viewModel::onToggleCareerSelection,
                            onFindJobs = { title ->
                                jobsViewModel.searchForCareer(title)
                                navigateToTab(ROUTE_JOBS)
                            },
                        )
                    }

                    composable(route = ROUTE_JOBS) {
                        val recommendedRoleQueries = uiState.resumeScanResult
                            ?.recommendedCareers
                            ?.map { it.title }
                            .orEmpty()
                        JobsScreen(
                            uiState = jobsUiState,
                            quickQueries = jobsViewModel.quickQueries,
                            recommendedQueries = recommendedRoleQueries,
                            onQueryChange = jobsViewModel::onQueryChange,
                            onLocationChange = jobsViewModel::onLocationChange,
                            onToggleRemoteOnly = jobsViewModel::onToggleRemoteOnly,
                            onQuickQuerySelected = jobsViewModel::searchForCareer,
                            onSearch = jobsViewModel::executeSearch,
                        )
                    }

                    composable(route = ROUTE_COMPARE) {
                        CompareScreen(
                            selectedCareers = uiState.selectedCareers,
                            onBack = { navigateToTab(ROUTE_HOME) },
                        )
                    }

                    composable(route = ROUTE_PROFILE) {
                        ProfileScreen(
                            uiState = uiState,
                            situationOptions = viewModel.situationOptions,
                            onDisplayNameChange = viewModel::onDisplayNameChange,
                            onHeadlineChange = viewModel::onHeadlineChange,
                            onBirthMonthChange = viewModel::onBirthMonthChange,
                            onBirthDayChange = viewModel::onBirthDayChange,
                            onBirthYearChange = viewModel::onBirthYearChange,
                            onZipChange = viewModel::onZipChange,
                            onSituationChange = viewModel::onSituationChange,
                            onPhotoPicked = viewModel::onProfilePhotoPicked,
                            onRemovePhoto = viewModel::onRemoveProfilePhoto,
                            onResumePicked = viewModel::onResumePicked,
                            onRemoveResume = viewModel::onRemoveResume,
                            onRescanResume = viewModel::rescanCurrentResume,
                            onExploreField = { fieldName ->
                                viewModel.onFieldFilterSelected(fieldName)
                                navigateToTab(ROUTE_HOME)
                            },
                            onFindJobsForRole = { roleTitle ->
                                jobsViewModel.searchForCareer(roleTitle)
                                navigateToTab(ROUTE_JOBS)
                            },
                            onSaveProfile = viewModel::saveProfile,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DestinationIcon(
    dest: TopLevelDestination,
    isSelected: Boolean,
    compareCount: Int,
) {
    val icon = if (isSelected) dest.selectedIcon else dest.unselectedIcon
    val label = stringResource(dest.labelRes)
    if (dest.route == ROUTE_COMPARE && compareCount > 0) {
        BadgedBox(
            badge = {
                Badge {
                    Text(text = compareCount.toString())
                }
            }
        ) {
            Icon(imageVector = icon, contentDescription = label)
        }
    } else {
        Icon(imageVector = icon, contentDescription = label)
    }
}
