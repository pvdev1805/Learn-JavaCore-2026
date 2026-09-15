package com.pvdev.javacore.day03;

public class SwitchDemo {

    public static void main(String[] args) {
        demonstrateTraditionalSwitch();
        demonstrateFallThrough();
        demonstrateGroupedCases();
        demonstrateModernSwitch();
        demonstrateSwitchExpression();
        demonstrateYield();
    }

    private static void demonstrateTraditionalSwitch() {
        System.out.println("=== Traditional switch ===");

        int day = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            default:
                System.out.println("Unknown");
        }

        System.out.println();
    }

    private static void demonstrateFallThrough() {
        System.out.println("=== Traditional Fall-Through ===");

        int value = 1;

        switch (value) {
            case 1:
                System.out.println("One");
                // No break

            case 2:
                System.out.println("Two");
                // No break

            case 3:
                System.out.println("Three");
                break;

            default:
                System.out.println("Other");
        }

        /*
         * Because case 1 has no break,
         * execution falls through.
         *
         * Output:
         *
         * One
         * Two
         * Three
         */

        System.out.println();
    }

    private static void demonstrateGroupedCases() {
        System.out.println("=== Grouped Traditional Cases ===");

        int day = 7;

        switch (day) {
            case 1:
            case 7:
                System.out.println("Weekend");
                break;

            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("Weekday");
                break;

            default:
                System.out.println("Invalid day");
        }

        System.out.println();
    }

    private static void demonstrateModernSwitch() {
        System.out.println("=== Modern switch Syntax ===");

        int day = 7;

        switch (day) {
            case 1, 7 ->
                    System.out.println("Weekend");

            case 2, 3, 4, 5, 6 ->
                    System.out.println("Weekday");

            default ->
                    System.out.println("Invalid day");
        }

        /*
         * Arrow-style cases do not use
         * traditional fall-through semantics.
         */

        System.out.println();
    }

    private static void demonstrateSwitchExpression() {
        System.out.println("=== switch Expression ===");

        int day = 3;

        String type = switch (day) {
            case 1, 7 -> "Weekend";
            case 2, 3, 4, 5, 6 -> "Weekday";
            default -> "Invalid";
        };

        System.out.println(
                "Day type: " + type
        );

        System.out.println();
    }

    private static void demonstrateYield() {
        System.out.println("=== yield ===");

        int statusCode = 404;

        String message = switch (statusCode) {
            case 200 -> "OK";

            case 404 -> {
                System.out.println(
                        "Logging: resource not found"
                );

                yield "Not Found";
            }

            case 500 -> "Internal Server Error";

            default -> "Unknown Status";
        };

        System.out.println(
                "Result: " + message
        );
    }
}