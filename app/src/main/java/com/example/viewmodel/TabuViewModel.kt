package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.GameSfxEngine
import com.example.data.PreferencesRepository
import com.example.data.TabuWordRepository
import com.example.game.TabuDeckEngine
import com.example.model.ActionFeedback
import com.example.model.AppScreen
import com.example.model.ByTabuUiState
import com.example.model.CardActionType
import com.example.model.DEFAULT_SHARE_WEB_URL
import com.example.model.EndConditionType
import com.example.model.GameSettings
import com.example.model.MatchState
import com.example.model.TabuCard
import com.example.model.TabuCategory
import com.example.model.Team
import com.example.model.TurnCardLog
import com.example.model.TurnPhase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CompletedTurnSummary(
    val teamName: String,
    val narratorName: String,
    val teamColorIndex: Int,
    val correctCount: Int,
    val tabooCount: Int,
    val passCount: Int,
    val pointsDelta: Int,
    val cardLogs: List<TurnCardLog> = emptyList(),
    val deckExhausted: Boolean = false
)

private data class UndoSnapshot(
    val previousCard: TabuCard,
    val replacedCard: TabuCard?,
    val teamsBefore: List<Team>,
    val turnCorrect: Int,
    val turnTaboo: Int,
    val turnPass: Int,
    val turnPointsDelta: Int,
    val currentStreak: Int,
    val turnLogs: List<TurnCardLog>
)

class TabuViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = PreferencesRepository(application.applicationContext)
    private val sfx = GameSfxEngine()

    private var deckEngine: TabuDeckEngine = TabuDeckEngine(TabuWordRepository.allCards)
    private var timerJob: Job? = null
    private var feedbackCounter: Long = 0L
    private var lastUndoSnapshot: UndoSnapshot? = null

    private val _uiState = MutableStateFlow(
        ByTabuUiState(
            totalPoolCount = TabuWordRepository.allCards.size,
            selectedPoolCount = TabuWordRepository.getCardsForCategories(TabuCategory.defaultSelected).size
        )
    )
    val uiState: StateFlow<ByTabuUiState> = _uiState.asStateFlow()

    private val _lastCompletedTurn = MutableStateFlow<CompletedTurnSummary?>(null)
    val lastCompletedTurn: StateFlow<CompletedTurnSummary?> = _lastCompletedTurn.asStateFlow()

    init {
        viewModelScope.launch {
            val saved = prefsRepo.configFlow.first()
            _uiState.update { state ->
                state.copy(
                    configuredTeams = saved.teams,
                    selectedCategories = saved.selectedCategories,
                    unlockedPremiumCategories = saved.unlockedPremiumCategories,
                    shareWebUrl = saved.shareWebUrl,
                    settings = saved.settings,
                    totalPoolCount = TabuWordRepository.allCards.size,
                    selectedPoolCount = TabuWordRepository.getCardsForCategories(saved.selectedCategories).size
                )
            }
        }
    }

    private inline fun playSfxIfEnabled(action: GameSfxEngine.() -> Unit) {
        if (_uiState.value.settings.sfxEnabled) {
            sfx.action()
        }
    }

    fun onSplashFinished() {
        _uiState.update { state ->
            if (state.currentScreen == AppScreen.SPLASH) {
                playSfxIfEnabled { playTransition() }
                state.copy(currentScreen = AppScreen.MAIN_MENU)
            } else {
                state
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        if (screen != AppScreen.GAME) {
            stopTimer()
        }
        playSfxIfEnabled { playTransition() }
        _uiState.update { it.copy(currentScreen = screen) }
    }

    fun navigateBackToMenu() {
        stopTimer()
        lastUndoSnapshot = null
        _lastCompletedTurn.value = null
        playSfxIfEnabled { playTransition() }
        _uiState.update { it.copy(currentScreen = AppScreen.MAIN_MENU) }
    }

    // ==================== TEAM & PLAYER MANAGEMENT ====================

    fun addTeam() {
        _uiState.update { state ->
            if (state.configuredTeams.size >= 6) return@update state
            val nextId = (state.configuredTeams.maxOfOrNull { it.id } ?: 0) + 1
            val defaultNames = listOf("A Takımı", "B Takımı", "C Takımı", "D Takımı", "E Takımı", "F Takımı")
            val newName = defaultNames.getOrElse(state.configuredTeams.size) { "Takım $nextId" }
            val updated = state.configuredTeams + Team(
                id = nextId,
                name = newName,
                colorIndex = state.configuredTeams.size % 6,
                players = listOf("Oyuncu 1", "Oyuncu 2")
            )
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun removeTeam(teamId: Int) {
        _uiState.update { state ->
            if (state.configuredTeams.size <= 2) return@update state
            val updated = state.configuredTeams
                .filterNot { it.id == teamId }
                .mapIndexed { idx, team -> team.copy(colorIndex = idx % 6) }
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun updateTeamName(teamId: Int, newName: String) {
        val clipped = newName.take(24)
        _uiState.update { state ->
            val updated = state.configuredTeams.map { team ->
                if (team.id == teamId) team.copy(name = clipped) else team
            }
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun setTeamPlayerCount(teamId: Int, targetCount: Int) {
        val clamped = targetCount.coerceIn(1, 8)
        _uiState.update { state ->
            val updated = state.configuredTeams.map { team ->
                if (team.id != teamId) {
                    team
                } else {
                    val current = team.players
                    val resized = when {
                        clamped > current.size -> {
                            current + List(clamped - current.size) { idx ->
                                "Oyuncu ${current.size + idx + 1}"
                            }
                        }
                        clamped < current.size -> current.take(clamped)
                        else -> current
                    }
                    team.copy(players = resized)
                }
            }
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun updatePlayerName(teamId: Int, playerIndex: Int, newName: String) {
        val clipped = newName.take(20)
        _uiState.update { state ->
            val updated = state.configuredTeams.map { team ->
                if (team.id != teamId) {
                    team
                } else {
                    val mutable = team.players.toMutableList()
                    if (playerIndex in mutable.indices) {
                        mutable[playerIndex] = clipped
                    }
                    team.copy(players = mutable)
                }
            }
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun cycleTeamColor(teamId: Int) {
        _uiState.update { state ->
            val updated = state.configuredTeams.map { team ->
                if (team.id == teamId) team.copy(colorIndex = (team.colorIndex + 1) % 6) else team
            }
            persistTeams(updated)
            state.copy(configuredTeams = updated)
        }
    }

    fun shuffleTeamOrder() {
        _uiState.update { state ->
            if (state.configuredTeams.size < 2) return@update state
            val shuffled = state.configuredTeams.shuffled()
            persistTeams(shuffled)
            playSfxIfEnabled { playTransition() }
            state.copy(configuredTeams = shuffled)
        }
    }

    private fun persistTeams(teams: List<Team>) {
        viewModelScope.launch {
            prefsRepo.saveTeams(teams)
        }
    }

    // ==================== CATEGORY SELECTION ====================

    fun toggleCategory(category: TabuCategory) {
        _uiState.update { state ->
            if (category.isPremium && category !in state.unlockedPremiumCategories) {
                return@update state
            }
            val current = state.selectedCategories
            val updated = if (category in current) {
                if (current.size <= 1) return@update state
                current - category
            } else {
                current + category
            }
            viewModelScope.launch { prefsRepo.saveCategories(updated) }
            state.copy(
                selectedCategories = updated,
                selectedPoolCount = TabuWordRepository.getCardsForCategories(updated).size
            )
        }
    }

    fun selectAllCategories() {
        _uiState.update { state ->
            val allUnlocked = TabuCategory.entries
                .filter { !it.isPremium || it in state.unlockedPremiumCategories }
                .toSet()
            viewModelScope.launch { prefsRepo.saveCategories(allUnlocked) }
            state.copy(
                selectedCategories = allUnlocked,
                selectedPoolCount = TabuWordRepository.getCardsForCategories(allUnlocked).size
            )
        }
    }

    fun selectSingleCategory(category: TabuCategory) {
        _uiState.update { state ->
            if (category.isPremium && category !in state.unlockedPremiumCategories) {
                return@update state
            }
            val single = setOf(category)
            viewModelScope.launch { prefsRepo.saveCategories(single) }
            state.copy(
                selectedCategories = single,
                selectedPoolCount = TabuWordRepository.getCardsForCategories(single).size
            )
        }
    }

    fun unlockPremiumCategory(category: TabuCategory) {
        if (!category.isPremium) return
        playSfxIfEnabled { playVictory() }
        _uiState.update { state ->
            val updatedUnlocked = state.unlockedPremiumCategories + category
            val updatedSelected = state.selectedCategories + category
            viewModelScope.launch {
                prefsRepo.saveUnlockedPremium(updatedUnlocked)
                prefsRepo.saveCategories(updatedSelected)
            }
            state.copy(
                unlockedPremiumCategories = updatedUnlocked,
                selectedCategories = updatedSelected,
                selectedPoolCount = TabuWordRepository.getCardsForCategories(updatedSelected).size
            )
        }
    }

    fun unlockAllPremiumCategories() {
        playSfxIfEnabled { playVictory() }
        _uiState.update { state ->
            val updatedUnlocked = TabuCategory.premiumCategories.toSet()
            val updatedSelected = state.selectedCategories + updatedUnlocked
            viewModelScope.launch {
                prefsRepo.saveUnlockedPremium(updatedUnlocked)
                prefsRepo.saveCategories(updatedSelected)
            }
            state.copy(
                unlockedPremiumCategories = updatedUnlocked,
                selectedCategories = updatedSelected,
                selectedPoolCount = TabuWordRepository.getCardsForCategories(updatedSelected).size
            )
        }
    }

    fun updateShareWebUrl(url: String) {
        val cleaned = url.trim().take(180).ifEmpty { DEFAULT_SHARE_WEB_URL }
        viewModelScope.launch { prefsRepo.saveShareWebUrl(cleaned) }
        _uiState.update { it.copy(shareWebUrl = cleaned) }
    }

    fun playRewardRevealSfx() {
        playSfxIfEnabled { playVictory() }
    }

    // ==================== GAME SETTINGS ====================

    fun updateSettings(transform: (GameSettings) -> GameSettings) {
        _uiState.update { state ->
            val updated = transform(state.settings)
            viewModelScope.launch { prefsRepo.saveSettings(updated) }
            state.copy(settings = updated)
        }
    }

    fun resetSettings() {
        val defaults = GameSettings()
        viewModelScope.launch { prefsRepo.saveSettings(defaults) }
        _uiState.update { it.copy(settings = defaults) }
    }

    // ==================== MATCH LIFECYCLE ====================

    fun startNewMatch() {
        stopTimer()
        lastUndoSnapshot = null
        _lastCompletedTurn.value = null
        playSfxIfEnabled { playTransition() }

        val state = _uiState.value
        val activeCategories = state.selectedCategories.ifEmpty { TabuCategory.defaultSelected }
        val pool = TabuWordRepository.getCardsForCategories(activeCategories)
        deckEngine = TabuDeckEngine(pool)

        val sanitizedTeams = state.configuredTeams.mapIndexed { idx, team ->
            val cleanName = team.name.trim().ifEmpty { "Takım ${idx + 1}" }
            val cleanPlayers = team.players.ifEmpty { listOf("Oyuncu 1", "Oyuncu 2") }
                .mapIndexed { pIdx, p -> p.trim().ifEmpty { "Oyuncu ${pIdx + 1}" } }
            team.copy(
                name = cleanName,
                colorIndex = team.colorIndex % 6,
                players = cleanPlayers,
                narratorIndex = 0,
                score = 0,
                correctCount = 0,
                tabooCount = 0,
                passCount = 0
            )
        }

        _uiState.update {
            it.copy(
                currentScreen = AppScreen.GAME,
                configuredTeams = sanitizedTeams,
                match = MatchState(
                    teams = sanitizedTeams,
                    activeTeamIndex = 0,
                    currentRound = 1,
                    turnPhase = TurnPhase.READY,
                    remainingSeconds = it.settings.roundDurationSeconds,
                    currentCard = null,
                    remainingDeckCount = deckEngine.remainingCount,
                    usedCardIds = emptySet(),
                    isOvertime = false
                )
            )
        }
    }

    fun startOvertimeTiebreaker() {
        stopTimer()
        lastUndoSnapshot = null
        _lastCompletedTurn.value = null
        playSfxIfEnabled { playTransition() }

        val state = _uiState.value
        if (deckEngine.remainingCount < 10) {
            val pool = TabuWordRepository.getCardsForCategories(state.selectedCategories)
            deckEngine = TabuDeckEngine(pool)
        }

        val tiedTeamIds = state.match.winnerTeams.map { it.id }.toSet()
        val overtimeTeams = state.match.teams.filter { it.id in tiedTeamIds }.ifEmpty { state.match.teams }

        _uiState.update {
            it.copy(
                currentScreen = AppScreen.GAME,
                match = MatchState(
                    teams = overtimeTeams,
                    activeTeamIndex = 0,
                    currentRound = 1,
                    turnPhase = TurnPhase.READY,
                    remainingSeconds = it.settings.roundDurationSeconds,
                    currentCard = null,
                    remainingDeckCount = deckEngine.remainingCount,
                    usedCardIds = deckEngine.usedIds,
                    isOvertime = true
                )
            )
        }
    }

    fun startCurrentTurn() {
        val firstCard = deckEngine.drawNext()
        if (firstCard == null) {
            finishMatchToGameOver()
            return
        }
        lastUndoSnapshot = null
        _lastCompletedTurn.value = null
        playSfxIfEnabled { playTransition() }

        val duration = _uiState.value.settings.roundDurationSeconds
        _uiState.update { state ->
            state.copy(
                match = state.match.copy(
                    turnPhase = TurnPhase.PLAYING,
                    remainingSeconds = duration,
                    currentCard = firstCard,
                    remainingDeckCount = deckEngine.remainingCount,
                    usedCardIds = deckEngine.usedIds,
                    turnCorrect = 0,
                    turnTaboo = 0,
                    turnPass = 0,
                    turnPointsDelta = 0,
                    currentStreak = 0,
                    canUndoLastCard = false,
                    turnLogs = emptyList(),
                    lastFeedback = null
                )
            )
        }
        startCountdownTimer()
    }

    fun pauseGame() {
        if (_uiState.value.match.turnPhase != TurnPhase.PLAYING) return
        stopTimer()
        _uiState.update { state ->
            state.copy(match = state.match.copy(turnPhase = TurnPhase.PAUSED))
        }
    }

    fun resumeGame() {
        if (_uiState.value.match.turnPhase != TurnPhase.PAUSED) return
        playSfxIfEnabled { playTransition() }
        _uiState.update { state ->
            state.copy(match = state.match.copy(turnPhase = TurnPhase.PLAYING))
        }
        startCountdownTimer()
    }

    fun onCardAction(action: CardActionType) {
        val state = _uiState.value
        val match = state.match
        if (match.turnPhase != TurnPhase.PLAYING) return
        val currentCard = match.currentCard ?: return
        val settings = state.settings

        if (action == CardActionType.PASS &&
            settings.passLimitPerTurn > 0 &&
            match.turnPass >= settings.passLimitPerTurn
        ) {
            return
        }

        val pointDelta = when (action) {
            CardActionType.CORRECT -> 1
            CardActionType.PASS -> settings.passPenalty
            CardActionType.TABOO -> settings.tabooPenalty
        }

        // Crisp synthesized game SFX (no background music)
        when (action) {
            CardActionType.CORRECT -> playSfxIfEnabled { playCorrect() }
            CardActionType.TABOO -> playSfxIfEnabled { playTaboo() }
            CardActionType.PASS -> playSfxIfEnabled { playPass() }
        }

        val nextStreak = if (action == CardActionType.CORRECT) match.currentStreak + 1 else 0
        val newBestStreak = maxOf(match.bestStreak, nextStreak)

        val feedbackLabel = when (action) {
            CardActionType.CORRECT -> if (nextStreak >= 3) "+1 • ${nextStreak}x SERİ!" else "+1 DOĞRU"
            CardActionType.PASS -> if (pointDelta == 0) "PAS" else "$pointDelta PAS"
            CardActionType.TABOO -> if (pointDelta == 0) "TABU" else "$pointDelta TABU"
        }

        val updatedTeams = match.teams.mapIndexed { idx, team ->
            if (idx == match.activeTeamIndex) {
                team.copy(
                    score = team.score + pointDelta,
                    correctCount = team.correctCount + if (action == CardActionType.CORRECT) 1 else 0,
                    tabooCount = team.tabooCount + if (action == CardActionType.TABOO) 1 else 0,
                    passCount = team.passCount + if (action == CardActionType.PASS) 1 else 0
                )
            } else {
                team
            }
        }

        val newLog = TurnCardLog(
            word = currentCard.word,
            action = action,
            pointDelta = pointDelta
        )

        val nextCard = deckEngine.drawNext()
        lastUndoSnapshot = UndoSnapshot(
            previousCard = currentCard,
            replacedCard = nextCard,
            teamsBefore = match.teams,
            turnCorrect = match.turnCorrect,
            turnTaboo = match.turnTaboo,
            turnPass = match.turnPass,
            turnPointsDelta = match.turnPointsDelta,
            currentStreak = match.currentStreak,
            turnLogs = match.turnLogs
        )

        feedbackCounter += 1L
        val feedback = ActionFeedback(
            id = feedbackCounter,
            action = action,
            label = feedbackLabel,
            pointDelta = pointDelta
        )

        val updatedMatch = match.copy(
            teams = updatedTeams,
            currentCard = nextCard,
            remainingDeckCount = deckEngine.remainingCount,
            usedCardIds = deckEngine.usedIds,
            turnCorrect = match.turnCorrect + if (action == CardActionType.CORRECT) 1 else 0,
            turnTaboo = match.turnTaboo + if (action == CardActionType.TABOO) 1 else 0,
            turnPass = match.turnPass + if (action == CardActionType.PASS) 1 else 0,
            turnPointsDelta = match.turnPointsDelta + pointDelta,
            currentStreak = nextStreak,
            bestStreak = newBestStreak,
            canUndoLastCard = true,
            turnLogs = match.turnLogs + newLog,
            lastFeedback = feedback
        )

        _uiState.update { it.copy(match = updatedMatch) }

        if (nextCard == null) {
            completeCurrentTurnAndAdvance(deckExhausted = true)
        }
    }

    fun undoLastAction() {
        val snapshot = lastUndoSnapshot ?: return
        val match = _uiState.value.match
        if (match.turnPhase != TurnPhase.PLAYING) return

        snapshot.replacedCard?.let { deckEngine.putBackOnTop(it) }
        lastUndoSnapshot = null
        playSfxIfEnabled { playPass() }

        _uiState.update { state ->
            state.copy(
                match = state.match.copy(
                    teams = snapshot.teamsBefore,
                    currentCard = snapshot.previousCard,
                    remainingDeckCount = deckEngine.remainingCount,
                    usedCardIds = deckEngine.usedIds,
                    turnCorrect = snapshot.turnCorrect,
                    turnTaboo = snapshot.turnTaboo,
                    turnPass = snapshot.turnPass,
                    turnPointsDelta = snapshot.turnPointsDelta,
                    currentStreak = snapshot.currentStreak,
                    canUndoLastCard = false,
                    turnLogs = snapshot.turnLogs,
                    lastFeedback = null
                )
            )
        }
    }

    fun endTurnEarly() {
        val phase = _uiState.value.match.turnPhase
        if (phase == TurnPhase.PLAYING || phase == TurnPhase.PAUSED) {
            playSfxIfEnabled { playTransition() }
            completeCurrentTurnAndAdvance(deckExhausted = false)
        }
    }

    fun finishMatchToGameOver() {
        stopTimer()
        lastUndoSnapshot = null
        playSfxIfEnabled { playVictory() }
        _uiState.update { state ->
            state.copy(
                currentScreen = AppScreen.GAME_OVER,
                match = state.match.copy(
                    turnPhase = TurnPhase.TURN_SUMMARY,
                    currentCard = null,
                    canUndoLastCard = false
                )
            )
        }
    }

    private fun startCountdownTimer() {
        stopTimer()
        timerJob = viewModelScope.launch {
            while (true) {
                delay(1000L)
                val current = _uiState.value
                if (current.match.turnPhase != TurnPhase.PLAYING) break
                val nextSeconds = (current.match.remainingSeconds - 1).coerceAtLeast(0)
                _uiState.update { state ->
                    state.copy(match = state.match.copy(remainingSeconds = nextSeconds))
                }
                if (nextSeconds in 1..5) {
                    playSfxIfEnabled { playTick() }
                }
                if (nextSeconds == 0) {
                    playSfxIfEnabled { playTimeUp() }
                    completeCurrentTurnAndAdvance(deckExhausted = false)
                    break
                }
            }
        }
    }

    private fun completeCurrentTurnAndAdvance(deckExhausted: Boolean) {
        stopTimer()
        lastUndoSnapshot = null
        val state = _uiState.value
        val match = state.match
        val settings = state.settings
        val finishedTeam = match.activeTeam

        if (finishedTeam != null) {
            _lastCompletedTurn.value = CompletedTurnSummary(
                teamName = finishedTeam.name,
                narratorName = finishedTeam.currentNarratorName,
                teamColorIndex = finishedTeam.colorIndex,
                correctCount = match.turnCorrect,
                tabooCount = match.turnTaboo,
                passCount = match.turnPass,
                pointsDelta = match.turnPointsDelta,
                cardLogs = match.turnLogs,
                deckExhausted = deckExhausted
            )
        }

        // Advance narrator index for the team that just finished its turn
        val teamsWithRotatedNarrator = match.teams.mapIndexed { idx, team ->
            if (idx == match.activeTeamIndex && team.players.isNotEmpty()) {
                team.copy(narratorIndex = (team.narratorIndex + 1) % team.players.size)
            } else {
                team
            }
        }

        val isLastTeamInRound = match.activeTeamIndex >= teamsWithRotatedNarrator.lastIndex
        val shouldEndMatch = when {
            deckExhausted -> true
            match.isOvertime -> isLastTeamInRound
            settings.endConditionType == EndConditionType.ROUNDS ->
                isLastTeamInRound && match.currentRound >= settings.totalRoundsPerTeam
            settings.endConditionType == EndConditionType.TARGET_SCORE ->
                isLastTeamInRound && teamsWithRotatedNarrator.any { it.score >= settings.targetScore }
            else -> false
        }

        if (shouldEndMatch) {
            _uiState.update { it.copy(match = it.match.copy(teams = teamsWithRotatedNarrator)) }
            finishMatchToGameOver()
            return
        }

        val nextTeamIndex = if (isLastTeamInRound) 0 else match.activeTeamIndex + 1
        val nextRound = if (isLastTeamInRound) match.currentRound + 1 else match.currentRound

        _uiState.update { current ->
            current.copy(
                match = current.match.copy(
                    teams = teamsWithRotatedNarrator,
                    activeTeamIndex = nextTeamIndex,
                    currentRound = nextRound,
                    turnPhase = TurnPhase.READY,
                    remainingSeconds = settings.roundDurationSeconds,
                    currentCard = null,
                    turnCorrect = 0,
                    turnTaboo = 0,
                    turnPass = 0,
                    turnPointsDelta = 0,
                    currentStreak = 0,
                    canUndoLastCard = false,
                    turnLogs = emptyList(),
                    lastFeedback = null
                )
            )
        }
    }

    private fun stopTimer() {
        timerJob?.cancel()
        timerJob = null
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
        sfx.release()
    }
}
