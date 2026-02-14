package MyCalculatorProject;

public class Calculator {
    private double operand_1;
    private double operand_2;
    private String operator;
    private boolean isCaculatorOn;

    public Calculator() {
        isCaculatorOn = false;
        operand_1 = 0;
        operand_2 = 0;
        operator = "";
    }

    public void setOperand1(double value) {

        operand_1 = value;
    }

    public void setOperand2(double value) {

        operand_2 = value;
    }

    public void setOperator(String op) {

        operator = op;
    }

    public double calculate() {
        double result = 0;

        switch (operator) {
            case "+":
                result = operand_1 + operand_2;
                break;
            case "-":
                result = operand_1 - operand_2;
                break;
            case "*":
                result = operand_1 * operand_2;
                break;
            case "/":
                if (operand_2 != 0) {
                    result = operand_1 / operand_2;
                }
                else {
                    result = Double.POSITIVE_INFINITY;
                }

                break;

        }

        return result;
    }

    public double calculateSin(double value) {

        return Math.sin(value);
    }

    public double calculateCos(double value) {

        return Math.cos(value);
    }

    public double calculateTan(double value) {

        return Math.tan(value);
    }

    public double calculateFactorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        else {
            return n * calculateFactorial(n - 1);
        }
    }

    public boolean isCaculatorOn() {

        return true;
    }
}


