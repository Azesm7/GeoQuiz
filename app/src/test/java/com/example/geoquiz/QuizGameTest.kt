package com.example.geoquiz

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizGameTest {

    @Test
    fun quiz_containsSixQuestionsWithExpectedAnswers() {
        assertEquals(6, QuizQuestions.all.size)
        assertEquals(
            listOf(true, true, false, false, true, true),
            QuizQuestions.all.map { it.correctAnswer }
        )
    }

    @Test
    fun answer_correctIncrementsScoreAndHidesAnswerButtons() {
        val game = QuizGame()
        val answered = game.answer(answer = true)
        assertEquals(1, answered.score)
        assertTrue(answered.answered)
        assertFalse(answered.showAnswerButtons)
        assertTrue(answered.showNextButton)
        assertFalse(answered.finished)
    }

    @Test
    fun answer_wrongDoesNotIncrementScore() {
        val game = QuizGame(currentIndex = 2) // правильный ответ false
        val answered = game.answer(answer = true)
        assertEquals(0, answered.score)
        assertTrue(answered.answered)
    }

    @Test
    fun answeringLastQuestionFinishesQuizAndHidesNext() {
        var game = QuizGame(currentIndex = 5)
        assertTrue(game.isLastQuestion)
        game = game.answer(answer = true)
        assertTrue(game.finished)
        assertFalse(game.showAnswerButtons)
        assertFalse(game.showNextButton)
        assertEquals(1, game.score)
        assertEquals(game, game.next())
    }

    @Test
    fun fullPass_countsAllCorrectAnswers() {
        var game = QuizGame()
        QuizQuestions.all.forEach { question ->
            game = game.answer(question.correctAnswer)
            if (!game.finished) game = game.next()
        }
        assertTrue(game.finished)
        assertEquals(6, game.score)
        assertEquals(6, game.totalQuestions)
    }

    @Test
    fun restart_resetsState() {
        val finished = QuizGame(currentIndex = 5, score = 5, answered = true, finished = true)
        val restarted = finished.restart()
        assertEquals(QuizGame(), restarted)
    }
}
