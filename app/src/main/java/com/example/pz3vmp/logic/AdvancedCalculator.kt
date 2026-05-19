package com.example.pz3vmp.logic

import kotlin.math.pow

enum class AdvancedOperation(
    val displayName: String,
    val symbol: String,
) {
    ADD("Додавання", "+"),
    SUBTRACT("Віднімання", "-"),
    MULTIPLY("Множення", "*"),
    DIVIDE("Ділення", "/"),
    POWER("Степінь", "^"),
    MODULO("Остача", "%"),
}

sealed class CalculationOutcome {
    data class Success(val value: Double) : CalculationOutcome()
    data class Error(val message: String) : CalculationOutcome()
}

class AdvancedCalculator {
    fun calculate(first: Double, second: Double, operation: AdvancedOperation): CalculationOutcome {
        if (operation == AdvancedOperation.DIVIDE && second == 0.0) {
            return CalculationOutcome.Error("Ділення на нуль неможливе")
        }
        if (operation == AdvancedOperation.MODULO && second == 0.0) {
            return CalculationOutcome.Error("Остача від ділення на нуль неможлива")
        }

        val value = when (operation) {
            AdvancedOperation.ADD -> first + second
            AdvancedOperation.SUBTRACT -> first - second
            AdvancedOperation.MULTIPLY -> first * second
            AdvancedOperation.DIVIDE -> first / second
            AdvancedOperation.POWER -> first.pow(second)
            AdvancedOperation.MODULO -> first % second
        }
        return CalculationOutcome.Success(value)
    }
}
