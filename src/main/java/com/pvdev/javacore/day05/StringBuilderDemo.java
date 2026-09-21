package com.pvdev.javacore.day05;

public class StringBuilderDemo {

    public static void main(String[] args) {
        demonstrateBasicStringBuilder();
        demonstrateMutability();
        demonstrateCommonOperations();
        demonstrateRepeatedConstruction();
        demonstrateEqualityTrap();
        demonstrateStringBuffer();
    }

    private static void demonstrateBasicStringBuilder() {
        System.out.println(
                "=== StringBuilder Basics ==="
        );

        StringBuilder builder =
                new StringBuilder();

        builder.append("Java");
        builder.append(" ");
        builder.append("Core");

        System.out.println(
                "Builder: " + builder
        );

        String result =
                builder.toString();

        System.out.println(
                "String result: " + result
        );

        System.out.println();
    }

    private static void demonstrateMutability() {
        System.out.println(
                "=== StringBuilder Mutability ==="
        );

        StringBuilder builder =
                new StringBuilder("Java");

        StringBuilder sameReference =
                builder;

        System.out.println(
                "Before append:"
        );

        System.out.println(
                "builder:       " + builder
        );

        System.out.println(
                "sameReference: "
                        + sameReference
        );

        builder.append(" Core");

        System.out.println(
                "\nAfter append:"
        );

        System.out.println(
                "builder:       " + builder
        );

        System.out.println(
                "sameReference: "
                        + sameReference
        );

        System.out.println(
                "builder == sameReference: "
                        + (builder == sameReference)
        );

        /*
         * StringBuilder is mutable.
         *
         * append() modifies the same builder object.
         */

        System.out.println();
    }

    private static void demonstrateCommonOperations() {
        System.out.println(
                "=== Common StringBuilder Operations ==="
        );

        StringBuilder builder =
                new StringBuilder("Java");

        System.out.println(
                "Start: " + builder
        );

        builder.append(" Core");

        System.out.println(
                "append(): " + builder
        );

        builder.insert(4, " SE");

        System.out.println(
                "insert(): " + builder
        );

        builder.delete(4, 7);

        System.out.println(
                "delete(): " + builder
        );

        builder.replace(
                0,
                4,
                "Python"
        );

        System.out.println(
                "replace(): " + builder
        );

        builder.setCharAt(0, 'p');

        System.out.println(
                "setCharAt(): " + builder
        );

        System.out.println(
                "length(): " + builder.length()
        );

        builder.reverse();

        System.out.println(
                "reverse(): " + builder
        );

        System.out.println();
    }

    private static void demonstrateRepeatedConstruction() {
        System.out.println(
                "=== Repeated String Construction ==="
        );

        StringBuilder builder =
                new StringBuilder();

        for (int i = 1; i <= 10; i++) {
            builder.append(i);

            if (i < 10) {
                builder.append(", ");
            }
        }

        String result =
                builder.toString();

        System.out.println(result);

        /*
         * For substantial repeated incremental
         * string construction, StringBuilder is
         * generally preferable to repeatedly doing:
         *
         * result += value;
         *
         * inside a loop.
         *
         * Do not oversimplify compiler behaviour by
         * claiming that every individual '+' always
         * creates exactly one StringBuilder.
         */

        System.out.println();
    }

    private static void demonstrateEqualityTrap() {
        System.out.println(
                "=== StringBuilder Equality Trap ==="
        );

        StringBuilder first =
                new StringBuilder("Java");

        StringBuilder second =
                new StringBuilder("Java");

        StringBuilder third = first;

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "first.equals(second): "
                        + first.equals(second)
        );

        System.out.println(
                "first == third: "
                        + (first == third)
        );

        System.out.println(
                "first.equals(third): "
                        + first.equals(third)
        );

        System.out.println(
                "Content comparison via String:"
        );

        System.out.println(
                first.toString()
                        .equals(second.toString())
        );

        /*
         * StringBuilder does not override
         * Object.equals() with String-style
         * content equality.
         *
         * Therefore first.equals(second)
         * is false for two separate builders.
         *
         * We will study Object.equals()
         * properly on Day 13.
         */

        System.out.println();
    }

    private static void demonstrateStringBuffer() {
        System.out.println(
                "=== StringBuffer ==="
        );

        StringBuffer buffer =
                new StringBuffer("Java");

        buffer.append(" Core");

        System.out.println(
                "StringBuffer: " + buffer
        );

        /*
         * StringBuffer is also mutable.
         *
         * Unlike StringBuilder, its relevant
         * operations provide synchronisation.
         *
         * That does NOT mean StringBuffer should
         * automatically be used in every
         * multithreaded application.
         *
         * Thread-safety requirements depend on
         * how an object is shared and used.
         */

        System.out.println();
    }
}