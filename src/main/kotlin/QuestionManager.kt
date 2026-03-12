package org.pet

class QuestionManager {
    val questions= ArrayList<Question>()
    var player1Score=0
    var player2Score=0
    var currentPlayer = Player.One
    private var isEnd = false
    private var isGameStarted = false
    val isGameEnd: Boolean
        get() = isEnd
    private lateinit var questionIt: Iterator<Question>
    private lateinit var currentQuestion: Question
    fun addQuestion(question: Question) = questions.add(question)
    enum class Player{
        One,
        Two
    }
    fun answer(player: Player, question: Question, answer: String) {
        if(answer==question.answer){
            isEnd=true
            setScore(player,getScore(player)+1)
            if(isGameStarted && questionIt.hasNext()) isEnd=false
        }
        currentPlayer = anotherPlayer(currentPlayer)
    }
    private fun anotherPlayer(player: Player) = if(player== Player.One) Player.Two else Player.One
    private fun getScore(player: Player): Int {
        if (player == Player.One) return player1Score
        else return player2Score
    }
    private fun setScore(player: Player, value: Int) {
        if (player == Player.One) player1Score=value
        else player2Score = value
    }
    fun startTesting(){questionIt = questions.iterator(); isGameStarted=true}
    fun getQuestion(): Question {
        if (questionIt.hasNext()) {
            currentQuestion = questionIt.next()
        }
        return currentQuestion
    }
}