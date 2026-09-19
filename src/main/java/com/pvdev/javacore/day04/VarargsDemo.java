package com.pvdev.javacore.day04;

import java.util.Arrays;

public class VarargsDemo {

    public static void main(String[] args) {
        demonstrateVariableArguments();
        demonstrateVarargsAsArray();
        demonstrateRegularParametersWithVarargs();
        demonstrateFixedArityVsVarargs();
        explainVarargsRules();
    }

    private static void demonstrateVariableArguments() {
        System.out.println("=== Varargs ===");

        System.out.println("sum() = " + sum());

        System.out.println(
                "sum(10) = " + sum(10)
        );

        System.out.println(
                "sum(10, 20) = " + sum(10, 20)
        );

        System.out.println(
                "sum(10, 20, 30, 40) = "
                        + sum(10, 20, 30, 40)
        );

        System.out.println();
    }

    private static int sum(int... numbers) {
        int total = 0;

        for (int number : numbers) {
            total += number;
        }

        return total;
    }

    private static void demonstrateVarargsAsArray() {
        System.out.println(
                "=== Varargs as an Array ==="
        );

        inspect(10, 20, 30);

        int[] numbers = {
                100,
                200,
                300
        };

        /*
         * An existing array can also be passed
         * to a compatible varargs parameter.
         */
        inspect(numbers);

        System.out.println();
    }

    private static void inspect(int... values) {
        System.out.println(
                "Length: " + values.length
        );

        System.out.println(
                "Values: " + Arrays.toString(values)
        );

        for (int i = 0; i < values.length; i++) {
            System.out.println(
                    "values[" + i + "] = " + values[i]
            );
        }
    }

    private static void demonstrateRegularParametersWithVarargs() {
        System.out.println(
                "=== Regular Parameter + Varargs ==="
        );

        printValues(
                "Numbers",
                10,
                20,
                30
        );

        printValues("Empty");

        System.out.println();
    }

    private static void printValues(
            String label,
            int... values
    ) {
        System.out.println(
                label + ": " + Arrays.toString(values)
        );
    }

    private static void demonstrateFixedArityVsVarargs() {
        System.out.println(
                "=== Fixed Arity vs Varargs ==="
        );

        display(10);

        display(10, 20);

        /*
         * display(10)
         *
         * selects display(int), because an applicable
         * fixed-arity overload is preferred before
         * varargs invocation is required.
         */

        System.out.println();
    }

    private static void display(int value) {
        System.out.println(
                "Fixed-arity method: " + value
        );
    }

    private static void display(int... values) {
        System.out.println(
                "Varargs method: "
                        + Arrays.toString(values)
        );
    }

    private static void explainVarargsRules() {
        System.out.println(
                "=== Varargs Rules ==="
        );

        /*
         * VALID:
         *
         * void process(String name, int... values)
         *
         *
         * INVALID:
         *
         * void process(int... values, String name)
         *
         *
         * INVALID:
         *
         * void process(
         *     int... numbers,
         *     String... names
         * )
         *
         * A varargs parameter must be last.
         *
         * Therefore a method can have only
         * one varargs parameter.
         */

        System.out.println(
                "A varargs parameter must be last."
        );
    }
}