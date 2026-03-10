package org.pet

class Question(val text: String, val answer: String){
    val variants = ArrayList<String>()
    init{
        variants.add(answer)
    }
    fun addFalseAnswer(answer: String){
        variants.add(answer)
    }
}