package com.calculator;

import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);
        double num1, num2;
        char operation, response;
        boolean continueCalculating = true;
        Locale portugal = Locale.of("pt", "PT");

        while (continueCalculating) {
            try {
                System.out.println("Enter the first number:");
                num1 = scanner.nextDouble();

                System.out.println("Enter the operation you wish to perform:");
                operation = scanner.next().charAt(0);

                System.out.println("Enter the second number:");
                num2 = scanner.nextDouble();

                switch (operation) {
                    case '+':
                        System.out.printf(portugal, "The total amount was %.2f%n", calculator.add(num1, num2));
                        break;
                    case '-':
                        System.out.printf(portugal, "The value of the subtraction was %.2f%n",
                                calculator.subtract(num1, num2));
                        break;
                    case '/':
                        System.out.printf(portugal, "The value of the division was %.2f%n",
                                calculator.divide(num1, num2));
                        break;
                    case '*':
                        System.out.printf(portugal, "The result of the multiplication was %.2f%n",
                                calculator.multiply(num1, num2));
                        break;
                    default:
                        System.err.println("Error: invalid operation.");
                        break;
                }

                boolean validResponse = false;
                while (!validResponse) {
                    System.out.println("Do you want to continue? (y/n/h/c)");
                    response = scanner.next().charAt(0);

                    if (Character.toLowerCase(response) == 'h') {
                        for (String string : calculator.getHistory()) {
                            System.out.println(string);
                        }
                        validResponse = true;
                    } else if (Character.toLowerCase(response) == 'y') {
                        continueCalculating = true;
                        validResponse = true;
                    } else if (Character.toLowerCase(response) == 'c') {
                        calculator.clearHistory();
                        System.out.println("Notice: History cleared.");
                        validResponse = true;
                    } else if (Character.toLowerCase(response) == 'n') {
                        continueCalculating = false;
                        validResponse = true;
                    } else {
                        System.err.println("Notice: Invalid letter.");
                    }
                }

            } catch (InputMismatchException e) {
                System.err.println("Error: invalid number.");
                scanner.next();
            } catch (ArithmeticException e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }
}