package org.pet

class QuestionManager {
    val questions= ArrayList<Question>()
    var player1Score=0
    var player2Score=0
    var f = false
    private lateinit var questionIt: Iterator<Question>
    private lateinit var currentQuestion: Question
    fun addQuestion(question: Question) = questions.add(question)
    enum class Player{
        One,
        Two
    }
    fun answer(player: Player, question: Question, answer: String) {
        if(answer=="print(\"hello world\"") player1Score=1
    }
    fun startTesting(){questionIt = questions.iterator()}
    fun getQuestion(): Question {
        if (questionIt.hasNext())
            currentQuestion=questionIt.next()
        return currentQuestion
    }
}