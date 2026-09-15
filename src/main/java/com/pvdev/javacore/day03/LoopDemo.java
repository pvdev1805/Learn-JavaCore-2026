package com.pvdev.javacore.day03;

public class LoopDemo {

    public static void main(String[] args) {
        demonstrateForLoop();
        demonstrateEnhancedForLoop();
        demonstrateWhileLoop();
        demonstrateDoWhileLoop();
        demonstrateBreak();
        demonstrateContinue();
        demonstrateNestedLoops();
        demonstrateLabeledBreak();
        demonstrateOffByOne();
    }

    private static void demonstrateForLoop() {
        System.out.println("=== for Loop ===");

        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i);
        }

        System.out.println();
    }

    private static void demonstrateEnhancedForLoop() {
        System.out.println("=== Enhanced for Loop ===");

        String[] languages = {
                "Java",
                "Python",
                "JavaScript"
        };

        for (String language : languages) {
            System.out.println(language);
        }

        System.out.println();
    }

    private static void demonstrateWhileLoop() {
        System.out.println("=== while Loop ===");

        int count = 0;

        while (count < 3) {
            System.out.println("count = " + count);
            count++;
        }

        System.out.println();

        /*
         * A while loop may execute zero times
         * because its condition is checked first.
         */

        int value = 10;

        while (value < 5) {
            System.out.println(
                    "This will not execute."
            );
        }

        System.out.println(
                "The second while loop executed zero times."
        );

        System.out.println();
    }

    private static void demonstrateDoWhileLoop() {
        System.out.println("=== do-while Loop ===");

        int value = 10;

        do {
            System.out.println(
                    "This executes once even though "
                            + "value < 5 is false."
            );
        } while (value < 5);

        /*
         * do-while checks the condition
         * AFTER executing the body.
         */

        System.out.println();
    }

    private static void demonstrateBreak() {
        System.out.println("=== break ===");

        for (int i = 0; i < 10; i++) {

            if (i == 5) {
                System.out.println(
                        "Breaking at i = " + i
                );

                break;
            }

            System.out.println("i = " + i);
        }

        System.out.println();
    }

    private static void demonstrateContinue() {
        System.out.println("=== continue ===");

        for (int i = 0; i < 5; i++) {

            if (i == 2) {
                System.out.println(
                        "Skipping i = " + i
                );

                continue;
            }

            System.out.println("Processing i = " + i);
        }

        System.out.println();
    }

    private static void demonstrateNestedLoops() {
        System.out.println("=== Nested Loops ===");

        for (int row = 0; row < 3; row++) {

            for (int column = 0; column < 3; column++) {

                if (column == 1) {
                    break;
                }

                System.out.println(
                        "row = " + row
                                + ", column = " + column
                );
            }
        }

        /*
         * The normal break exits only
         * the INNER loop.
         */

        System.out.println();
    }

    private static void demonstrateLabeledBreak() {
        System.out.println("=== Labeled break ===");

        outer:
        for (int row = 0; row < 3; row++) {

            for (int column = 0; column < 3; column++) {

                System.out.println(
                        "row = " + row
                                + ", column = " + column
                );

                if (row == 1 && column == 1) {
                    System.out.println(
                            "Breaking outer loop."
                    );

                    break outer;
                }
            }
        }

        System.out.println();
    }

    private static void demonstrateOffByOne() {
        System.out.println("=== Loop Boundary ===");

        int[] values = {10, 20, 30};

        System.out.println(
                "Array length: " + values.length
        );

        System.out.println("Valid indexes:");

        for (int i = 0; i < values.length; i++) {
            System.out.println(
                    "values[" + i + "] = " + values[i]
            );
        }

        /*
         * WRONG:
         *
         * for (int i = 0; i <= values.length; i++) {
         *     System.out.println(values[i]);
         * }
         *
         * Valid indexes are:
         *
         * 0
         * 1
         * 2
         *
         * values.length is 3.
         *
         * Accessing values[3] would throw
         * ArrayIndexOutOfBoundsException.
         */
    }
}