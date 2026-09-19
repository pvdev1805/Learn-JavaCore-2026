package com.pvdev.javacore.day04;

public class MethodOverloadingDemo {

    public static void main(String[] args) {
        demonstrateDifferentParameterCounts();
        demonstrateDifferentParameterTypes();
        demonstrateDifferentParameterOrder();
        demonstrateOverloadResolution();
        demonstrateWidening();
        explainInvalidOverloads();
        explainAmbiguousOverload();
    }

    private static void demonstrateDifferentParameterCounts() {
        System.out.println(
                "=== Overloading: Parameter Count ==="
        );

        System.out.println(
                "add(10, 20) = " + add(10, 20)
        );

        System.out.println(
                "add(10, 20, 30) = "
                        + add(10, 20, 30)
        );

        System.out.println();
    }

    private static int add(int a, int b) {
        return a + b;
    }

    private static int add(int a, int b, int c) {
        return a + b + c;
    }

    private static void demonstrateDifferentParameterTypes() {
        System.out.println(
                "=== Overloading: Parameter Types ==="
        );

        print(10);
        print(10.5);
        print("Java");

        System.out.println();
    }

    private static void print(int value) {
        System.out.println(
                "print(int): " + value
        );
    }

    private static void print(double value) {
        System.out.println(
                "print(double): " + value
        );
    }

    private static void print(String value) {
        System.out.println(
                "print(String): " + value
        );
    }

    private static void demonstrateDifferentParameterOrder() {
        System.out.println(
                "=== Overloading: Parameter Order ==="
        );

        describe(27, "Alice");
        describe("Bob", 30);

        System.out.println();
    }

    private static void describe(
            int age,
            String name
    ) {
        System.out.println(
                "describe(int, String): "
                        + name + ", " + age
        );
    }

    private static void describe(
            String name,
            int age
    ) {
        System.out.println(
                "describe(String, int): "
                        + name + ", " + age
        );
    }

    private static void demonstrateOverloadResolution() {
        System.out.println(
                "=== Exact Match ==="
        );

        /*
         * 10 is an int literal.
         *
         * Therefore print(int) is an exact match.
         */
        print(10);

        /*
         * 10.5 is a double literal.
         *
         * Therefore print(double) is selected.
         */
        print(10.5);

        System.out.println();
    }

    private static void demonstrateWidening() {
        System.out.println(
                "=== Widening During Overload Resolution ==="
        );

        /*
         * There is no process(int).
         *
         * int can widen to long or double.
         *
         * process(long) is the more specific
         * applicable widening match.
         */
        process(10);

        /*
         * 10.5 is double, so process(double)
         * is an exact match.
         */
        process(10.5);

        System.out.println();
    }

    private static void process(long value) {
        System.out.println(
                "process(long): " + value
        );
    }

    private static void process(double value) {
        System.out.println(
                "process(double): " + value
        );
    }

    private static void explainInvalidOverloads() {
        System.out.println(
                "=== Invalid Overload Examples ==="
        );

        /*
         * INVALID:
         *
         * private static int calculate(int value) {
         *     return value;
         * }
         *
         * private static double calculate(int value) {
         *     return value;
         * }
         *
         * Changing only the return type does NOT
         * create a different method signature.
         */

        /*
         * ALSO INVALID:
         *
         * private static void test(int number) {
         * }
         *
         * private static void test(int value) {
         * }
         *
         * Parameter names are NOT part of
         * the method signature.
         */

        System.out.println(
                "See source comments for invalid examples."
        );

        System.out.println();
    }

    private static void explainAmbiguousOverload() {
        System.out.println(
                "=== Ambiguous Overload ==="
        );

        processReference("Java");
        processReference(new StringBuilder("Java"));

        /*
         * If we call:
         *
         * processReference(null);
         *
         * the code does NOT compile.
         *
         * null is compatible with both String
         * and StringBuilder.
         *
         * Neither type is more specific than
         * the other because they are unrelated.
         */

        System.out.println(
                "processReference(null) would be ambiguous."
        );
    }

    private static void processReference(String value) {
        System.out.println(
                "processReference(String): " + value
        );
    }

    private static void processReference(
            StringBuilder value
    ) {
        System.out.println(
                "processReference(StringBuilder): " + value
        );
    }
}