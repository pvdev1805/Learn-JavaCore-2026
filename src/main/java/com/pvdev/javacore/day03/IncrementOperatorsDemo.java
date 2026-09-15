package com.pvdev.javacore.day03;

public class IncrementOperatorsDemo {

    public static void main(String[] args) {
        demonstrateSimpleIncrement();
        demonstratePostIncrement();
        demonstratePreIncrement();
        comparePreAndPostIncrement();
        demonstrateDecrement();
        demonstrateComplexExpression();
    }

    private static void demonstrateSimpleIncrement() {
        System.out.println("=== Simple Increment ===");

        int value = 5;

        System.out.println("Before: " + value);

        value++;

        System.out.println("After value++: " + value);

        ++value;

        System.out.println("After ++value: " + value);

        System.out.println();
    }

    private static void demonstratePostIncrement() {
        System.out.println("=== Post-Increment ===");

        int x = 5;

        int y = x++;

        System.out.println("int x = 5;");
        System.out.println("int y = x++;");
        System.out.println();
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        /*
         * x++ produces the old value first.
         *
         * Therefore:
         *
         * y receives 5
         * x becomes 6
         */

        System.out.println();
    }

    private static void demonstratePreIncrement() {
        System.out.println("=== Pre-Increment ===");

        int x = 5;

        int y = ++x;

        System.out.println("int x = 5;");
        System.out.println("int y = ++x;");
        System.out.println();
        System.out.println("x = " + x);
        System.out.println("y = " + y);

        /*
         * ++x increments x first.
         *
         * Therefore:
         *
         * x becomes 6
         * y receives 6
         */

        System.out.println();
    }

    private static void comparePreAndPostIncrement() {
        System.out.println("=== Pre vs Post Increment ===");

        int postValue = 10;
        int preValue = 10;

        System.out.println(
                "postValue++ produces: " + postValue++
        );

        System.out.println(
                "postValue afterwards: " + postValue
        );

        System.out.println();

        System.out.println(
                "++preValue produces: " + ++preValue
        );

        System.out.println(
                "preValue afterwards: " + preValue
        );

        System.out.println();
    }

    private static void demonstrateDecrement() {
        System.out.println("=== Decrement ===");

        int x = 5;

        int postResult = x--;

        System.out.println("After post-decrement:");
        System.out.println("x = " + x);
        System.out.println("postResult = " + postResult);

        int preResult = --x;

        System.out.println();
        System.out.println("After pre-decrement:");
        System.out.println("x = " + x);
        System.out.println("preResult = " + preResult);

        System.out.println();
    }

    private static void demonstrateComplexExpression() {
        System.out.println("=== Complex Increment Expression ===");

        int x = 5;

        int result = x++ + ++x;

        System.out.println("Starting x: 5");
        System.out.println("result = x++ + ++x");
        System.out.println("result = " + result);
        System.out.println("final x = " + x);

        /*
         * Java defines the evaluation order here:
         *
         * x++ produces 5, then x becomes 6.
         * ++x makes x 7 and produces 7.
         *
         * result = 5 + 7 = 12
         *
         * final x = 7
         *
         * Even though this is legal Java, avoid writing
         * expressions like this in production code.
         *
         * Simple and readable code is preferable.
         */
    }
}