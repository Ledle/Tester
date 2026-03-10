package org.pet

class QuestionManager {
    val questions= ArrayList<Question>()
    var player1Score=0
    var player2Score=0
    var f = false
    fun addQuestion(question: Question) = questions.add(question)
    enum class Player{
        One,
        Two
    }
    fun answer(player: Player, question: Question, answer: String) {
        if(answer=="print(\"hello world\"") player1Score=1
    }
    fun startTesting(){}
    fun getQuestion() = if (!f) {f=true; questions.get(0)} else questions.get(1)
}