package model;

public class Calculator {

    public static double calculate(double first, double second, String operator) {

        switch (operator) {
            case "+":
                return first + second;

            case "-":
                return first - second;

            case "*":
                return first * second;

            case "/":
                if (second == 0) {
                    throw new ArithmeticException("Cannot divide by zero");
                }
                return first / second;

            default:
                throw new IllegalArgumentException("Invalid operator");
        }
    }
}