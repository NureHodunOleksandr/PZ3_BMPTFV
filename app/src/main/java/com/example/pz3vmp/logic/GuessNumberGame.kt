package com.example.pz3vmp.logic

import kotlin.random.Random

fun interface SecretNumberGenerator {
    fun generate(range: IntRange): Int
}

class RandomSecretNumberGenerator : SecretNumberGenerator {
    override fun generate(range: IntRange): Int = Random.nextInt(range.first, range.last + 1)
}

enum class GuessFeedback {
    TOO_SMALL,
    TOO_LARGE,
    CORRECT,
}

data class GuessResult(
    val feedback: GuessFeedback,
    val attempts: Int,
    val isFinished: Boolean,
)

class GuessNumberGame(
    private val range: IntRange = 1..100,
    private val generator: SecretNumberGenerator = RandomSecretNumberGenerator(),
) {
    private var secretNumber: Int = generator.generate(range)

    var attempts: Int = 0
        private set

    var isFinished: Boolean = false
        private set

    fun guess(value: Int): GuessResult {
        if (isFinished) {
            return GuessResult(GuessFeedback.CORRECT, attempts, true)
        }

        attempts += 1
        val feedback = when {
            value < secretNumber -> GuessFeedback.TOO_SMALL
            value > secretNumber -> GuessFeedback.TOO_LARGE
            else -> {
                isFinished = true
                GuessFeedback.CORRECT
            }
        }
        return GuessResult(feedback, attempts, isFinished)
    }

    fun reset() {
        secretNumber = generator.generate(range)
        attempts = 0
        isFinished = false
    }
}
