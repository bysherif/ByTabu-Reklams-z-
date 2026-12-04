package com.example.game

import com.example.model.TabuCard
import kotlin.random.Random

/**
 * Manages a non-repeating shuffled deck of Tabu cards for an entire match.
 */
class TabuDeckEngine(
    cards: List<TabuCard>,
    random: Random = Random.Default
) {
    private val deck: ArrayDeque<TabuCard> = ArrayDeque(cards.shuffled(random))
    private val seenCardIds: MutableSet<String> = mutableSetOf()

    val remainingCount: Int
        get() = deck.size

    val usedIds: Set<String>
        get() = seenCardIds.toSet()

    fun drawNext(): TabuCard? {
        while (deck.isNotEmpty()) {
            val candidate = deck.removeFirst()
            if (seenCardIds.add(candidate.id)) {
                return candidate
            }
        }
        return null
    }

    fun putBackOnTop(card: TabuCard) {
        if (seenCardIds.remove(card.id)) {
            deck.addFirst(card)
        }
    }
}
