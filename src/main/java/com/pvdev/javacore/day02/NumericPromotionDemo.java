package com.pvdev.javacore.day02;

public class NumericPromotionDemo {

    public static void main(String[] args) {

        demonstrateBytePromotion();
        demonstrateCharPromotion();
        demonstrateMixedTypePromotion();
        demonstrateCompoundAssignment();
    }

    private static void demonstrateBytePromotion() {
        System.out.println("=== byte Arithmetic Promotion ===");

        byte a = 10;
        byte b = 20;

        int result = a + b;

        System.out.println("a: " + a);
        System.out.println("b: " + b);
        System.out.println("a + b: " + result);

        byte castResult = (byte) (a + b);

        System.out.println("(byte) (a + b): " + castResult);

        System.out.println();
    }

    private static void demonstrateCharPromotion() {
        System.out.println("=== char Arithmetic Promotion ===");

        char letter = 'A';

        int nextValue = letter + 1;

        System.out.println("'A' numeric value: " + (int) letter);
        System.out.println("'A' + 1: " + nextValue);
        System.out.println("(char) ('A' + 1): " + (char) nextValue);

        System.out.println();
    }

    private static void demonstrateMixedTypePromotion() {
        System.out.println("=== Mixed Numeric Types ===");

        int integerValue = 10;
        long longValue = 20L;
        float floatValue = 2.5F;
        double doubleValue = 3.5;

        long result1 = integerValue + longValue;
        float result2 = longValue + floatValue;
        double result3 = floatValue + doubleValue;

        System.out.println("int + long -> long: " + result1);
        System.out.println("long + float -> float: " + result2);
        System.out.println("float + double -> double: " + result3);

        System.out.println();
    }

    private static void demonstrateCompoundAssignment() {
        System.out.println("=== Compound Assignment ===");

        byte value = 10;

        value += 5;

        System.out.println("After value += 5: " + value);

        /*
         * The following would NOT compile:
         *
         * value = value + 5;
         *
         * because value + 5 is promoted to int.
         */

        value = (byte) (value + 5);

        System.out.println("After explicit cast: " + value);
    }
}