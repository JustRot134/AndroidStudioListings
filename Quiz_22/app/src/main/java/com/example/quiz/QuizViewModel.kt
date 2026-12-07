package com.example.quiz

import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {

    private val questions = listOf(
        Question("Какой язык мы изучаем на этом курсе?", listOf("Java", "Kotlin", "Python", "C++"), 1),
        Question("В каком файле описывают внешний вид экрана?", listOf("Kotlin-файл", "Gradle", "XML-макет", "Манифест"), 2),
        Question("Что выведет 7 / 2 в Kotlin?", listOf("3.5", "3", "4", "Ошибка"), 1),
        Question("Как выглядит логическое или?", listOf("!=", "&&", "?:", "||"), 3),
        Question("Какой шаблон мы используем при создании проекта?", listOf("Empty Activity", "Basic Views Activity", "Empty Views Activity", "Navigation UI Activity"), 2),
        Question("Что делает .toList()", listOf("Копирует все элементы в новый список", "Выделяет все элементы из списка", "Создаёт новый список", "Удаляет элемент из списка"), 0),
        Question("Какой элемент показывает длинные списки?", listOf("ScrollView", "Spinner", "RecyclerView", "TextView"), 2),
        Question("Что делает finish()?", listOf("Закрывает экран", "Удаляет приложение", "Сохраняет данные", "Перезапускает экран"), 0)
    )

    var shuffledQuestion = questions.shuffled()

    var currentIndex = 0
        private set
    var score = 0
        private set
    var answered = false
        private set
    var lastAnswerCorrect = false
        private set

    val totalQuestions: Int
        get() = questions.size

    val isFinished: Boolean
        get() = currentIndex >= questions.size

    fun currentQuestion(): Question = shuffledQuestion[currentIndex]

    fun answer(index: Int) {
        if (answered) return
        answered = true
        lastAnswerCorrect = index == currentQuestion().correctIndex
        if (lastAnswerCorrect) score++
    }

    fun next() {
        currentIndex++
        answered = false
    }

    fun restart() {
        shuffledQuestion = questions.shuffled()
        currentIndex = 0
        score = 0
        answered = false
    }
}
