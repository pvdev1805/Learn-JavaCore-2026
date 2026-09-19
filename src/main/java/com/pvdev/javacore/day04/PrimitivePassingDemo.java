package com.pvdev.javacore.day04;

public class PrimitivePassingDemo {

    public static void main(String[] args) {
        demonstratePrimitivePassing();
        demonstrateMultipleParameters();
        demonstrateReturningNewValue();
        demonstrateSwapAttempt();
    }

    private static void demonstratePrimitivePassing() {
        System.out.println(
                "=== Primitive Pass-by-Value ==="
        );

        int value = 10;

        System.out.println(
                "Before method: value = " + value
        );

        changeValue(value);

        System.out.println(
                "After method: value = " + value
        );

        /*
         * Output:
         *
         * Before method: value = 10
         * Inside method: number = 100
         * After method: value = 10
         *
         * Java copied the primitive value 10
         * into the parameter number.
         */
        System.out.println();
    }

    private static void changeValue(int number) {
        System.out.println(
                "Inside method before change: number = "
                        + number
        );

        number = 100;

        System.out.println(
                "Inside method after change: number = "
                        + number
        );
    }

    private static void demonstrateMultipleParameters() {
        System.out.println(
                "=== Multiple Primitive Parameters ==="
        );

        int first = 10;
        int second = 20;

        System.out.println(
                "Before method: first = "
                        + first
                        + ", second = "
                        + second
        );

        modify(first, second);

        System.out.println(
                "After method: first = "
                        + first
                        + ", second = "
                        + second
        );

        System.out.println();
    }

    private static void modify(int a, int b) {
        a = 100;
        b = 200;

        System.out.println(
                "Inside method: a = "
                        + a
                        + ", b = "
                        + b
        );
    }

    private static void demonstrateReturningNewValue() {
        System.out.println(
                "=== Returning a New Value ==="
        );

        int value = 10;

        System.out.println(
                "Before: " + value
        );

        /*
         * The method cannot replace the caller's
         * primitive variable by changing its parameter.
         *
         * Instead, return a value and assign it.
         */
        value = doubleValue(value);

        System.out.println(
                "After: " + value
        );

        System.out.println();
    }

    private static int doubleValue(int number) {
        return number * 2;
    }

    private static void demonstrateSwapAttempt() {
        System.out.println(
                "=== Failed Primitive Swap ==="
        );

        int first = 10;
        int second = 20;

        System.out.println(
                "Before swap(): first = "
                        + first
                        + ", second = "
                        + second
        );

        swap(first, second);

        System.out.println(
                "After swap(): first = "
                        + first
                        + ", second = "
                        + second
        );

        /*
         * The caller still has:
         *
         * first = 10
         * second = 20
         *
         * swap() only swaps its local parameter copies.
         */
    }

    private static void swap(int a, int b) {
        System.out.println(
                "Inside swap() before: a = "
                        + a
                        + ", b = "
                        + b
        );

        int temporary = a;
        a = b;
        b = temporary;

        System.out.println(
                "Inside swap() after: a = "
                        + a
                        + ", b = "
                        + b
        );
    }
}