import org.pet.Question
import kotlin.test.Test
import kotlin.test.assertNotNull

class QuestionTest {
    @Test
    fun createQuestion(){
        val question = Question("print(hello world)", "print(\"hello world\"")
        assertNotNull(question)
    }
}