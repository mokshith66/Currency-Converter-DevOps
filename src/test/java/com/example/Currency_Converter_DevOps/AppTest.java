##This is a test file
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
}