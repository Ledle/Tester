import org.pet.Question
import org.pet.QuestionManager
import kotlin.test.Test
import kotlin.test.assertContains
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
}