package com.example.pz3vmp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.example.pz3vmp.R
import com.example.pz3vmp.logic.DifferenceCalculator
import java.math.BigDecimal

class DifferenceCalculatorActivity : Activity() {
    private val calculator = DifferenceCalculator()

    private lateinit var firstInput: EditText
    private lateinit var secondInput: EditText
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_difference_calculator)

        firstInput = findViewById(R.id.firstNumberInput)
        secondInput = findViewById(R.id.secondNumberInput)
        resultText = findViewById(R.id.differenceResultText)

        findViewById<Button>(R.id.calculateDifferenceButton).setOnClickListener {
            calculateDifference()
        }
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    private fun calculateDifference() {
        val first = firstInput.readDoubleOrShowError("Введіть перше число") ?: return
        val second = secondInput.readDoubleOrShowError("Введіть друге число") ?: return
        val result = calculator.calculate(first, second)

        resultText.setTextColor(getColor(R.color.text_primary))
        resultText.text = "Різниця: ${formatNumber(result)}"
    }

    private fun EditText.readDoubleOrShowError(emptyMessage: String): Double? {
        val raw = text.toString().trim().replace(',', '.')
        if (raw.isEmpty()) {
            error = emptyMessage
            showError(emptyMessage)
            return null
        }

        val value = raw.toDoubleOrNull()
        if (value == null) {
            val message = "Некоректне число"
            error = message
            showError(message)
            return null
        }
        error = null
        return value
    }

    private fun showError(message: String) {
        resultText.setTextColor(getColor(R.color.error))
        resultText.text = "Помилка: $message"
    }

    private fun formatNumber(value: Double): String {
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }
}
