package com.pvdev.javacore.day08;

import java.util.Arrays;

public class DefensiveCopyDemo {

    public static void main(String[] args) {
        demonstrateReferenceLeak();
        demonstrateDefensiveCopyOnOutput();
        demonstrateInputReferenceLeak();
        demonstrateDefensiveCopyOnInputAndOutput();
        demonstrateShallowCopyLimitation();
    }

    private static void demonstrateReferenceLeak() {
        System.out.println(
                "=== Mutable Reference Leak ==="
        );

        UnsafeScores scores =
                new UnsafeScores(
                        new int[]{
                                10,
                                20,
                                30
                        }
                );

        int[] exposed =
                scores.getScores();

        exposed[0] = 999;

        System.out.println(
                "Internal values: "
                        + Arrays.toString(
                        scores.getScores()
                )
        );

        /*
         * Output:
         *
         * [999, 20, 30]
         *
         * The private field did not prevent
         * modification because the getter
         * returned the same mutable array.
         */

        System.out.println();
    }

    private static void demonstrateDefensiveCopyOnOutput() {
        System.out.println(
                "=== Defensive Copy on Output ==="
        );

        OutputProtectedScores scores =
                new OutputProtectedScores();

        int[] returned =
                scores.getScores();

        returned[0] = 999;

        System.out.println(
                "Modified returned array: "
                        + Arrays.toString(
                        returned
                )
        );

        System.out.println(
                "Internal values: "
                        + Arrays.toString(
                        scores.getScores()
                )
        );

        /*
         * Modifying returned does not modify
         * the internal array because getScores()
         * returns a clone.
         */

        System.out.println();
    }

    private static void demonstrateInputReferenceLeak() {
        System.out.println(
                "=== Input Reference Leak ==="
        );

        int[] original =
                {10, 20, 30};

        UnsafeInputScores scores =
                new UnsafeInputScores(
                        original
                );

        /*
         * External code still owns
         * the original reference.
         */
        original[0] = 999;

        System.out.println(
                "Internal values: "
                        + Arrays.toString(
                        scores.getScores()
                )
        );

        /*
         * Even if the field is private,
         * the caller can mutate the same array
         * through its original reference.
         */

        System.out.println();
    }

    private static void demonstrateDefensiveCopyOnInputAndOutput() {
        System.out.println(
                "=== Defensive Copy on Both Boundaries ==="
        );

        int[] original =
                {10, 20, 30};

        SafeScores scores =
                new SafeScores(
                        original
                );

        /*
         * Attempt 1:
         * mutate constructor input.
         */
        original[0] = 999;

        System.out.println(
                "After changing original: "
                        + Arrays.toString(
                        scores.getScores()
                )
        );

        /*
         * Attempt 2:
         * mutate getter result.
         */
        int[] returned =
                scores.getScores();

        returned[1] = 888;

        System.out.println(
                "After changing returned copy: "
                        + Arrays.toString(
                        scores.getScores()
                )
        );

        /*
         * Internal state remains:
         *
         * [10, 20, 30]
         */

        System.out.println();
    }

    private static void demonstrateShallowCopyLimitation() {
        System.out.println(
                "=== Shallow Copy Limitation ==="
        );

        StringBuilder[] original = {
                new StringBuilder(
                        "Java"
                ),
                new StringBuilder(
                        "Python"
                )
        };

        StringBuilder[] copy =
                original.clone();

        System.out.println(
                "Same outer array: "
                        + (original == copy)
        );

        System.out.println(
                "Same first element object: "
                        + (
                        original[0]
                                == copy[0]
                )
        );

        copy[0].append(
                " Core"
        );

        System.out.println(
                "Original first element: "
                        + original[0]
        );

        System.out.println(
                "Copied first element: "
                        + copy[0]
        );

        /*
         * clone() created a new array,
         * but both arrays contain references
         * to the same StringBuilder objects.
         *
         * Therefore this is a shallow copy.
         */

        System.out.println();
    }
}

class UnsafeScores {

    private int[] scores;

    UnsafeScores(int[] scores) {
        this.scores = scores;
    }

    public int[] getScores() {
        return scores;
    }
}

class OutputProtectedScores {

    private int[] scores =
            {10, 20, 30};

    public int[] getScores() {
        return scores.clone();
    }
}

class UnsafeInputScores {

    private int[] scores;

    UnsafeInputScores(int[] scores) {
        /*
         * Dangerous:
         *
         * The caller and this object now
         * share the same array.
         */
        this.scores = scores;
    }

    public int[] getScores() {
        /*
         * Copying output does NOT repair
         * the alias that was already created
         * through constructor input.
         */
        return scores.clone();
    }
}

class SafeScores {

    private int[] scores;

    SafeScores(int[] scores) {
        if (scores == null) {
            throw new IllegalArgumentException(
                    "Scores cannot be null"
            );
        }

        /*
         * Defensive copy on input.
         */
        this.scores =
                scores.clone();
    }

    public int[] getScores() {
        /*
         * Defensive copy on output.
         */
        return scores.clone();
    }
}