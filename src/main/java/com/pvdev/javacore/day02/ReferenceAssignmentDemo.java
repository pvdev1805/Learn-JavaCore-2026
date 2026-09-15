package com.pvdev.javacore.day02;

public class ReferenceAssignmentDemo {

    public static void main(String[] args) {

        demonstratePrimitiveAssignment();
        demonstrateReferenceAssignment();
        demonstrateFinalReference();
        demonstrateNullReference();
    }

    private static void demonstratePrimitiveAssignment() {
        System.out.println("=== Primitive Assignment ===");

        int first = 10;
        int second = first;

        System.out.println("Before change:");
        System.out.println("first = " + first);
        System.out.println("second = " + second);

        second = 20;

        System.out.println("After changing second:");
        System.out.println("first = " + first);
        System.out.println("second = " + second);

        System.out.println();
    }

    private static void demonstrateReferenceAssignment() {
        System.out.println("=== Reference Assignment ===");

        StringBuilder first =
                new StringBuilder("Java");

        StringBuilder second = first;

        System.out.println("Before mutation:");
        System.out.println("first = " + first);
        System.out.println("second = " + second);

        second.append(" Core");

        System.out.println("After second.append(...):");
        System.out.println("first = " + first);
        System.out.println("second = " + second);

        System.out.println(
                "first == second: " + (first == second)
        );

        System.out.println();
    }

    private static void demonstrateFinalReference() {
        System.out.println("=== final Reference ===");

        final StringBuilder builder =
                new StringBuilder("Java");

        builder.append(" Core");

        System.out.println(builder);

        /*
         * This would NOT compile:
         *
         * builder = new StringBuilder("Different object");
         *
         * final prevents reassignment of the variable.
         *
         * It does NOT automatically make the referenced
         * object immutable.
         */

        System.out.println();
    }

    private static void demonstrateNullReference() {
        System.out.println("=== null Reference ===");

        String text = null;

        System.out.println("text = " + text);

        if (text == null) {
            System.out.println(
                    "The reference currently refers to no object."
            );
        }

        /*
         * Primitive values cannot contain null:
         *
         * int number = null;
         *
         * This would not compile.
         */
    }
}