// This is a test file
package com.example.Currency_Converter_DevOps;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void testINRtoUSD() {
        assertEquals(100.0,
            CurrencyConverter.convert(1, 8500), 0.001);
    }

    @Test
    void testUSDtoINR() {
        assertEquals(850.0,
            CurrencyConverter.convert(2, 10), 0.001);
    }

    @Test
    void testINRtoEUR() {
        assertEquals(100.0,
            CurrencyConverter.convert(3, 9500), 0.001);
    }

    @Test
    void testEURtoINR() {
        assertEquals(950.0,
            CurrencyConverter.convert(4, 10), 0.001);
    }

    @Test
    void testINRtoGBP() {
        assertEquals(100.0,
            CurrencyConverter.convert(5, 11000), 0.001);
    }

    @Test
    void testGBPtoINR() {
        assertEquals(1100.0,
            CurrencyConverter.convert(6, 10), 0.001);
    }

    @Test
    void testNegativeAmount() {
        assertThrows(IllegalArgumentException.class,
            () -> CurrencyConverter.convert(1, -100));
    }

    @Test
    void testInvalidChoice() {
        assertThrows(IllegalArgumentException.class,
            () -> CurrencyConverter.convert(9, 100));
    }

    @Test
    void testZeroAmount() {
        assertEquals(0.0,
            CurrencyConverter.convert(1, 0), 0.001);
    }

    @Test
    void testCurrencyName() {
        assertEquals("USD",
            CurrencyConverter.getCurrency(1));
    }

    @Test
    void testNaNAmount() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> CurrencyConverter.convert(1, Double.NaN));
        assertEquals("Invalid amount", exception.getMessage());
    }

    @Test
    void testPositiveInfinityAmount() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> CurrencyConverter.convert(1, Double.POSITIVE_INFINITY));
        assertEquals("Invalid amount", exception.getMessage());
    }

    @Test
    void testNegativeInfinityAmount() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> CurrencyConverter.convert(1, Double.NEGATIVE_INFINITY));
        assertEquals("Invalid amount", exception.getMessage());
    }

    @Test
    void testInvalidCurrencySelection() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> CurrencyConverter.getCurrency(99));
        assertEquals("Invalid conversion choice", exception.getMessage());
    }

    @Test
    void testDecimalAmountConversion() {
        assertEquals(1062.5,
            CurrencyConverter.convert(2, 12.5), 0.001);
    }
}