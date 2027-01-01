package com.calculator;
import java.util.ArrayList;

public class Calculator {

    private ArrayList<String> history = new ArrayList<>();

    public ArrayList<String> getHistory() {
        return history;
    }

    private String formatNumber(double number) {
        if (number == (long) number) {
            return String.valueOf((long) number);
        } else {
            return String.valueOf(number);
        }
    }

    public void clearHistory() {
        history.clear();
    }

    public double add(double num1, double num2) {
        double result = num1 + num2;
        history.add(formatNumber(num1)+" + "+formatNumber(num2)+" = "+formatNumber(result));
        return result;
    }

    public double subtract(double num1, double num2) {
        double result = num1 - num2;
        history.add(formatNumber(num1)+" - "+formatNumber(num2)+" = "+formatNumber(result));
        return result;
    }

    public double multiply(double num1, double num2) {
        double result = num1 * num2;
        history.add(formatNumber(num1)+" * "+formatNumber(num2)+" = "+formatNumber(result));
        return result;
    }

    public double divide(double num1, double num2) {
        if (num2 == 0.0) {
            throw new ArithmeticException("division by zero is not allowed.");
        }
        double result = num1 / num2;
        history.add(formatNumber(num1)+" / "+formatNumber(num2)+" = "+formatNumber(result));
        return result;
    }
}