package com.projects.Calculator.Service;

import org.springframework.stereotype.Service;

@Service
public class CalculatorService {

    public String calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            return "Error: Empty input.";
        }

        expression = expression.replaceAll("\\s+", ""); // remove all spaces

        int opIndex = findOperatorIndex(expression);
        if (opIndex == -1) {
            return "Error: No valid operator found.";
        }

        String num1Str = expression.substring(0, opIndex);
        String num2Str = expression.substring(opIndex + 1);
        char operator = expression.charAt(opIndex);

        try {
            double num1 = Double.parseDouble(num1Str);
            double num2 = Double.parseDouble(num2Str);

            if (num1 == 0.0) {
                return "Bye, now.";
            }

            double result;
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) return "Error: Division by zero.";
                    result = num1 / num2;
                    break;
                case '^':
                    result = 1;
                    for (int i = 0; i < (int) num2; i++) {
                        result *= num1;
                    }
                    break;
                default:
                    return "Error: Unsupported operator.";
            }

            return String.valueOf(result);

        } catch (NumberFormatException e) {
            return "Error: Invalid number.";
        }
    }

    private int findOperatorIndex(String expr) {
        char[] ops = {'+', '-', '*', '/', '^'};
        for (int i = 0; i < expr.length(); i++) {
            for (char op : ops) {
                if (expr.charAt(i) == op) {
                    return i;
                }
            }
        }
        return -1;
    }
}
