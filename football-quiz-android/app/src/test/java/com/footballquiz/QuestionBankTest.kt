package com.footballquiz

import com.footballquiz.data.QuestionBank
import com.footballquiz.model.Difficulty
import com.footballquiz.model.QuizMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionBankTest {

    @Test
    fun hasAtLeast30OriginalQuestions() {
        assertTrue(QuestionBank.allQuestions.size >= 30)
    }

    @Test
    fun everyQuestionHasFourChoicesAndValidIndex() {
        QuestionBank.allQuestions.forEach { q ->
            assertEquals(4, q.options.en.size)
            assertEquals(4, q.options.fr.size)
            assertEquals(4, q.options.ar.size)
            assertTrue(q.correctIndex in 0..3)
        }
    }

    @Test
    fun dailyChallengeReturnsFiveQuestions() {
        val daily = QuestionBank.buildRound(QuizMode.DAILY, Difficulty.MEDIUM)
        assertEquals(5, daily.size)
    }
}
