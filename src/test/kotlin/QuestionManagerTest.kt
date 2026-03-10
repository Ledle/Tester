import org.pet.Question
import org.pet.QuestionManager
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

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

}