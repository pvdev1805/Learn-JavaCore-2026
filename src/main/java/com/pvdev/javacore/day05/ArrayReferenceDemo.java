package com.pvdev.javacore.day05;

import java.util.Arrays;

public class ArrayReferenceDemo {

    public static void main(String[] args) {
        demonstrateReferenceAssignment();
        demonstrateArrayMutation();
        demonstrateArrayParameterPassing();
        demonstrateParameterReassignment();
        demonstratePrimitiveElementInEnhancedFor();
    }

    private static void demonstrateReferenceAssignment() {
        System.out.println(
                "=== Array Reference Assignment ==="
        );

        int[] first = {
                1,
                2,
                3
        };

        int[] second = first;

        System.out.println(
                "Before modification:"
        );

        System.out.println(
                "first  = " + Arrays.toString(first)
        );

        System.out.println(
                "second = " + Arrays.toString(second)
        );

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        second[0] = 100;

        System.out.println(
                "\nAfter second[0] = 100:"
        );

        System.out.println(
                "first  = " + Arrays.toString(first)
        );

        System.out.println(
                "second = " + Arrays.toString(second)
        );

        /*
         * second = first does NOT copy
         * the array contents.
         *
         * It copies the reference value.
         *
         * Both variables therefore refer
         * to the same array object.
         */

        System.out.println();
    }

    private static void demonstrateArrayMutation() {
        System.out.println(
                "=== Shared Array Mutation ==="
        );

        String[] languages = {
                "Java",
                "Python"
        };

        String[] aliases = languages;

        aliases[1] = "C++";

        System.out.println(
                "languages: "
                        + Arrays.toString(languages)
        );

        System.out.println(
                "aliases: "
                        + Arrays.toString(aliases)
        );

        System.out.println();
    }

    private static void demonstrateArrayParameterPassing() {
        System.out.println(
                "=== Array Parameter Passing ==="
        );

        int[] numbers = {
                1,
                2,
                3
        };

        System.out.println(
                "Before modify(): "
                        + Arrays.toString(numbers)
        );

        modify(numbers);

        System.out.println(
                "After modify(): "
                        + Arrays.toString(numbers)
        );

        /*
         * Java is still pass-by-value.
         *
         * The value being copied into the method
         * parameter is the array reference value.
         *
         * numbers and values initially refer
         * to the same array object.
         */

        System.out.println();
    }

    private static void modify(int[] values) {
        values[0] = 999;

        System.out.println(
                "Inside modify(): "
                        + Arrays.toString(values)
        );
    }

    private static void demonstrateParameterReassignment() {
        System.out.println(
                "=== Array Parameter Reassignment ==="
        );

        int[] numbers = {
                1,
                2,
                3
        };

        System.out.println(
                "Before replace(): "
                        + Arrays.toString(numbers)
        );

        replace(numbers);

        System.out.println(
                "After replace(): "
                        + Arrays.toString(numbers)
        );

        /*
         * numbers still refers to:
         *
         * [1, 2, 3]
         *
         * replace() only reassigns its local
         * parameter variable.
         */

        System.out.println();
    }

    private static void replace(int[] values) {
        System.out.println(
                "Inside replace() before reassignment: "
                        + Arrays.toString(values)
        );

        values = new int[] {
                100,
                200,
                300
        };

        System.out.println(
                "Inside replace() after reassignment: "
                        + Arrays.toString(values)
        );
    }

    private static void demonstratePrimitiveElementInEnhancedFor() {
        System.out.println(
                "=== Enhanced for and Primitive Elements ==="
        );

        int[] numbers = {
                1,
                2,
                3
        };

        for (int number : numbers) {
            number = number * 10;
        }

        System.out.println(
                "After changing loop variable: "
                        + Arrays.toString(numbers)
        );

        /*
         * Output remains:
         *
         * [1, 2, 3]
         *
         * For primitive array elements, the enhanced
         * for-loop variable receives each primitive
         * value.
         *
         * Reassigning 'number' does not replace
         * the corresponding array element.
         */

        System.out.println();
    }
}