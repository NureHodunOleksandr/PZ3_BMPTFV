package com.example.pz3vmp.logic

import java.math.BigDecimal

class HistoryFormatter {
    fun format(
        first: Double,
        second: Double,
        operation: AdvancedOperation,
        outcome: CalculationOutcome,
    ): String {
        val expression = "${formatNumber(first)} ${operation.symbol} ${formatNumber(second)}"
        return when (outcome) {
            is CalculationOutcome.Success -> "$expression = ${formatNumber(outcome.value)}"
            is CalculationOutcome.Error -> "$expression = Помилка: ${outcome.message}"
        }
    }

    private fun formatNumber(value: Double): String {
        if (!value.isFinite()) {
            return value.toString()
        }
        return BigDecimal.valueOf(value)
            .stripTrailingZeros()
            .toPlainString()
    }
}
