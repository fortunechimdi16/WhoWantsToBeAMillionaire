package com.fortune.whowantstobeamillionaire.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fortune.whowantstobeamillionaire.data.Question
import com.fortune.whowantstobeamillionaire.data.QuestionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val repository: QuestionRepository
) : ViewModel() {

    private val _questions = MutableStateFlow<List<Question>>(emptyList())
    val questions: StateFlow<List<Question>> = _questions

    private val _currentIndex = MutableStateFlow(0)
    val currentIndex: StateFlow<Int> = _currentIndex

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score

    private val _gameFinished = MutableStateFlow(false)
    val gameFinished: StateFlow<Boolean> = _gameFinished

    private val _currentEarnings = MutableStateFlow(0)
    val currentEarnings: StateFlow<Int> = _currentEarnings

    var selectedAnswer = ""
    var lastAnswerCorrect = false
        private set

    init {
        loadQuestions()
    }

    private fun loadQuestions() {
        viewModelScope.launch {
            _questions.value = repository.getQuestions()
        }
    }

    fun checkAnswer(selectedAnswer: String) {
        this.selectedAnswer = selectedAnswer
        val correct = questions.value[currentIndex.value].answer == selectedAnswer
        lastAnswerCorrect = correct
        if (correct) {
            _score.value += 1
            _currentEarnings.value += 500
        } else {
            _gameFinished.value = true
        }
    }

    fun goToNextQuestion() {
        if (_currentIndex.value < questions.value.lastIndex) {
            _currentIndex.value += 1
        } else {
            _gameFinished.value = true
        }
    }

    fun resetGame() {
        _currentIndex.value = 0
        _score.value = 0
        _currentEarnings.value = 0
        selectedAnswer = ""
        lastAnswerCorrect = false
        _gameFinished.value = false
    }

    fun restartGame() {
        resetGame()
    }
}
