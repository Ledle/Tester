import org.pet.Question
import org.pet.QuestionManager
import kotlin.test.Test
import kotlin.test.assertNotNull

class QuestionManagerTest {
    @Test
    fun getQuestionManager(){
        val questionManager = QuestionManager()
        assertNotNull(questionManager)
    }
}