package com.example.model

enum class TabuCategory(
    val id: String,
    val displayName: String,
    val accentHex: Long,
    val isPremium: Boolean = false,
    val priceTl: Int = 0,
    val isKidsCategory: Boolean = false,
    val badgeText: String? = null
) {
    // 12 Classic Free Categories
    GENEL_KULTUR("genel_kultur", "Genel Kültür", 0xFF00F0FF),
    TEKNOLOJI("teknoloji", "Teknoloji", 0xFF38BDF8),
    SPOR("spor", "Spor", 0xFF00F280),
    TARIH("tarih", "Tarih", 0xFFFFC400),
    COGRAFYA("cografya", "Coğrafya", 0xFF2DD4BF),
    YEMEK("yemek", "Yemek", 0xFFFF6D3F),
    HAYVANLAR("hayvanlar", "Hayvanlar", 0xFFA3E635),
    FILMLER_DIZILER("filmler_diziler", "Filmler ve Diziler", 0xFFFF2E97),
    OYUNLAR("oyunlar", "Oyunlar", 0xFFB06BFF),
    GUNLUK_YASAM("gunluk_yasam", "Günlük Yaşam", 0xFF60A5FA),
    ZOR_KELIMELER("zor_kelimeler", "Zor Kelimeler", 0xFFFF2A5F),
    EGLENCELI_KELIMELER("eglenceli_kelimeler", "Eğlenceli Kelimeler", 0xFFFF5EC4),

    // Special Free Kids Category
    COCUKLAR(
        id = "cocuklar",
        displayName = "Çocuklar İçin",
        accentHex = 0xFF00F280,
        isPremium = false,
        priceTl = 0,
        isKidsCategory = true,
        badgeText = "ÜCRETSİZ"
    ),

    // 5 Paid Special / Surprise Categories (199 TL each)
    SURPRIZ_KELIMELER(
        id = "surpriz_kelimeler",
        displayName = "Sürpriz Kelimeler",
        accentHex = 0xFFFFC400,
        isPremium = true,
        priceTl = 199,
        badgeText = "199 ₺"
    ),
    OZEL_KELIMELER(
        id = "ozel_kelimeler",
        displayName = "Özel Kelimeler VIP",
        accentHex = 0xFFFF2E97,
        isPremium = true,
        priceTl = 199,
        badgeText = "199 ₺"
    ),
    PARTI_MUHABBET(
        id = "parti_muhabbet",
        displayName = "Parti & Muhabbet",
        accentHex = 0xFFFF6D3F,
        isPremium = true,
        priceTl = 199,
        badgeText = "199 ₺"
    ),
    BILIM_UZAY(
        id = "bilim_uzay",
        displayName = "Bilim ve Uzay",
        accentHex = 0xFF00F0FF,
        isPremium = true,
        priceTl = 199,
        badgeText = "199 ₺"
    ),
    MUZIK_SANAT(
        id = "muzik_sanat",
        displayName = "Müzik ve Sanat",
        accentHex = 0xFFB06BFF,
        isPremium = true,
        priceTl = 199,
        badgeText = "199 ₺"
    );

    companion object {
        val standardFreeCategories: List<TabuCategory> =
            entries.filter { !it.isPremium && !it.isKidsCategory }

        val specialCategories: List<TabuCategory> =
            entries.filter { it.isPremium || it.isKidsCategory }

        val premiumCategories: List<TabuCategory> =
            entries.filter { it.isPremium }

        val defaultSelected: Set<TabuCategory> =
            entries.filter { !it.isPremium }.toSet()
    }
}

data class TabuCard(
    val id: String,
    val word: String,
    val forbiddenWords: List<String>,
    val category: TabuCategory
)

data class Team(
    val id: Int,
    val name: String,
    val colorIndex: Int,
    val players: List<String> = listOf("Oyuncu 1", "Oyuncu 2"),
    val narratorIndex: Int = 0,
    val score: Int = 0,
    val correctCount: Int = 0,
    val tabooCount: Int = 0,
    val passCount: Int = 0
) {
    val playerCount: Int
        get() = players.size

    val currentNarratorName: String
        get() = players.getOrNull(narratorIndex.mod(players.size.coerceAtLeast(1)))
            ?.trim()
            ?.ifEmpty { "${narratorIndex + 1}. Oyuncu" }
            ?: "Oyuncu 1"
}

enum class EndConditionType {
    ROUNDS,
    TARGET_SCORE
}

data class GameSettings(
    val roundDurationSeconds: Int = 60,
    val passPenalty: Int = -1,
    val tabooPenalty: Int = -1,
    val passLimitPerTurn: Int = 0,
    val endConditionType: EndConditionType = EndConditionType.ROUNDS,
    val totalRoundsPerTeam: Int = 3,
    val targetScore: Int = 25,
    val sfxEnabled: Boolean = true,
    val vibrationEnabled: Boolean = true
)

enum class CardActionType {
    CORRECT,
    PASS,
    TABOO
}

data class TurnCardLog(
    val word: String,
    val action: CardActionType,
    val pointDelta: Int
)

enum class TurnPhase {
    READY,
    PLAYING,
    PAUSED,
    TURN_SUMMARY
}

enum class AppScreen {
    SPLASH,
    MAIN_MENU,
    TEAM_SETUP,
    CATEGORY_SELECTION,
    SETTINGS,
    HOW_TO_PLAY,
    ABOUT,
    GAME,
    GAME_OVER
}

data class ActionFeedback(
    val id: Long,
    val action: CardActionType,
    val label: String,
    val pointDelta: Int
)

data class SurpriseReward(
    val title: String,
    val description: String,
    val badge: String
)

data class MatchState(
    val teams: List<Team> = emptyList(),
    val activeTeamIndex: Int = 0,
    val currentRound: Int = 1,
    val turnPhase: TurnPhase = TurnPhase.READY,
    val remainingSeconds: Int = 60,
    val currentCard: TabuCard? = null,
    val remainingDeckCount: Int = 0,
    val usedCardIds: Set<String> = emptySet(),
    val turnCorrect: Int = 0,
    val turnTaboo: Int = 0,
    val turnPass: Int = 0,
    val turnPointsDelta: Int = 0,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val canUndoLastCard: Boolean = false,
    val turnLogs: List<TurnCardLog> = emptyList(),
    val isOvertime: Boolean = false,
    val lastFeedback: ActionFeedback? = null
) {
    val activeTeam: Team?
        get() = teams.getOrNull(activeTeamIndex)

    val winnerTeams: List<Team>
        get() {
            if (teams.isEmpty()) return emptyList()
            val maxScore = teams.maxOf { it.score }
            return teams.filter { it.score == maxScore }
        }

    val isTie: Boolean
        get() = winnerTeams.size > 1
}

data class ByTabuUiState(
    val currentScreen: AppScreen = AppScreen.SPLASH,
    val configuredTeams: List<Team> = defaultTeams(),
    val selectedCategories: Set<TabuCategory> = TabuCategory.defaultSelected,
    val unlockedPremiumCategories: Set<TabuCategory> = emptySet(),
    val shareWebUrl: String = DEFAULT_SHARE_WEB_URL,
    val settings: GameSettings = GameSettings(),
    val match: MatchState = MatchState(),
    val totalPoolCount: Int = 0,
    val selectedPoolCount: Int = 0
)

const val DEFAULT_SHARE_WEB_URL = "https://ais-pre-ukoc7jgk4y2glmnu4rf2sm-704092082830.europe-west2.run.app"

fun defaultTeams(): List<Team> = listOf(
    Team(id = 1, name = "A Takımı", colorIndex = 0, players = listOf("Oyuncu 1", "Oyuncu 2")),
    Team(id = 2, name = "B Takımı", colorIndex = 1, players = listOf("Oyuncu 1", "Oyuncu 2"))
)
