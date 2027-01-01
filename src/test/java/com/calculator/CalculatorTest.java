package com.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CalculatorTest {

    @Test
    void add_returnsFive_whenAddingTwoAndThree() {
        Calculator calculator = new Calculator();

        double result = calculator.add(2, 3);

        assertEquals(5, result);
    }

    @Test
    void subtract_returnsFive_whenSubtractTenAndFive() {
        Calculator calculator = new Calculator();

        double result = calculator.subtract(10, 5);

        assertEquals(5, result);
    }

    @Test
    void divide_returnsFive_whendivedeTenAndTwo() {
        Calculator calculator = new Calculator();

        double result = calculator.divide(10, 2);

        assertEquals(5, result);
    }

    @Test
    void multiply_returnsTen_whenMultTwoAndFive() {
        Calculator calculator = new Calculator();

        double result = calculator.multiply(2, 5);

        assertEquals(10, result);
    }

    @Test
    void add_returns03_whenAdding02And01() {
        Calculator calculator = new Calculator();

        double result = calculator.add(0.2, 0.1);

        assertEquals(0.3, result, 0.0001);
    }

    @Test
    void divide_throwsArithmeticException_whenDividingByZero() {
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void add_returnEightPointFive_fiveAddThreePointFive() {
        Calculator calculator = new Calculator();

        calculator.add(5, 3.5);

        String txt = calculator.getHistory().get(0);

        assertEquals("5 + 3.5 = 8.5", txt);
    }

    @Test
    void add_returnFive_twoAddThree() {
        Calculator calculator = new Calculator();

        calculator.add(2, 3);

        String txt = calculator.getHistory().get(0);

        assertEquals("2 + 3 = 5", txt);
    }

    @Test
    void subtract_ReturnFive_WhenTenSubtractFive() {
        Calculator calculator = new Calculator();

        calculator.subtract(10, 5);

        String txt = calculator.getHistory().get(0);

        assertEquals("10 - 5 = 5", txt);
    }

    @Test
    void multiply_returnsHundred_whenMultTenAndTen() {
        Calculator calculator = new Calculator();

        calculator.multiply(10, 10);

        String txt = calculator.getHistory().get(0);

        assertEquals("10 * 10 = 100", txt);
    }

    @Test
    void divide_recordsHistory_whenDividingTenByTwo() {
        Calculator calculator = new Calculator();

        calculator.divide(10, 2);

        String txt = calculator.getHistory().get(0);

        assertEquals("10 / 2 = 5", txt);
    }

    @Test
    void divide_doesNotRecordHistory_whenDividingByZero() {
        Calculator calculator = new Calculator();

        assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));

        assertEquals(0, calculator.getHistory().size());
    }

    @Test
    void clearHistory_emptiesHistory_afterOperation() {
        Calculator calculator = new Calculator();

        calculator.add(5, 2);

        calculator.clearHistory();

        assertEquals(0, calculator.getHistory().size());
    }
}