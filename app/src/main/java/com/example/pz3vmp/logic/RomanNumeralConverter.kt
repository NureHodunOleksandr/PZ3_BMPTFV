package com.example.pz3vmp.logic

class RomanNumeralConverter {
    private val romanValues = mapOf(
        'I' to 1,
        'V' to 5,
        'X' to 10,
        'L' to 50,
        'C' to 100,
        'D' to 500,
        'M' to 1000,
    )

    private val romanTable = listOf(
        1000 to "M",
        900 to "CM",
        500 to "D",
        400 to "CD",
        100 to "C",
        90 to "XC",
        50 to "L",
        40 to "XL",
        10 to "X",
        9 to "IX",
        5 to "V",
        4 to "IV",
        1 to "I",
    )

    fun toArabic(input: String): Int {
        val roman = input.trim().uppercase()
        require(roman.isNotEmpty()) { "Римське число не може бути порожнім" }
        require(roman.all { it in romanValues }) { "Некоректне римське число" }

        var index = 0
        var sum = 0
        while (index < roman.length) {
            val current = romanValues.getValue(roman[index])
            val next = romanValues[roman.getOrNull(index + 1)] ?: 0
            if (current < next) {
                sum += next - current
                index += 2
            } else {
                sum += current
                index += 1
            }
        }

        require(sum in 1..3999 && toRoman(sum) == roman) { "Некоректне римське число" }
        return sum
    }

    fun toRoman(number: Int): String {
        require(number in 1..3999) {
            "Результат має бути в межах від 1 до 3999"
        }

        var remaining = number
        val builder = StringBuilder()
        for ((value, symbol) in romanTable) {
            while (remaining >= value) {
                builder.append(symbol)
                remaining -= value
            }
        }
        return builder.toString()
    }
}
