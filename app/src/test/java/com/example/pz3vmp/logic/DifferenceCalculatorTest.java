package com.example.pz3vmp.logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class DifferenceCalculatorTest {
    @Test
    public void calculatesDifferenceBetweenTwoNumbers() {
        DifferenceCalculator calculator = new DifferenceCalculator();

        double result = calculator.calculate(12.5, 4.0);

        assertEquals(8.5, result, 0.0001);
    }

    @Test
    public void supportsNegativeResult() {
        DifferenceCalculator calculator = new DifferenceCalculator();

        double result = calculator.calculate(3.0, 9.0);

        assertEquals(-6.0, result, 0.0001);
    }
}
