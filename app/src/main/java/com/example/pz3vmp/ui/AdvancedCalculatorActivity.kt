package com.example.pz3vmp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import com.example.pz3vmp.R
import com.example.pz3vmp.data.FileHistoryRepository
import com.example.pz3vmp.data.HistoryRepository
import com.example.pz3vmp.logic.AdvancedCalculator
import com.example.pz3vmp.logic.AdvancedOperation
import com.example.pz3vmp.logic.CalculationOutcome
import com.example.pz3vmp.logic.HistoryFormatter
import java.math.BigDecimal

class AdvancedCalculatorActivity : Activity() {
    private val calculator = AdvancedCalculator()
    private val formatter = HistoryFormatter()
    private lateinit var historyRepository: HistoryRepository

    private lateinit var firstInput: EditText
    private lateinit var secondInput: EditText
    private lateinit var operationSpinner: Spinner
    private lateinit var resultText: TextView
    private lateinit var historyText: TextView

    private val operations = AdvancedOperation.values()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_advanced_calculator)

        historyRepository = FileHistoryRepository(this)
        firstInput = findViewById(R.id.advancedFirstNumberInput)
        secondInput = findViewById(R.id.advancedSecondNumberInput)
        operationSpinner = findViewById(R.id.advancedOperationSpinner)
        resultText = findViewById(R.id.advancedResultText)
        historyText = findViewById(R.id.historyText)

        setupSpinner()
        refreshHistory()

        findViewById<Button>(R.id.calculateAdvancedButton).setOnClickListener {
            calculateAndSave()
        }
        findViewById<Button>(R.id.clearHistoryButton).setOnClickListener {
            historyRepository.clear()
            refreshHistory()
            showResult("Історію очищено")
        }
        findViewById<Button>(R.id.backButton).setOnClickListener {
            finish()
        }
    }

    private fun setupSpinner() {
        val labels = operations.map { "${it.displayName} (${it.symbol})" }
        operationSpinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            labels,
        )
    }

    private fun calculateAndSave() {
        val first = firstInput.readDoubleOrShowError("Введіть перше число") ?: return
        val second = secondInput.readDoubleOrShowError("Введіть друге число") ?: return
        val operation = operations[operationSpinner.selectedItemPosition]
        val outcome = calculator.calculate(first, second, operation)
        val historyEntry = formatter.format(first, second, operation, outcome)

        historyRepository.append(historyEntry)
        refreshHistory()

        when (outcome) {
            is CalculationOutcome.Success -> showResult("Результат: ${formatNumber(outcome.value)}")
            is CalculationOutcome.Error -> showError(outcome.message)
        }
    }

    private fun refreshHistory() {
        val entries = historyRepository.readAll()
        historyText.text = if (entries.isEmpty()) {
            "Історія порожня"
        } else {
            entries.joinToString(separator = "\n")
        }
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

    private fun showResult(message: String) {
        resultText.setTextColor(getColor(R.color.text_primary))
        resultText.text = message
    }

    private fun showError(message: String) {
        resultText.setTextColor(getColor(R.color.error))
        resultText.text = "Помилка: $message"
    }

    private fun formatNumber(value: Double): String {
        if (!value.isFinite()) {
            return value.toString()
        }
        return BigDecimal.valueOf(value).stripTrailingZeros().toPlainString()
    }
}
