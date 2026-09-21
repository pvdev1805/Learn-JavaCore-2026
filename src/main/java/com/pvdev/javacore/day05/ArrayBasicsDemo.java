package com.pvdev.javacore.day05;

import java.util.Arrays;

public class ArrayBasicsDemo {

    public static void main(String[] args) {
        demonstrateDeclarationAndCreation();
        demonstrateInitialization();
        demonstrateDefaultValues();
        demonstrateAccessAndModification();
        demonstrateTraditionalForLoop();
        demonstrateEnhancedForLoop();
        demonstrateArraysUtilities();
        demonstrateArrayBounds();
    }

    private static void demonstrateDeclarationAndCreation() {
        System.out.println(
                "=== Array Declaration and Creation ==="
        );

        int[] numbers;

        numbers = new int[5];

        System.out.println(
                "Array length: " + numbers.length
        );

        System.out.println(
                "Initial contents: "
                        + Arrays.toString(numbers)
        );

        /*
         * int[] numbers;
         *
         * declares an array reference variable.
         *
         * new int[5]
         *
         * creates an int array object containing
         * five elements.
         *
         * Valid indexes:
         *
         * 0, 1, 2, 3, 4
         */

        System.out.println();
    }

    private static void demonstrateInitialization() {
        System.out.println(
                "=== Array Initialisation ==="
        );

        int[] numbers = {
                10,
                20,
                30,
                40,
                50
        };

        String[] languages = {
                "Java",
                "Python",
                "JavaScript"
        };

        System.out.println(
                "Numbers: " + Arrays.toString(numbers)
        );

        System.out.println(
                "Languages: " + Arrays.toString(languages)
        );

        System.out.println();
    }

    private static void demonstrateDefaultValues() {
        System.out.println(
                "=== Default Array Values ==="
        );

        int[] integers = new int[3];
        double[] decimals = new double[3];
        boolean[] flags = new boolean[3];
        char[] characters = new char[3];
        String[] texts = new String[3];

        System.out.println(
                "int[]: "
                        + Arrays.toString(integers)
        );

        System.out.println(
                "double[]: "
                        + Arrays.toString(decimals)
        );

        System.out.println(
                "boolean[]: "
                        + Arrays.toString(flags)
        );

        System.out.println(
                "char numeric values:"
        );

        for (char character : characters) {
            System.out.println(
                    (int) character
            );
        }

        System.out.println(
                "String[]: "
                        + Arrays.toString(texts)
        );

        /*
         * Default array element values:
         *
         * numeric primitives -> 0 / 0.0
         * char               -> '\u0000'
         * boolean            -> false
         * references         -> null
         */

        System.out.println();
    }

    private static void demonstrateAccessAndModification() {
        System.out.println(
                "=== Access and Modification ==="
        );

        int[] numbers = {
                10,
                20,
                30
        };

        System.out.println(
                "Original: " + Arrays.toString(numbers)
        );

        System.out.println(
                "numbers[0] = " + numbers[0]
        );

        System.out.println(
                "numbers[1] = " + numbers[1]
        );

        numbers[1] = 999;

        System.out.println(
                "After numbers[1] = 999:"
        );

        System.out.println(
                Arrays.toString(numbers)
        );

        System.out.println(
                "First valid index: 0"
        );

        System.out.println(
                "Last valid index: "
                        + (numbers.length - 1)
        );

        System.out.println();
    }

    private static void demonstrateTraditionalForLoop() {
        System.out.println(
                "=== Traditional for Loop ==="
        );

        String[] languages = {
                "Java",
                "Python",
                "JavaScript"
        };

        for (int i = 0; i < languages.length; i++) {
            System.out.println(
                    "languages[" + i + "] = "
                            + languages[i]
            );
        }

        /*
         * Traditional for loops are useful
         * when the index itself matters.
         */

        System.out.println();
    }

    private static void demonstrateEnhancedForLoop() {
        System.out.println(
                "=== Enhanced for Loop ==="
        );

        int[] numbers = {
                10,
                20,
                30
        };

        for (int number : numbers) {
            System.out.println(number);
        }

        /*
         * Enhanced for loops are convenient
         * when we simply need each element
         * and do not require explicit index control.
         */

        System.out.println();
    }

    private static void demonstrateArraysUtilities() {
        System.out.println(
                "=== java.util.Arrays Utilities ==="
        );

        int[] numbers = {
                50,
                10,
                40,
                20,
                30
        };

        System.out.println(
                "Original: "
                        + Arrays.toString(numbers)
        );

        Arrays.sort(numbers);

        System.out.println(
                "Sorted: "
                        + Arrays.toString(numbers)
        );

        Arrays.fill(numbers, 7);

        System.out.println(
                "After Arrays.fill(...): "
                        + Arrays.toString(numbers)
        );

        int[] first = {
                1,
                2,
                3
        };

        int[] second = {
                1,
                2,
                3
        };

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "Arrays.equals(first, second): "
                        + Arrays.equals(first, second)
        );

        System.out.println();
    }

    private static void demonstrateArrayBounds() {
        System.out.println(
                "=== Array Bounds ==="
        );

        int[] numbers = {
                10,
                20,
                30
        };

        System.out.println(
                "Length: " + numbers.length
        );

        System.out.println(
                "Valid indexes: 0 to "
                        + (numbers.length - 1)
        );

        try {
            System.out.println(numbers[3]);
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println(
                    "Invalid index detected: "
                            + exception.getClass()
                            .getSimpleName()
            );
        }

        /*
         * A common bug:
         *
         * for (int i = 0; i <= numbers.length; i++)
         *
         * The usual condition should be:
         *
         * i < numbers.length
         */

        System.out.println();
    }
}