import org.pet.Question
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertNotNull

class QuestionTest {
    @Test
    fun createQuestion(){
        val question = Question("print(hello world)", "print(\"hello world\"")
        assertNotNull(question)
    }
    @Test
    fun addVariants(){
        val question = Question("print(hello world)", "print(\"hello world\"")
        question.addFalseAnswer("printf(hello world)")
        val variants = question.variants
        assertContains(variants,"print(\"hello world\"")
        assertContains(variants,"printf(hello world)")
    }

}