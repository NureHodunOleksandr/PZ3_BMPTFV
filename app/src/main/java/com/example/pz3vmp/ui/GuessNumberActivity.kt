package com.example.pz3vmp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.pz3vmp.R
import com.example.pz3vmp.logic.GuessFeedback
import com.example.pz3vmp.logic.GuessNumberGame

class GuessNumberActivity : Activity() {
    private val game = GuessNumberGame(range = 1..100)

    private lateinit var guessInput: EditText
    private lateinit var feedbackText: TextView
    private lateinit var attemptsText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guess_number)

        guessInput = findViewById(R.id.guessInput)
        feedbackText = findViewById(R.id.guessFeedbackText)
        attemptsText = findViewById(R.id.attemptsText)

        findViewById<Button>(R.id.checkGuessButton).setOnClickListener {
            checkGuess()
        }
        findViewById<Button>(R.id.resetGameButton).setOnClickListener {
            resetGame()
        }
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    private fun checkGuess() {
        val raw = guessInput.text.toString().trim()
        if (raw.isEmpty()) {
            guessInput.error = "Введіть число"
            showError("Введіть число від 1 до 100")
            return
        }

        val guess = raw.toIntOrNull()
        if (guess == null || guess !in 1..100) {
            guessInput.error = "Потрібне ціле число 1..100"
            showError("Потрібне ціле число від 1 до 100")
            return
        }

        guessInput.error = null
        val result = game.guess(guess)
        feedbackText.setTextColor(getColor(R.color.text_primary))
        feedbackText.text = when (result.feedback) {
            GuessFeedback.TOO_SMALL -> "Загадане число більше"
            GuessFeedback.TOO_LARGE -> "Загадане число менше"
            GuessFeedback.CORRECT -> "Правильно! Ви вгадали число."
        }
        attemptsText.text = "Спроб: ${result.attempts}"
    }

    private fun resetGame() {
        game.reset()
        guessInput.text.clear()
        feedbackText.setTextColor(getColor(R.color.text_primary))
        feedbackText.text = "Нова гра почалася"
        attemptsText.text = "Спроб: 0"
    }

    private fun showError(message: String) {
        feedbackText.setTextColor(getColor(R.color.error))
        feedbackText.text = "Помилка: $message"
    }
}
