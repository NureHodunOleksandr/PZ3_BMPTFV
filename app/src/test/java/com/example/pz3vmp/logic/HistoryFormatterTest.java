package com.example.pz3vmp.logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class HistoryFormatterTest {
    private final HistoryFormatter formatter = new HistoryFormatter();

    @Test
    public void formatsSuccessfulHistoryEntry() {
        String entry = formatter.format(
                8.0,
                2.0,
                AdvancedOperation.DIVIDE,
                new CalculationOutcome.Success(4.0)
        );

        assertEquals("8 / 2 = 4", entry);
    }

    @Test
    public void formatsFailedHistoryEntry() {
        String entry = formatter.format(
                8.0,
                0.0,
                AdvancedOperation.DIVIDE,
                new CalculationOutcome.Error("Ділення на нуль неможливе")
        );

        assertEquals("8 / 0 = Помилка: Ділення на нуль неможливе", entry);
    }
}
