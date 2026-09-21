package com.pvdev.javacore.day05;

import java.util.Arrays;

public class MultidimensionalArrayDemo {

    public static void main(String[] args) {
        demonstrateTwoDimensionalArray();
        demonstrateNestedIteration();
        demonstrateJaggedArray();
        demonstrateArrayOfArrays();
        demonstrateDeepComparison();
    }

    private static void demonstrateTwoDimensionalArray() {
        System.out.println(
                "=== Two-Dimensional Array ==="
        );

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        System.out.println(
                "matrix.length = "
                        + matrix.length
        );

        System.out.println(
                "matrix[0].length = "
                        + matrix[0].length
        );

        System.out.println(
                "matrix[1][2] = "
                        + matrix[1][2]
        );

        System.out.println(
                "Matrix: "
                        + Arrays.deepToString(matrix)
        );

        System.out.println();
    }

    private static void demonstrateNestedIteration() {
        System.out.println(
                "=== Nested Iteration ==="
        );

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        for (int row = 0; row < matrix.length; row++) {

            for (
                    int column = 0;
                    column < matrix[row].length;
                    column++
            ) {
                System.out.println(
                        "matrix["
                                + row
                                + "]["
                                + column
                                + "] = "
                                + matrix[row][column]
                );
            }
        }

        System.out.println();
    }

    private static void demonstrateJaggedArray() {
        System.out.println(
                "=== Jagged Array ==="
        );

        int[][] values = new int[3][];

        values[0] = new int[] {
                1,
                2
        };

        values[1] = new int[] {
                3,
                4,
                5,
                6
        };

        values[2] = new int[] {
                7
        };

        System.out.println(
                Arrays.deepToString(values)
        );

        for (int row = 0; row < values.length; row++) {
            System.out.println(
                    "Row "
                            + row
                            + " length: "
                            + values[row].length
            );
        }

        /*
         * Java multidimensional arrays are
         * arrays of arrays.
         *
         * Inner arrays do not need to have
         * the same length.
         */

        System.out.println();
    }

    private static void demonstrateArrayOfArrays() {
        System.out.println(
                "=== Array of Arrays ==="
        );

        int[][] matrix = new int[2][];

        System.out.println(
                "Before creating inner arrays:"
        );

        System.out.println(
                Arrays.deepToString(matrix)
        );

        /*
         * At this point:
         *
         * matrix[0] == null
         * matrix[1] == null
         *
         * because matrix stores references
         * to int[] objects.
         */

        matrix[0] = new int[] {
                10,
                20
        };

        matrix[1] = new int[] {
                30,
                40,
                50
        };

        System.out.println(
                "After creating inner arrays:"
        );

        System.out.println(
                Arrays.deepToString(matrix)
        );

        System.out.println();
    }

    private static void demonstrateDeepComparison() {
        System.out.println(
                "=== Nested Array Comparison ==="
        );

        int[][] first = {
                {1, 2},
                {3, 4}
        };

        int[][] second = {
                {1, 2},
                {3, 4}
        };

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "Arrays.equals(first, second): "
                        + Arrays.equals(first, second)
        );

        System.out.println(
                "Arrays.deepEquals(first, second): "
                        + Arrays.deepEquals(first, second)
        );

        /*
         * Arrays.equals() on nested reference arrays
         * compares corresponding top-level elements
         * using their equality semantics.
         *
         * Here those elements are separate int[]
         * objects, so the shallow comparison fails.
         *
         * Arrays.deepEquals() recursively compares
         * nested array contents.
         */
    }
}