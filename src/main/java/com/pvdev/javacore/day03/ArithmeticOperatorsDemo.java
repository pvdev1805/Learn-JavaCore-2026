package com.pvdev.javacore.day03;

public class ArithmeticOperatorsDemo {

    public static void main(String[] args) {
        demonstrateArithmeticOperators();
        demonstrateIntegerDivision();
        demonstrateRemainder();
        demonstrateCompoundAssignment();
        demonstrateOperatorPrecedence();
    }

    private static void demonstrateArithmeticOperators() {
        System.out.println("=== Arithmetic Operators ===");

        int a = 10;
        int b = 3;

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        System.out.println();
    }

    private static void demonstrateIntegerDivision() {
        System.out.println("=== Integer Division ===");

        int integerResult = 10 / 4;

        // The division happens before the result is assigned to double.
        double stillIntegerDivision = 10 / 4;

        double floatingPointResult = 10.0 / 4;

        double castResult = (double) 10 / 4;

        System.out.println("10 / 4 = " + integerResult);
        System.out.println("double result = 10 / 4 -> "
                + stillIntegerDivision);
        System.out.println("10.0 / 4 = " + floatingPointResult);
        System.out.println("(double) 10 / 4 = " + castResult);

        System.out.println();
    }

    private static void demonstrateRemainder() {
        System.out.println("=== Remainder Operator ===");

        int number = 17;

        System.out.println("17 % 5 = " + (number % 5));
        System.out.println("Is 17 even? " + (number % 2 == 0));
        System.out.println("Is 17 odd? " + (number % 2 != 0));

        System.out.println();
    }

    private static void demonstrateCompoundAssignment() {
        System.out.println("=== Compound Assignment ===");

        int score = 10;

        System.out.println("Initial score: " + score);

        score += 5;
        System.out.println("After score += 5: " + score);

        score -= 3;
        System.out.println("After score -= 3: " + score);

        score *= 2;
        System.out.println("After score *= 2: " + score);

        score /= 4;
        System.out.println("After score /= 4: " + score);

        score %= 3;
        System.out.println("After score %= 3: " + score);

        System.out.println();

        // Recall from Day 2:
        byte value = 10;

        value += 5;

        System.out.println("byte value after value += 5: " + value);

        /*
         * This would NOT compile:
         *
         * value = value + 5;
         *
         * value + 5 is promoted to int.
         *
         * Compound assignment includes an implicit conversion
         * back to the type of the left-hand variable.
         */
        System.out.println();
    }

    private static void demonstrateOperatorPrecedence() {
        System.out.println("=== Operator Precedence ===");

        int result1 = 2 + 3 * 4;
        int result2 = (2 + 3) * 4;

        System.out.println("2 + 3 * 4 = " + result1);
        System.out.println("(2 + 3) * 4 = " + result2);

        boolean result3 = 10 > 5 && 3 < 7;

        System.out.println(
                "10 > 5 && 3 < 7 = " + result3
        );
    }
}