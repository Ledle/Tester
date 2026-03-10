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
}