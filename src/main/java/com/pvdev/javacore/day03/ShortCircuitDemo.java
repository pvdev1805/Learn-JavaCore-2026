package com.pvdev.javacore.day03;

public class ShortCircuitDemo {

    public static void main(String[] args) {
        demonstrateLogicalAnd();
        demonstrateLogicalOr();
        demonstrateAndShortCircuit();
        demonstrateOrShortCircuit();
        compareAndWithSingleAmpersand();
        compareOrWithSinglePipe();
        demonstrateNullGuard();
    }

    private static void demonstrateLogicalAnd() {
        System.out.println("=== Logical AND ===");

        boolean hasAccount = true;
        boolean hasPermission = false;

        boolean allowed =
                hasAccount && hasPermission;

        System.out.println("hasAccount = " + hasAccount);
        System.out.println("hasPermission = " + hasPermission);
        System.out.println("allowed = " + allowed);

        System.out.println();
    }

    private static void demonstrateLogicalOr() {
        System.out.println("=== Logical OR ===");

        boolean isAdmin = true;
        boolean hasPermission = false;

        boolean allowed =
                isAdmin || hasPermission;

        System.out.println("isAdmin = " + isAdmin);
        System.out.println("hasPermission = " + hasPermission);
        System.out.println("allowed = " + allowed);

        System.out.println();
    }

    private static void demonstrateAndShortCircuit() {
        System.out.println("=== && Short-Circuit ===");

        boolean result =
                false && check("Right side of &&");

        System.out.println("Result: " + result);

        /*
         * check(...) is NOT called.
         *
         * false && anything
         *
         * must already be false.
         */

        System.out.println();
    }

    private static void demonstrateOrShortCircuit() {
        System.out.println("=== || Short-Circuit ===");

        boolean result =
                true || check("Right side of ||");

        System.out.println("Result: " + result);

        /*
         * check(...) is NOT called.
         *
         * true || anything
         *
         * must already be true.
         */

        System.out.println();
    }

    private static void compareAndWithSingleAmpersand() {
        System.out.println("=== && vs & ===");

        System.out.println("Using &&:");

        boolean shortCircuitResult =
                false && check("&& right operand");

        System.out.println(
                "Result: " + shortCircuitResult
        );

        System.out.println();

        System.out.println("Using &:");

        boolean nonShortCircuitResult =
                false & check("& right operand");

        System.out.println(
                "Result: " + nonShortCircuitResult
        );

        /*
         * Boolean & evaluates BOTH operands.
         */

        System.out.println();
    }

    private static void compareOrWithSinglePipe() {
        System.out.println("=== || vs | ===");

        System.out.println("Using ||:");

        boolean shortCircuitResult =
                true || check("|| right operand");

        System.out.println(
                "Result: " + shortCircuitResult
        );

        System.out.println();

        System.out.println("Using |:");

        boolean nonShortCircuitResult =
                true | check("| right operand");

        System.out.println(
                "Result: " + nonShortCircuitResult
        );

        /*
         * Boolean | evaluates BOTH operands.
         */

        System.out.println();
    }

    private static void demonstrateNullGuard() {
        System.out.println("=== Null Guard with && ===");

        String text = null;

        if (text != null && text.length() > 0) {
            System.out.println("Text is not empty.");
        } else {
            System.out.println(
                    "Text is null or empty."
            );
        }

        /*
         * Because text != null is false,
         *
         * text.length()
         *
         * is NOT evaluated.
         *
         * Therefore, this does not throw
         * NullPointerException.
         */

        /*
         * WARNING:
         *
         * This would throw NullPointerException:
         *
         * if (text != null & text.length() > 0) {
         *     ...
         * }
         *
         * Boolean & evaluates both operands.
         */
    }

    private static boolean check(String message) {
        System.out.println(
                "check() executed: " + message
        );

        return true;
    }
}