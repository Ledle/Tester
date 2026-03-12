package org.pet

fun main() {

    val manager = QuestionManager()

    val q1 = Question(
        "print(hello world)",
        "print(\"hello world\")"
    )
    q1.addFalseAnswer("printf(hello world)")
    q1.addFalseAnswer("echo hello world")

    val q2 = Question(
        "while i < 5:\nprint(i)",
        "while i < 5:\nprint(i)\ni += 1"
    )
    q2.addFalseAnswer("while i < 5 print(i)")
    q2.addFalseAnswer("while(i < 5) { print(i) }")

    manager.addQuestion(q1)
    manager.addQuestion(q2)

    manager.startTesting()

    var currentPlayer = QuestionManager.Player.One

    println("=== Bug Testing Game ===")

    while (!manager.isGameEnd) {

        val question = manager.getQuestion()

        println("\nНайдите исправленный код:")
        println("--------------------------------")
        println(question.text)
        println("--------------------------------")

        println("Варианты:")

        question.variants.forEachIndexed { index, variant ->
            println("${index + 1}. $variant")
        }

        println("\nХод игрока: $currentPlayer")
        print("Введите номер ответа: ")

        val input = readLine()?.toIntOrNull()

        if (input == null || input !in 1..question.variants.size) {
            println("Неверный ввод")
            continue
        }

        val answer = question.variants[input - 1]

        manager.answer(currentPlayer, question, answer)

        println("\nТекущий счёт:")
        println("Player1: ${manager.player1Score}")
        println("Player2: ${manager.player2Score}")

        currentPlayer = manager.currentPlayer
    }

    println("\n=== Игра окончена ===")

    println("Player1: ${manager.player1Score}")
    println("Player2: ${manager.player2Score}")

    when {
        manager.player1Score > manager.player2Score ->
            println("Победил Player1")
        manager.player2Score > manager.player1Score ->
            println("Победил Player2")
        else ->
            println("Ничья")
    }
}