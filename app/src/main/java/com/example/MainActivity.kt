package com.example

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppScreen
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.CategorySelectionScreen
import com.example.ui.screens.GameOverScreen
import com.example.ui.screens.GameScreen
import com.example.ui.screens.HowToPlayScreen
import com.example.ui.screens.MainMenuScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.TeamSetupScreen
import com.example.ui.theme.ByTabuTheme
import com.example.viewmodel.TabuViewModel
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lockRefreshRateTo60Fps()
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            ByTabuTheme {
                ByTabuApp()
            }
        }
    }

    private fun lockRefreshRateTo60Fps() {
        runCatching {
            val attrs = window.attributes
            attrs.preferredRefreshRate = 60f

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val activeDisplay = display
                val currentMode = activeDisplay?.mode
                val best60HzMode = activeDisplay?.supportedModes
                    ?.filter { mode ->
                        currentMode == null ||
                            (mode.physicalWidth == currentMode.physicalWidth &&
                                mode.physicalHeight == currentMode.physicalHeight)
                    }
                    ?.minByOrNull { abs(it.refreshRate - 60f) }

                if (best60HzMode != null) {
                    attrs.preferredDisplayModeId = best60HzMode.modeId
                }
            }
            window.attributes = attrs
        }
    }
}

@Composable
fun ByTabuApp(
    viewModel: TabuViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val lastCompletedTurn by viewModel.lastCompletedTurn.collectAsStateWithLifecycle()
    val lifecycleOwner = LocalLifecycleOwner.current

    // Auto-pause active timer if user switches apps or locks screen
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                viewModel.pauseGame()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Direct screen switching avoids dual-tree composition during navigation for instant 60 FPS response
    when (uiState.currentScreen) {
        AppScreen.SPLASH -> {
            SplashScreen(onFinished = viewModel::onSplashFinished)
        }

        AppScreen.MAIN_MENU -> {
            MainMenuScreen(
                uiState = uiState,
                onStartGame = viewModel::startNewMatch,
                onOpenTeams = { viewModel.navigateTo(AppScreen.TEAM_SETUP) },
                onOpenCategories = { viewModel.navigateTo(AppScreen.CATEGORY_SELECTION) },
                onOpenSettings = { viewModel.navigateTo(AppScreen.SETTINGS) },
                onOpenHowToPlay = { viewModel.navigateTo(AppScreen.HOW_TO_PLAY) },
                onOpenAbout = { viewModel.navigateTo(AppScreen.ABOUT) }
            )
        }

        AppScreen.TEAM_SETUP -> {
            TeamSetupScreen(
                teams = uiState.configuredTeams,
                onAddTeam = viewModel::addTeam,
                onRemoveTeam = viewModel::removeTeam,
                onUpdateTeamName = viewModel::updateTeamName,
                onSetTeamPlayerCount = viewModel::setTeamPlayerCount,
                onUpdatePlayerName = viewModel::updatePlayerName,
                onCycleTeamColor = viewModel::cycleTeamColor,
                onShuffleTeams = viewModel::shuffleTeamOrder,
                onStartGame = viewModel::startNewMatch,
                onBack = viewModel::navigateBackToMenu
            )
        }

        AppScreen.CATEGORY_SELECTION -> {
            CategorySelectionScreen(
                selectedCategories = uiState.selectedCategories,
                unlockedPremiumCategories = uiState.unlockedPremiumCategories,
                selectedPoolCount = uiState.selectedPoolCount,
                onToggleCategory = viewModel::toggleCategory,
                onSelectAll = viewModel::selectAllCategories,
                onSelectSingle = viewModel::selectSingleCategory,
                onUnlockCategory = viewModel::unlockPremiumCategory,
                onUnlockAllPremium = viewModel::unlockAllPremiumCategories,
                onStartGame = viewModel::startNewMatch,
                onBack = viewModel::navigateBackToMenu
            )
        }

        AppScreen.SETTINGS -> {
            SettingsScreen(
                settings = uiState.settings,
                onUpdateSettings = viewModel::updateSettings,
                onResetSettings = viewModel::resetSettings,
                onBack = viewModel::navigateBackToMenu
            )
        }

        AppScreen.HOW_TO_PLAY -> {
            HowToPlayScreen(
                onStartGame = viewModel::startNewMatch,
                onBack = viewModel::navigateBackToMenu
            )
        }

        AppScreen.ABOUT -> {
            AboutScreen(
                totalCardCount = uiState.totalPoolCount,
                onBack = viewModel::navigateBackToMenu
            )
        }

        AppScreen.GAME -> {
            GameScreen(
                match = uiState.match,
                settings = uiState.settings,
                lastCompletedTurn = lastCompletedTurn,
                onStartTurn = viewModel::startCurrentTurn,
                onCardAction = viewModel::onCardAction,
                onPause = viewModel::pauseGame,
                onResume = viewModel::resumeGame,
                onEndTurnEarly = viewModel::endTurnEarly,
                onFinishMatch = viewModel::finishMatchToGameOver,
                onExitToMenu = viewModel::navigateBackToMenu
            )
        }

        AppScreen.GAME_OVER -> {
            GameOverScreen(
                match = uiState.match,
                shareWebUrl = "",
                onRevealReward = viewModel::playRewardRevealSfx,
                onPlayAgain = viewModel::startNewMatch,
                onPlayOvertime = viewModel::startOvertimeTiebreaker,
                onMainMenu = viewModel::navigateBackToMenu
            )
        }
    }
}
