package com.example.data

import com.example.data.cards.CardsBatch1
import com.example.data.cards.CardsBatch2
import com.example.data.cards.CardsBatch3
import com.example.data.cards.CardsBatch4
import com.example.data.cards.CardsBatch5
import com.example.data.cards.CardsBatch6
import com.example.data.cards.CardsBatch7
import com.example.data.cards.CardsBatch8
import com.example.model.TabuCard
import com.example.model.TabuCategory

object TabuWordRepository {
    val allCards: List<TabuCard> by lazy {
        buildList {
            addAll(CardsBatch1.cards)
            addAll(CardsBatch2.cards)
            addAll(CardsBatch3.cards)
            addAll(CardsBatch4.cards)
            addAll(CardsBatch5.cards)
            addAll(CardsBatch6.cards)
            addAll(CardsBatch7.cards)
            addAll(CardsBatch8.cards)
        }
    }

    val cardsByCategory: Map<TabuCategory, List<TabuCard>> by lazy {
        allCards.groupBy { it.category }
    }

    fun countForCategory(category: TabuCategory): Int =
        cardsByCategory[category]?.size ?: 0

    fun getCardsForCategories(categories: Set<TabuCategory>): List<TabuCard> {
        val active = categories.ifEmpty { TabuCategory.defaultSelected }
        return allCards.filter { it.category in active }
    }
}
