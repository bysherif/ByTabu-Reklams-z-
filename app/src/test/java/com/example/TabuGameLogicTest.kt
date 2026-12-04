package com.example

import com.example.data.TabuWordRepository
import com.example.game.TabuDeckEngine
import com.example.model.MatchState
import com.example.model.TabuCategory
import com.example.model.Team
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Locale

class TabuGameLogicTest {

    private val turkishLocale = Locale.forLanguageTag("tr-TR")

    @Test
    fun wordPoolHasAtLeast60FreeAndOver90PaidUniqueTurkishCardsPerCategory() {
        val allCards = TabuWordRepository.allCards
        assertTrue("Expected at least 1200 cards, got ${allCards.size}", allCards.size >= 1200)

        assertEquals(18, TabuCategory.entries.size)
        assertEquals(5, TabuCategory.premiumCategories.size)
        assertFalse("Kids category must be free", TabuCategory.COCUKLAR.isPremium)
        assertEquals(0, TabuCategory.COCUKLAR.priceTl)
        TabuCategory.premiumCategories.forEach { cat ->
            assertEquals("Premium category ${cat.displayName} must be 199 TL", 199, cat.priceTl)
        }

        TabuCategory.entries.forEach { category ->
            val count = TabuWordRepository.countForCategory(category)
            if (category.isPremium) {
                assertTrue(
                    "Paid category ${category.displayName} must have > 90 cards, got $count",
                    count > 90
                )
            } else {
                assertTrue(
                    "Free category ${category.displayName} must have >= 60 cards, got $count",
                    count >= 60
                )
            }
        }

        // Verify unique IDs and unique target words
        val seenIds = mutableSetOf<String>()
        val seenWords = mutableSetOf<String>()
        allCards.forEach { card ->
            assertTrue("Duplicate card id: ${card.id}", seenIds.add(card.id))
            val normalizedWord = card.word.trim().uppercase(turkishLocale)
            assertTrue("Duplicate target word: $normalizedWord", seenWords.add(normalizedWord))
            assertEquals("Card ${card.word} must have 5 forbidden words", 5, card.forbiddenWords.size)
            card.forbiddenWords.forEach { fw ->
                assertTrue("Blank forbidden word in ${card.word}", fw.isNotBlank())
            }
        }
    }

    @Test
    fun deckEngineNeverRepeatsCardsDuringMatch() {
        val allCards = TabuWordRepository.allCards
        val engine = TabuDeckEngine(allCards)
        val drawnIds = mutableSetOf<String>()

        repeat(allCards.size) {
            val drawn = engine.drawNext()
            assertNotNull(drawn)
            assertTrue("Card repeated: ${drawn!!.id}", drawnIds.add(drawn.id))
        }
        assertNull("Deck should be exhausted after drawing all cards", engine.drawNext())
        assertEquals(allCards.size, drawnIds.size)
    }

    @Test
    fun matchStateDetectsWinnerAndTieAccurately() {
        val winningState = MatchState(
            teams = listOf(
                Team(id = 1, name = "A Takımı", colorIndex = 0, score = 14),
                Team(id = 2, name = "B Takımı", colorIndex = 1, score = 9),
                Team(id = 3, name = "C Takımı", colorIndex = 2, score = 11)
            )
        )
        assertFalse(winningState.isTie)
        assertEquals(listOf("A Takımı"), winningState.winnerTeams.map { it.name })

        val tieState = MatchState(
            teams = listOf(
                Team(id = 1, name = "A Takımı", colorIndex = 0, score = 12),
                Team(id = 2, name = "B Takımı", colorIndex = 1, score = 12),
                Team(id = 3, name = "C Takımı", colorIndex = 2, score = 8)
            )
        )
        assertTrue(tieState.isTie)
        assertEquals(listOf("A Takımı", "B Takımı"), tieState.winnerTeams.map { it.name })
    }
}
