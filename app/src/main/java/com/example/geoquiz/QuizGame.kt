package com.example.geoquiz

/**
 * Неизменяемое состояние игры GeoQuiz. Каждый ответ или переход создаёт
 * новое состояние, что упрощает работу с Compose и модульные тесты.
 */
data class QuizGame(
    val questions: List<QuizQuestion> = QuizQuestions.all,
    val currentIndex: Int = 0,
    val score: Int = 0,
    val answered: Boolean = false,
    val finished: Boolean = false,
) {
    val currentQuestion: QuizQuestion
        get() = questions[currentIndex]

    val totalQuestions: Int
        get() = questions.size

    val isLastQuestion: Boolean
        get() = currentIndex == questions.lastIndex

    /** Кнопки True/False видны, пока пользователь не ответил на текущий вопрос. */
    val showAnswerButtons: Boolean
        get() = !answered && !finished

    /** Кнопка Next скрывается и блокируется после ответа на последний вопрос. */
    val showNextButton: Boolean
        get() = !finished && !(isLastQuestion && answered)

    fun answer(answer: Boolean): QuizGame {
        if (answered || finished) return this
        val isCorrect = answer == currentQuestion.correctAnswer
        return copy(
            score = if (isCorrect) score + 1 else score,
            answered = true,
            finished = isLastQuestion,
        )
    }

    fun next(): QuizGame {
        if (finished || currentIndex >= questions.lastIndex) return this
        return copy(
            currentIndex = currentIndex + 1,
            answered = false,
        )
    }

    fun restart(): QuizGame = QuizGame(questions = questions)
}
