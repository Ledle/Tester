import org.pet.Question
import org.pet.QuestionManager
import org.pet.QuestionManager.Player
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class QuestionManagerTest {
    @Test
    fun getQuestionManager(){
        val questionManager = QuestionManager()
        assertNotNull(questionManager)
    }
    @Test
    fun addQuestion(){
        val questionManager = QuestionManager()
        val question = Question("print(hello world)", "print(\"hello world\"")
        questionManager.addQuestion(question)
        assertContains(questionManager.questions, question)
    }
    @Test
    fun getPlayerScore(){
        val questionManager = QuestionManager()
        assertEquals(questionManager.player1Score,0)
        assertEquals(questionManager.player2Score, 0)
    }

    @Test
    fun answerQuestion(){
        val questionManager = QuestionManager()
        val question = Question("print(hello world)", "print(\"hello world\"")
        questionManager.addQuestion(question)
        questionManager.answer(QuestionManager.Player.One, question, "print(\"hello world\"")
        assertEquals(1,questionManager.player1Score)
    }
    @Test
    fun wrongAnswer(){
        val questionManager = QuestionManager()
        val question = Question("print(hello world)", "print(\"hello world\"")
        questionManager.addQuestion(question)
        questionManager.answer(QuestionManager.Player.One, question, ".")
        assertEquals(0,questionManager.player1Score)
    }
    @Test
    fun startTesting(){
        val questionManager = QuestionManager()
        val question = Question("print(hello world)", "print(\"hello world\"")
        val question2 = Question("while i<5:\nprint(i)", "while i<5:\nprint(i)\ni+=1")
        questionManager.addQuestion(question)
        questionManager.addQuestion(question2)
        questionManager.startTesting()
        val current = questionManager.getQuestion()
        questionManager.answer(Player.One,current,"print(\"hello world\"")
        val current2 = questionManager.getQuestion()
        assertEquals(question,current)
        assertEquals(question2,current2)
    }
    @Test
    fun questionEndTest(){
        val qm = QuestionManager()

        val q1 = Question("a","b")
        qm.addQuestion(q1)

        qm.startTesting()

        val current = qm.getQuestion()
        qm.answer(Player.One,current,"b")

        assertEquals(current,qm.getQuestion())
    }
    @Test
    fun playerTwoGetsScore(){
        val qm = QuestionManager()

        val q = Question("a","b")
        qm.addQuestion(q)

        qm.startTesting()

        qm.answer(Player.Two,q,"b")

        assertEquals(1,qm.player2Score)
    }
    @Test
    fun playersTakeTurns(){
        val qm = QuestionManager()

        val q1 = Question("a","b")
        val q2 = Question("c","d")

        qm.addQuestion(q1)
        qm.addQuestion(q2)

        qm.startTesting()

        assertEquals(Player.One, qm.currentPlayer)

        qm.answer(Player.One,q1,"b")

        assertEquals(Player.Two, qm.currentPlayer)
    }
    @Test
    fun gameEndTest(){
        val qm = QuestionManager()

        val q1 = Question("a","b")
        qm.addQuestion(q1)

        qm.startTesting()
        assertFalse(qm.isGameEnd)
        val current = qm.getQuestion()
        qm.answer(Player.One,current,"b")

        assertTrue(qm.isGameEnd)
    }
}