package com.pvdev.javacore.day04;

public class RecursionDemo {

    public static void main(String[] args) {
        demonstrateFactorial();
        demonstrateCountdown();
        compareRecursiveAndIterativeFactorial();
        explainMissingBaseCase();
    }

    private static void demonstrateFactorial() {
        System.out.println(
                "=== Recursive Factorial ==="
        );

        int number = 5;

        long result = factorial(number);

        System.out.println(
                number + "! = " + result
        );

        System.out.println();
    }

    private static long factorial(int n) {
        /*
         * Base case
         */
        if (n <= 1) {
            return 1;
        }

        /*
         * Recursive case
         */
        return n * factorial(n - 1);
    }

    private static void demonstrateCountdown() {
        System.out.println(
                "=== Recursive Countdown ==="
        );

        countdown(5);

        System.out.println();
    }

    private static void countdown(int number) {
        /*
         * Base case
         */
        if (number <= 0) {
            System.out.println("Done!");

            return;
        }

        System.out.println(number);

        /*
         * Recursive call
         */
        countdown(number - 1);
    }

    private static void compareRecursiveAndIterativeFactorial() {
        System.out.println(
                "=== Recursion vs Iteration ==="
        );

        int number = 5;

        long recursiveResult =
                factorial(number);

        long iterativeResult =
                factorialIterative(number);

        System.out.println(
                "Recursive: " + recursiveResult
        );

        System.out.println(
                "Iterative: " + iterativeResult
        );

        System.out.println(
                "Same result: "
                        + (recursiveResult == iterativeResult)
        );

        System.out.println();
    }

    private static long factorialIterative(int n) {
        long result = 1;

        for (int i = 2; i <= n; i++) {
            result *= i;
        }

        return result;
    }

    private static void explainMissingBaseCase() {
        System.out.println(
                "=== Missing Base Case ==="
        );

        /*
         * DO NOT CALL THIS:
         *
         * recursiveForever();
         *
         * Otherwise the method repeatedly calls
         * itself until the thread eventually runs
         * out of stack space, typically resulting in:
         *
         * StackOverflowError
         */

        System.out.println(
                "See source comments for the "
                        + "non-terminating recursion example."
        );
    }

    @SuppressWarnings("unused")
    private static void recursiveForever() {
        recursiveForever();
    }
}