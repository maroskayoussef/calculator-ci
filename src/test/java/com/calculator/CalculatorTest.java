package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CalculatorTest {

    private Calculator calc;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }

    @Test
    void addTwoPositiveNumbers() {
        assertEquals(8, calc.add(5, 3));
    }

    @Test
    void addNegativeNumber() {
        assertEquals(-2, calc.add(3, -5));
    }

    @Test
    void subtractNumbers() {
        assertEquals(2, calc.subtract(5, 3));
    }

    @Test
    void multiplyNumbers() {
        assertEquals(15, calc.multiply(5, 3));
    }

    @Test
    void multiplyByZero() {
        assertEquals(0, calc.multiply(7, 0));
    }

    @Test
    void divideNumbers() {
        assertEquals(2.5, calc.divide(5, 2), 0.0001);
    }

    @Test
    void divideByZeroThrowsException() {
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> calc.divide(5, 0));
        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    @Test
    void evenNumber() {
        assertTrue(calc.isEven(4));
    }

    @Test
    void oddNumber() {
        assertFalse(calc.isEven(7));
    }
}
