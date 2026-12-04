package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.DEFAULT_SHARE_WEB_URL
import com.example.model.EndConditionType
import com.example.model.GameSettings
import com.example.model.TabuCategory
import com.example.model.Team
import com.example.model.defaultTeams
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.byTabuDataStore: DataStore<Preferences> by preferencesDataStore(name = "bytabu_prefs")

data class PersistedConfig(
    val teams: List<Team>,
    val selectedCategories: Set<TabuCategory>,
    val unlockedPremiumCategories: Set<TabuCategory>,
    val shareWebUrl: String,
    val settings: GameSettings
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val TEAMS_V2 = stringPreferencesKey("teams_v2")
        val SELECTED_CATEGORIES = stringPreferencesKey("selected_categories_v2")
        val UNLOCKED_PREMIUM = stringPreferencesKey("unlocked_premium_v1")
        val SHARE_WEB_URL = stringPreferencesKey("share_web_url_v1")
        val ROUND_DURATION = intPreferencesKey("round_duration")
        val PASS_PENALTY = intPreferencesKey("pass_penalty")
        val TABOO_PENALTY = intPreferencesKey("taboo_penalty")
        val PASS_LIMIT = intPreferencesKey("pass_limit")
        val END_CONDITION = stringPreferencesKey("end_condition")
        val TOTAL_ROUNDS = intPreferencesKey("total_rounds")
        val TARGET_SCORE = intPreferencesKey("target_score")
        val SFX_ENABLED = booleanPreferencesKey("sfx_enabled")
        val VIBRATION_ENABLED = booleanPreferencesKey("vibration_enabled")
    }

    val configFlow: Flow<PersistedConfig> = context.byTabuDataStore.data.map { prefs ->
        val rawTeams = prefs[Keys.TEAMS_V2]
        val parsedTeams = if (rawTeams.isNullOrBlank()) {
            defaultTeams()
        } else {
            val decoded = rawTeams.split(TEAM_DELIMITER)
                .filter { it.isNotBlank() }
                .take(6)
                .mapIndexedNotNull { idx, entry ->
                    val parts = entry.split(FIELD_DELIMITER)
                    val name = parts.getOrNull(0)?.trim().orEmpty().ifEmpty { "Takım ${idx + 1}" }
                    val colorIndex = parts.getOrNull(1)?.toIntOrNull() ?: (idx % 6)
                    val playersRaw = parts.getOrNull(2).orEmpty()
                    val players = playersRaw.split(PLAYER_DELIMITER)
                        .map { it.trim() }
                        .filter { it.isNotEmpty() }
                        .ifEmpty { listOf("Oyuncu 1", "Oyuncu 2") }
                        .take(8)
                    Team(
                        id = idx + 1,
                        name = name,
                        colorIndex = colorIndex % 6,
                        players = players
                    )
                }
            if (decoded.size < 2) defaultTeams() else decoded
        }

        val rawUnlocked = prefs[Keys.UNLOCKED_PREMIUM]
        val unlockedPremium = if (rawUnlocked.isNullOrBlank()) {
            emptySet()
        } else {
            rawUnlocked.split(",")
                .mapNotNull { id -> TabuCategory.entries.firstOrNull { it.id == id && it.isPremium } }
                .toSet()
        }

        val rawCategories = prefs[Keys.SELECTED_CATEGORIES]
        val parsedCategories = if (rawCategories.isNullOrBlank()) {
            TabuCategory.defaultSelected
        } else {
            val mapped = rawCategories.split(",")
                .mapNotNull { id -> TabuCategory.entries.firstOrNull { it.id == id } }
                .filter { !it.isPremium || it in unlockedPremium }
                .toSet()
            mapped.ifEmpty { TabuCategory.defaultSelected }
        }

        val endCondition = prefs[Keys.END_CONDITION]?.let { name ->
            runCatching { EndConditionType.valueOf(name) }.getOrDefault(EndConditionType.ROUNDS)
        } ?: EndConditionType.ROUNDS

        val settings = GameSettings(
            roundDurationSeconds = prefs[Keys.ROUND_DURATION] ?: 60,
            passPenalty = prefs[Keys.PASS_PENALTY] ?: -1,
            tabooPenalty = prefs[Keys.TABOO_PENALTY] ?: -1,
            passLimitPerTurn = prefs[Keys.PASS_LIMIT] ?: 0,
            endConditionType = endCondition,
            totalRoundsPerTeam = prefs[Keys.TOTAL_ROUNDS] ?: 3,
            targetScore = prefs[Keys.TARGET_SCORE] ?: 25,
            sfxEnabled = prefs[Keys.SFX_ENABLED] ?: true,
            vibrationEnabled = prefs[Keys.VIBRATION_ENABLED] ?: true
        )

        val savedShareUrl = prefs[Keys.SHARE_WEB_URL]?.trim().orEmpty()
        val effectiveShareUrl = if (savedShareUrl.isBlank() || savedShareUrl.equals("https://bytabu.app", ignoreCase = true)) {
            DEFAULT_SHARE_WEB_URL
        } else {
            savedShareUrl
        }

        PersistedConfig(
            teams = parsedTeams,
            selectedCategories = parsedCategories,
            unlockedPremiumCategories = unlockedPremium,
            shareWebUrl = effectiveShareUrl,
            settings = settings
        )
    }

    suspend fun saveTeams(teams: List<Team>) {
        context.byTabuDataStore.edit { prefs ->
            prefs[Keys.TEAMS_V2] = teams.joinToString(TEAM_DELIMITER) { team ->
                val safeName = sanitize(team.name).ifEmpty { "Takım ${team.id}" }
                val safePlayers = team.players.ifEmpty { listOf("Oyuncu 1", "Oyuncu 2") }
                    .mapIndexed { idx, p -> sanitize(p).ifEmpty { "Oyuncu ${idx + 1}" } }
                    .joinToString(PLAYER_DELIMITER)
                "$safeName$FIELD_DELIMITER${team.colorIndex}$FIELD_DELIMITER$safePlayers"
            }
        }
    }

    suspend fun saveCategories(categories: Set<TabuCategory>) {
        val safe = categories.ifEmpty { TabuCategory.defaultSelected }
        context.byTabuDataStore.edit { prefs ->
            prefs[Keys.SELECTED_CATEGORIES] = safe.joinToString(",") { it.id }
        }
    }

    suspend fun saveUnlockedPremium(unlocked: Set<TabuCategory>) {
        context.byTabuDataStore.edit { prefs ->
            prefs[Keys.UNLOCKED_PREMIUM] = unlocked.joinToString(",") { it.id }
        }
    }

    suspend fun saveShareWebUrl(url: String) {
        context.byTabuDataStore.edit { prefs ->
            prefs[Keys.SHARE_WEB_URL] = url.trim().ifEmpty { DEFAULT_SHARE_WEB_URL }
        }
    }

    suspend fun saveSettings(settings: GameSettings) {
        context.byTabuDataStore.edit { prefs ->
            prefs[Keys.ROUND_DURATION] = settings.roundDurationSeconds
            prefs[Keys.PASS_PENALTY] = settings.passPenalty
            prefs[Keys.TABOO_PENALTY] = settings.tabooPenalty
            prefs[Keys.PASS_LIMIT] = settings.passLimitPerTurn
            prefs[Keys.END_CONDITION] = settings.endConditionType.name
            prefs[Keys.TOTAL_ROUNDS] = settings.totalRoundsPerTeam
            prefs[Keys.TARGET_SCORE] = settings.targetScore
            prefs[Keys.SFX_ENABLED] = settings.sfxEnabled
            prefs[Keys.VIBRATION_ENABLED] = settings.vibrationEnabled
        }
    }

    private fun sanitize(value: String): String =
        value.replace(TEAM_DELIMITER, " ")
            .replace(FIELD_DELIMITER, " ")
            .replace(PLAYER_DELIMITER, " ")
            .trim()

    companion object {
        private const val TEAM_DELIMITER = "###"
        private const val FIELD_DELIMITER = ":::"
        private const val PLAYER_DELIMITER = ";;;"
    }
}
