package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocalTaxi
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.LocalTaxi
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.AppLanguage
import com.example.data.TurkishTransitRepository
import com.example.data.UiStrings
import com.example.ui.screens.ExploreRoutesScreen
import com.example.ui.screens.NearbyAndTripsScreen
import com.example.ui.screens.RouteDetailScreen
import com.example.ui.screens.SavedAndGuideScreen
import com.example.ui.screens.TaxiCalculatorScreen
import java.util.Locale

private object Routes {
  const val EXPLORE = "explore"
  const val NEARBY = "nearby"
  const val CALCULATOR = "calculator"
  const val SAVED = "saved"
  const val DETAIL = "detail/{routeId}"

  fun detail(routeId: String) = "detail/$routeId"
}

private data class TopLevelTab(
  val route: String,
  val labelProvider: (AppLanguage) -> String,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val topTabs =
  listOf(
    TopLevelTab(
      route = Routes.EXPLORE,
      labelProvider = UiStrings::tabRoutes,
      selectedIcon = Icons.Filled.Explore,
      unselectedIcon = Icons.Outlined.Explore,
      testTag = "nav_tab_explore",
    ),
    TopLevelTab(
      route = Routes.NEARBY,
      labelProvider = UiStrings::tabNearby,
      selectedIcon = Icons.Filled.Place,
      unselectedIcon = Icons.Outlined.Place,
      testTag = "nav_tab_nearby",
    ),
    TopLevelTab(
      route = Routes.CALCULATOR,
      labelProvider = UiStrings::tabTaxi,
      selectedIcon = Icons.Filled.LocalTaxi,
      unselectedIcon = Icons.Outlined.LocalTaxi,
      testTag = "nav_tab_calculator",
    ),
    TopLevelTab(
      route = Routes.SAVED,
      labelProvider = UiStrings::tabGuide,
      selectedIcon = Icons.Filled.Bookmark,
      unselectedIcon = Icons.Outlined.BookmarkBorder,
      testTag = "nav_tab_saved",
    ),
  )

@Composable
fun YolRehberApp(viewModel: TransitViewModel = viewModel()) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val configuration = LocalConfiguration.current
  val systemLocale = configuration.locales.get(0) ?: Locale.getDefault()
  val effectiveLang =
    if (uiState.language == AppLanguage.SYSTEM) AppLanguage.fromSystemLocale(systemLocale)
    else uiState.language
  val effectiveState = uiState.copy(language = effectiveLang)

  var showLanguageDialog by remember { mutableStateOf(false) }

  if (showLanguageDialog) {
    LanguagePickerDialog(
      selectedLanguage = uiState.language,
      systemLocale = systemLocale,
      onSelectLanguage = viewModel::setLanguage,
      onDismiss = { showLanguageDialog = false },
    )
  }

  val navController = rememberNavController()
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentRoute = backStackEntry?.destination?.route
  val showChrome = currentRoute in topTabs.map { it.route }

  val context = LocalContext.current
  val speechHelper = remember(context) { TurkishSpeechHelper(context) }
  DisposableEffect(speechHelper) { onDispose { speechHelper.release() } }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val isExpanded = maxWidth >= 840.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets(0, 0, 0, 0),
      bottomBar = {
        if (showChrome && !isExpanded) {
          NavigationBar {
            topTabs.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationBarItem(
                selected = selected,
                onClick = {
                  navController.navigate(tab.route) {
                    popUpTo(Routes.EXPLORE) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                  }
                },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = null,
                  )
                },
                label = {
                  Text(
                    text = tab.labelProvider(effectiveLang),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (showChrome && isExpanded) {
          NavigationRail {
            topTabs.forEach { tab ->
              val selected = currentRoute == tab.route
              NavigationRailItem(
                selected = selected,
                onClick = {
                  navController.navigate(tab.route) {
                    popUpTo(Routes.EXPLORE) { saveState = true }
                    launchSingleTop = true
                    restoreState = true
                  }
                },
                icon = {
                  Icon(
                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                    contentDescription = null,
                  )
                },
                label = {
                  Text(
                    text = tab.labelProvider(effectiveLang),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                modifier = Modifier.testTag(tab.testTag),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = Routes.EXPLORE,
          modifier = Modifier.weight(1f).fillMaxSize(),
        ) {
          composable(Routes.EXPLORE) {
            ExploreRoutesScreen(
              uiState = effectiveState,
              selectedLanguagePref = uiState.language,
              onSelectHub = viewModel::selectHub,
              onSearchChange = viewModel::updateSearchQuery,
              onOpenLanguagePicker = { showLanguageDialog = true },
              onSelectCurrency = viewModel::setCurrency,
              onToggleFavorite = viewModel::toggleFavorite,
              onOpenRoute = { routeId -> navController.navigate(Routes.detail(routeId)) },
            )
          }

          composable(Routes.NEARBY) {
            NearbyAndTripsScreen(
              uiState = effectiveState,
              onSelectHotelArea = viewModel::selectHotelArea,
              onSelectVenueCategory = viewModel::selectVenueCategory,
              onRefreshFx = viewModel::refreshExchangeRates,
              onSpeakTurkish = speechHelper::speak,
            )
          }

          composable(Routes.CALCULATOR) {
            TaxiCalculatorScreen(
              calcState = effectiveState.taxiCalculator,
              lang = effectiveLang,
              currency = effectiveState.currency,
              onSelectCity = viewModel::selectCalculatorCity,
              onDistanceChange = viewModel::updateCalculatorDistance,
              onToggleRushHour = viewModel::toggleCalculatorRushHour,
              onToggleTurquoise = viewModel::toggleCalculatorTurquoise,
              onSelectToll = viewModel::selectCalculatorToll,
            )
          }

          composable(Routes.SAVED) {
            SavedAndGuideScreen(
              uiState = effectiveState,
              onToggleFavorite = viewModel::toggleFavorite,
              onToggleChecklist = viewModel::toggleChecklistItem,
              onOpenRoute = { routeId -> navController.navigate(Routes.detail(routeId)) },
              onSpeakTurkish = speechHelper::speak,
            )
          }

          composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("routeId") { type = NavType.StringType }),
          ) { entry ->
            val routeId = entry.arguments?.getString("routeId") ?: "saw_pendik"
            val route =
              TurkishTransitRepository.getRouteById(routeId)
                ?: TurkishTransitRepository.routes.first()
            RouteDetailScreen(
              route = route,
              lang = effectiveLang,
              currency = effectiveState.currency,
              selectedMode = effectiveState.selectedTransitMode,
              isFavorite = route.id in effectiveState.favoriteRouteIds,
              customHotelName = effectiveState.customHotelName,
              onSelectMode = viewModel::selectTransitMode,
              onUpdateHotelName = viewModel::updateCustomHotelName,
              onToggleFavorite = { viewModel.toggleFavorite(route.id) },
              onToggleLanguage = { showLanguageDialog = true },
              onSpeakTurkish = speechHelper::speak,
              onBack = { navController.popBackStack() },
            )
          }
        }
      }
    }
  }
}
