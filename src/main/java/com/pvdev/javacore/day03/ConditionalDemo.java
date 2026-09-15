package com.pvdev.javacore.day03;

public class ConditionalDemo {

    public static void main(String[] args) {
        demonstrateIfElse();
        demonstrateElseIfOrdering();
        demonstrateLogicalConditions();
        demonstrateTernaryOperator();
        demonstrateAssignmentTrap();
    }

    private static void demonstrateIfElse() {
        System.out.println("=== if / else ===");

        int age = 27;

        if (age >= 18) {
            System.out.println("Adult");
        } else {
            System.out.println("Minor");
        }

        System.out.println();
    }

    private static void demonstrateElseIfOrdering() {
        System.out.println("=== else-if Ordering ===");

        int score = 87;

        if (score >= 85) {
            System.out.println("High Distinction");
        } else if (score >= 75) {
            System.out.println("Distinction");
        } else if (score >= 65) {
            System.out.println("Credit");
        } else if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

        /*
         * Conditions are checked from top to bottom.
         *
         * Once a matching branch is found,
         * the remaining branches are skipped.
         *
         * Therefore, ordering matters.
         */

        System.out.println();
    }

    private static void demonstrateLogicalConditions() {
        System.out.println("=== Compound Conditions ===");

        int age = 27;
        boolean hasLicence = true;
        boolean suspended = false;

        boolean canDrive =
                age >= 18
                        && hasLicence
                        && !suspended;

        if (canDrive) {
            System.out.println("Can drive");
        } else {
            System.out.println("Cannot drive");
        }

        System.out.println();
    }

    private static void demonstrateTernaryOperator() {
        System.out.println("=== Ternary Operator ===");

        int age = 27;

        String category =
                age >= 18 ? "Adult" : "Minor";

        System.out.println(
                "Category: " + category
        );

        int a = 10;
        int b = 20;

        int maximum =
                a > b ? a : b;

        System.out.println(
                "Maximum: " + maximum
        );

        /*
         * Ternary expressions are useful for
         * simple value selection.
         *
         * Avoid deeply nested ternary expressions
         * when they reduce readability.
         */

        System.out.println();
    }

    private static void demonstrateAssignmentTrap() {
        System.out.println("=== Assignment Trap ===");

        boolean active = false;

        System.out.println(
                "Before assignment: active = " + active
        );

        /*
         * WARNING:
         *
         * This is assignment, NOT comparison.
         */
        if (active = true) {
            System.out.println(
                    "The branch executes."
            );
        }

        System.out.println(
                "After assignment: active = " + active
        );

        /*
         * Prefer this:
         *
         * if (active) {
         *     ...
         * }
         *
         * rather than:
         *
         * if (active == true) {
         *     ...
         * }
         */
    }
}