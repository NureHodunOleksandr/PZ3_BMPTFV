package com.example.pz3vmp.ui

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import com.example.pz3vmp.R
import com.example.pz3vmp.logic.RomanCalculationOutcome
import com.example.pz3vmp.logic.RomanCalculator
import com.example.pz3vmp.logic.RomanOperation

class RomanCalculatorActivity : Activity() {
    private val calculator = RomanCalculator()
    private val operations = RomanOperation.values()

    private lateinit var firstInput: EditText
    private lateinit var secondInput: EditText
    private lateinit var operationSpinner: Spinner
    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_roman_calculator)

        firstInput = findViewById(R.id.romanFirstInput)
        secondInput = findViewById(R.id.romanSecondInput)
        operationSpinner = findViewById(R.id.romanOperationSpinner)
        resultText = findViewById(R.id.romanResultText)

        setupSpinner()

        findViewById<Button>(R.id.calculateRomanButton).setOnClickListener {
            calculateRoman()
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

    private fun calculateRoman() {
        val first = firstInput.text.toString().trim()
        val second = secondInput.text.toString().trim()
        if (first.isEmpty()) {
            firstInput.error = "Введіть перше римське число"
            showError("Введіть перше римське число")
            return
        }
        if (second.isEmpty()) {
            secondInput.error = "Введіть друге римське число"
            showError("Введіть друге римське число")
            return
        }

        firstInput.error = null
        secondInput.error = null
        val operation = operations[operationSpinner.selectedItemPosition]
        when (val outcome = calculator.calculate(first, second, operation)) {
            is RomanCalculationOutcome.Success -> showResult(
                "Результат: ${outcome.roman}\nАрабське значення: ${outcome.arabic}",
            )
            is RomanCalculationOutcome.Error -> showError(outcome.message)
        }
    }

    private fun showResult(message: String) {
        resultText.setTextColor(getColor(R.color.text_primary))
        resultText.text = message
    }

    private fun showError(message: String) {
        resultText.setTextColor(getColor(R.color.error))
        resultText.text = "Помилка: $message"
    }
}
