package com.example.geoquiz

/**
 * Вопрос теста GeoQuiz с правильным ответом «Правда / Ложь».
 */
data class QuizQuestion(
    val text: String,
    val correctAnswer: Boolean,
)

/**
 * Список вопросов из задания к лабораторной работе.
 */
object QuizQuestions {
    val all: List<QuizQuestion> = listOf(
        QuizQuestion(
            text = "Canberra is the capital of Australia.",
            correctAnswer = true,
        ),
        QuizQuestion(
            text = "The Pacific Ocean is larger than the Atlantic Ocean.",
            correctAnswer = true,
        ),
        QuizQuestion(
            text = "The Suez Canal connects the Red Sea and the Indian Ocean.",
            correctAnswer = false,
        ),
        QuizQuestion(
            text = "The source of the Nile River is in Egypt.",
            correctAnswer = false,
        ),
        QuizQuestion(
            text = "The Amazon River is the longest river in the Americas.",
            correctAnswer = true,
        ),
        QuizQuestion(
            text = "Lake Baikal is the world's oldest and deepest freshwater lake.",
            correctAnswer = true,
        ),
    )
}
