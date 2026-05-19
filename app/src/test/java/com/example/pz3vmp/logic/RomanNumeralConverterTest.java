package com.example.pz3vmp.logic;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class RomanNumeralConverterTest {
    private final RomanNumeralConverter converter = new RomanNumeralConverter();

    @Test
    public void convertsRomanToArabic() {
        assertEquals(1, converter.toArabic("I"));
        assertEquals(4, converter.toArabic("IV"));
        assertEquals(944, converter.toArabic("CMXLIV"));
        assertEquals(2024, converter.toArabic("MMXXIV"));
    }

    @Test
    public void convertsArabicToRoman() {
        assertEquals("I", converter.toRoman(1));
        assertEquals("XLII", converter.toRoman(42));
        assertEquals("CMXLIV", converter.toRoman(944));
        assertEquals("MMMCMXCIX", converter.toRoman(3999));
    }

    @Test
    public void rejectsInvalidRomanInput() {
        assertThrows(IllegalArgumentException.class, () -> converter.toArabic("IIII"));
        assertThrows(IllegalArgumentException.class, () -> converter.toArabic("VX"));
    }

    @Test
    public void rejectsImpossibleArabicValue() {
        assertThrows(IllegalArgumentException.class, () -> converter.toRoman(0));
        assertThrows(IllegalArgumentException.class, () -> converter.toRoman(4000));
    }
}
