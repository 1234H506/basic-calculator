package com.calculator;

public class Calculator {
    public double add(double num1, double num2) {
        return num1 + num2;
    }

    public double subtract(double num1, double num2) {
        return num1 - num2;
    }

    public double multiply(double num1, double num2) {
        return num1 * num2;
    }

    public double divide(double num1, double num2) {
        if (num2 == 0.0) {
            throw new ArithmeticException("division by zero is not allowed.");
        }
        return num1 / num2;
    }

    public double power(double base, double exponent) {
        return Math.pow(base, exponent);
    }

    public double squareRoot(double radicand) {
        if (radicand < 0.0) {
            throw new ArithmeticException("the radicand must not be negative.");
        }
        return Math.sqrt(radicand);
    }
}