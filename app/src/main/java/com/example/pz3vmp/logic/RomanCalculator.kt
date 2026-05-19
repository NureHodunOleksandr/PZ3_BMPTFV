package com.example.pz3vmp.logic

enum class RomanOperation(
    val displayName: String,
    val symbol: String,
) {
    ADD("Додавання", "+"),
    SUBTRACT("Віднімання", "-"),
    MULTIPLY("Множення", "*"),
    DIVIDE("Ділення", "/"),
}

sealed class RomanCalculationOutcome {
    data class Success(
        val roman: String,
        val arabic: Int,
    ) : RomanCalculationOutcome()

    data class Error(val message: String) : RomanCalculationOutcome()
}

class RomanCalculator(
    private val converter: RomanNumeralConverter = RomanNumeralConverter(),
) {
    fun calculate(firstRoman: String, secondRoman: String, operation: RomanOperation): RomanCalculationOutcome {
        val first = try {
            converter.toArabic(firstRoman)
        } catch (exception: IllegalArgumentException) {
            return RomanCalculationOutcome.Error("Перше число некоректне: ${exception.message}")
        }

        val second = try {
            converter.toArabic(secondRoman)
        } catch (exception: IllegalArgumentException) {
            if (operation == RomanOperation.DIVIDE && secondRoman.trim().isEmpty()) {
                return RomanCalculationOutcome.Error("Ділення на нуль неможливе")
            }
            return RomanCalculationOutcome.Error("Друге число некоректне: ${exception.message}")
        }

        if (operation == RomanOperation.DIVIDE && second == 0) {
            return RomanCalculationOutcome.Error("Ділення на нуль неможливе")
        }

        if (operation == RomanOperation.DIVIDE && first % second != 0) {
            return RomanCalculationOutcome.Error("Результат ділення не є цілим римським числом")
        }

        val arabicResult = when (operation) {
            RomanOperation.ADD -> first + second
            RomanOperation.SUBTRACT -> first - second
            RomanOperation.MULTIPLY -> first * second
            RomanOperation.DIVIDE -> first / second
        }

        return try {
            RomanCalculationOutcome.Success(
                roman = converter.toRoman(arabicResult),
                arabic = arabicResult,
            )
        } catch (exception: IllegalArgumentException) {
            RomanCalculationOutcome.Error("Результат не можна записати римськими цифрами: ${exception.message}")
        }
    }
}
