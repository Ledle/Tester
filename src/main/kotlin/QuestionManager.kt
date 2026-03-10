package org.pet

class QuestionManager {
    val questions= ArrayList<Question>()
    val player1Score=0
    val player2Score=0
    fun addQuestion(question: Question) = questions.add(question)
}