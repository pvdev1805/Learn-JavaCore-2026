package com.pvdev.javacore.day04;

public class MethodBasicsDemo {

    private int instanceValue = 100;

    public static void main(String[] args) {
        System.out.println("=== Method Basics ===");

        demonstrateReturnValue();
        demonstrateVoidMethod();
        demonstrateEarlyReturn();
        demonstrateScope();
        demonstrateStaticMethod();
        demonstrateInstanceMethod();
    }

    private static void demonstrateReturnValue() {
        System.out.println("\n=== Return Value ===");

        int firstNumber = 10;
        int secondNumber = 20;

        int result = add(firstNumber, secondNumber);

        System.out.println("First number: " + firstNumber);
        System.out.println("Second number: " + secondNumber);
        System.out.println("Result: " + result);

        /*
         * In:
         *
         * add(int a, int b)
         *
         * a and b are parameters.
         *
         * In:
         *
         * add(firstNumber, secondNumber)
         *
         * firstNumber and secondNumber are arguments.
         */
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static void demonstrateVoidMethod() {
        System.out.println("\n=== void Method ===");

        printMessage("Hello from a void method!");
    }

    private static void printMessage(String message) {
        System.out.println(message);

        /*
         * This method performs an operation but does
         * not return a value.
         */
    }

    private static void demonstrateEarlyReturn() {
        System.out.println("\n=== Early Return ===");

        printPositiveNumber(10);
        printPositiveNumber(-5);
        printPositiveNumber(0);
    }

    private static void printPositiveNumber(int number) {
        if (number <= 0) {
            System.out.println(
                    number + " is not positive. Returning early."
            );

            return;
        }

        System.out.println(
                "Positive number: " + number
        );
    }

    private static void demonstrateScope() {
        System.out.println("\n=== Local and Block Scope ===");

        int methodVariable = 10;

        System.out.println(
                "Method variable: " + methodVariable
        );

        if (methodVariable > 0) {
            int blockVariable = 20;

            System.out.println(
                    "Block variable: " + blockVariable
            );
        }

        /*
         * This would NOT compile:
         *
         * System.out.println(blockVariable);
         *
         * blockVariable exists only inside
         * the if block.
         */

        for (int i = 0; i < 3; i++) {
            System.out.println("Loop i: " + i);
        }

        /*
         * This would NOT compile:
         *
         * System.out.println(i);
         *
         * i is scoped to the for loop.
         */
    }

    private static void demonstrateStaticMethod() {
        System.out.println("\n=== Static Method ===");

        int result = multiply(4, 5);

        System.out.println(
                "multiply(4, 5) = " + result
        );

        /*
         * multiply() is static.
         *
         * No MethodBasicsDemo object is required
         * to invoke it from this static context.
         */
    }

    private static int multiply(int a, int b) {
        return a * b;
    }

    private static void demonstrateInstanceMethod() {
        System.out.println("\n=== Instance Method ===");

        MethodBasicsDemo demo =
                new MethodBasicsDemo();

        demo.printInstanceValue();

        /*
         * printInstanceValue() is an instance method.
         *
         * It executes in the context of the
         * 'demo' object and can directly access
         * that object's instanceValue field.
         */
    }

    private void printInstanceValue() {
        System.out.println(
                "Instance value: " + instanceValue
        );
    }
}