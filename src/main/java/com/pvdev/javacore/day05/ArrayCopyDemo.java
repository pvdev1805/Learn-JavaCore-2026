package com.pvdev.javacore.day05;

import java.util.Arrays;

public class ArrayCopyDemo {

    public static void main(String[] args) {
        demonstrateReferenceAssignment();
        demonstrateClone();
        demonstrateArraysCopyOf();
        demonstratePartialCopy();
        demonstrateShallowCopy();
        demonstrateIndependentElementCopy();
    }

    private static void demonstrateReferenceAssignment() {
        System.out.println(
                "=== Reference Assignment ==="
        );

        int[] original = {
                1,
                2,
                3
        };

        int[] copy = original;

        copy[0] = 100;

        System.out.println(
                "original: "
                        + Arrays.toString(original)
        );

        System.out.println(
                "copy:     "
                        + Arrays.toString(copy)
        );

        System.out.println(
                "original == copy: "
                        + (original == copy)
        );

        /*
         * No new array was created.
         */

        System.out.println();
    }

    private static void demonstrateClone() {
        System.out.println(
                "=== Array clone() ==="
        );

        int[] original = {
                1,
                2,
                3
        };

        int[] copy = original.clone();

        copy[0] = 100;

        System.out.println(
                "original: "
                        + Arrays.toString(original)
        );

        System.out.println(
                "copy:     "
                        + Arrays.toString(copy)
        );

        System.out.println(
                "original == copy: "
                        + (original == copy)
        );

        System.out.println(
                "Arrays.equals(original, copy): "
                        + Arrays.equals(original, copy)
        );

        /*
         * clone() created a separate int[].
         *
         * Modifying copy[0] does not affect
         * original[0].
         */

        System.out.println();
    }

    private static void demonstrateArraysCopyOf() {
        System.out.println(
                "=== Arrays.copyOf() ==="
        );

        int[] original = {
                10,
                20,
                30
        };

        int[] copy =
                Arrays.copyOf(
                        original,
                        original.length
                );

        copy[1] = 999;

        System.out.println(
                "original: "
                        + Arrays.toString(original)
        );

        System.out.println(
                "copy:     "
                        + Arrays.toString(copy)
        );

        System.out.println(
                "Same object: "
                        + (original == copy)
        );

        System.out.println();
    }

    private static void demonstratePartialCopy() {
        System.out.println(
                "=== Arrays.copyOf() with Different Length ==="
        );

        int[] original = {
                10,
                20,
                30
        };

        int[] shorter =
                Arrays.copyOf(original, 2);

        int[] longer =
                Arrays.copyOf(original, 5);

        System.out.println(
                "Original: "
                        + Arrays.toString(original)
        );

        System.out.println(
                "Shorter:  "
                        + Arrays.toString(shorter)
        );

        System.out.println(
                "Longer:   "
                        + Arrays.toString(longer)
        );

        /*
         * Output:
         *
         * Original: [10, 20, 30]
         * Shorter:  [10, 20]
         * Longer:   [10, 20, 30, 0, 0]
         *
         * Extra primitive elements receive
         * their default values.
         */

        System.out.println();
    }

    private static void demonstrateShallowCopy() {
        System.out.println(
                "=== Shallow Copy ==="
        );

        StringBuilder[] original = {
                new StringBuilder("Java"),
                new StringBuilder("Python")
        };

        StringBuilder[] copy =
                original.clone();

        System.out.println(
                "Same array object: "
                        + (original == copy)
        );

        System.out.println(
                "Same first element object: "
                        + (original[0] == copy[0])
        );

        copy[0].append(" Core");

        System.out.println(
                "Original first element: "
                        + original[0]
        );

        System.out.println(
                "Copy first element: "
                        + copy[0]
        );

        /*
         * original and copy are different arrays.
         *
         * However, their elements contain copied
         * reference values.
         *
         * original[0] and copy[0] therefore refer
         * to the same StringBuilder object.
         *
         * This is a shallow copy.
         */

        System.out.println();
    }

    private static void demonstrateIndependentElementCopy() {
        System.out.println(
                "=== Copying Mutable Elements Separately ==="
        );

        StringBuilder[] original = {
                new StringBuilder("Java"),
                new StringBuilder("Python")
        };

        StringBuilder[] copy =
                new StringBuilder[original.length];

        for (int i = 0; i < original.length; i++) {
            copy[i] =
                    new StringBuilder(
                            original[i].toString()
                    );
        }

        copy[0].append(" Core");

        System.out.println(
                "Original: "
                        + Arrays.toString(original)
        );

        System.out.println(
                "Copy:     "
                        + Arrays.toString(copy)
        );

        System.out.println(
                "Same array object: "
                        + (original == copy)
        );

        System.out.println(
                "Same first element object: "
                        + (original[0] == copy[0])
        );

        /*
         * In this example, both the outer array
         * and the mutable StringBuilder elements
         * were copied separately.
         *
         * In real applications, "deep copy"
         * behaviour depends on the complete
         * object graph and desired semantics.
         */
    }
}