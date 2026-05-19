package com.example.pz3vmp.logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RomanCalculatorTest {
    private final RomanCalculator calculator = new RomanCalculator(new RomanNumeralConverter());

    @Test
    public void supportsFourRomanOperations() {
        assertRoman("VII", 7, calculator.calculate("V", "II", RomanOperation.ADD));
        assertRoman("III", 3, calculator.calculate("V", "II", RomanOperation.SUBTRACT));
        assertRoman("X", 10, calculator.calculate("V", "II", RomanOperation.MULTIPLY));
        assertRoman("II", 2, calculator.calculate("X", "V", RomanOperation.DIVIDE));
    }

    @Test
    public void returnsErrorForInvalidRomanInput() {
        RomanCalculationOutcome result = calculator.calculate("IIII", "V", RomanOperation.ADD);

        assertTrue(result instanceof RomanCalculationOutcome.Error);
    }

    @Test
    public void returnsErrorForDivisionByZero() {
        RomanCalculationOutcome result = calculator.calculate("X", "", RomanOperation.DIVIDE);

        assertTrue(result instanceof RomanCalculationOutcome.Error);
    }

    @Test
    public void returnsErrorForImpossibleRomanResult() {
        RomanCalculationOutcome zeroResult = calculator.calculate("V", "V", RomanOperation.SUBTRACT);
        RomanCalculationOutcome negativeResult = calculator.calculate("V", "X", RomanOperation.SUBTRACT);
        RomanCalculationOutcome fractionResult = calculator.calculate("V", "II", RomanOperation.DIVIDE);

        assertTrue(zeroResult instanceof RomanCalculationOutcome.Error);
        assertTrue(negativeResult instanceof RomanCalculationOutcome.Error);
        assertTrue(fractionResult instanceof RomanCalculationOutcome.Error);
    }

    private void assertRoman(String expectedRoman, int expectedArabic, RomanCalculationOutcome result) {
        assertTrue(result instanceof RomanCalculationOutcome.Success);
        RomanCalculationOutcome.Success success = (RomanCalculationOutcome.Success) result;
        assertEquals(expectedRoman, success.getRoman());
        assertEquals(expectedArabic, success.getArabic());
    }
}
