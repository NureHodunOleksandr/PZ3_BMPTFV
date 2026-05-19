package com.example.pz3vmp.logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AdvancedCalculatorTest {
    private final AdvancedCalculator calculator = new AdvancedCalculator();

    @Test
    public void supportsSixOperations() {
        assertSuccess(7.0, calculator.calculate(3.0, 4.0, AdvancedOperation.ADD));
        assertSuccess(-1.0, calculator.calculate(3.0, 4.0, AdvancedOperation.SUBTRACT));
        assertSuccess(12.0, calculator.calculate(3.0, 4.0, AdvancedOperation.MULTIPLY));
        assertSuccess(2.5, calculator.calculate(10.0, 4.0, AdvancedOperation.DIVIDE));
        assertSuccess(81.0, calculator.calculate(3.0, 4.0, AdvancedOperation.POWER));
        assertSuccess(2.0, calculator.calculate(14.0, 4.0, AdvancedOperation.MODULO));
    }

    @Test
    public void returnsErrorForDivisionByZero() {
        CalculationOutcome result = calculator.calculate(10.0, 0.0, AdvancedOperation.DIVIDE);

        assertTrue(result instanceof CalculationOutcome.Error);
    }

    @Test
    public void returnsErrorForModuloByZero() {
        CalculationOutcome result = calculator.calculate(10.0, 0.0, AdvancedOperation.MODULO);

        assertTrue(result instanceof CalculationOutcome.Error);
    }

    private void assertSuccess(double expected, CalculationOutcome result) {
        assertTrue(result instanceof CalculationOutcome.Success);
        assertEquals(expected, ((CalculationOutcome.Success) result).getValue(), 0.0001);
    }
}
