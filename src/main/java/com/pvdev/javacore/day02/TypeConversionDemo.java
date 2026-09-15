package com.pvdev.javacore.day02;

public class TypeConversionDemo {

    public static void main(String[] args) {

        demonstrateWidening();
        demonstrateNarrowing();
        demonstrateDoubleToInt();
        demonstratePrecisionLoss();
    }

    private static void demonstrateWidening() {
        System.out.println("=== Widening Conversion ===");

        int intValue = 100;
        long longValue = intValue;
        double doubleValue = longValue;

        System.out.println("int: " + intValue);
        System.out.println("int -> long: " + longValue);
        System.out.println("long -> double: " + doubleValue);

        char letter = 'A';
        int charAsNumber = letter;

        System.out.println("char: " + letter);
        System.out.println("char -> int: " + charAsNumber);

        System.out.println();
    }

    private static void demonstrateNarrowing() {
        System.out.println("=== Narrowing Conversion ===");

        int safeValue = 100;
        byte safeByte = (byte) safeValue;

        System.out.println("100 as byte: " + safeByte);

        int unsafeValue = 130;
        byte overflowedByte = (byte) unsafeValue;

        System.out.println("130 as byte: " + overflowedByte);

        System.out.println();
    }

    private static void demonstrateDoubleToInt() {
        System.out.println("=== double -> int ===");

        double positive = 9.8;
        double negative = -9.8;

        int positiveResult = (int) positive;
        int negativeResult = (int) negative;

        System.out.println("9.8 -> int: " + positiveResult);
        System.out.println("-9.8 -> int: " + negativeResult);

        System.out.println();
    }

    private static void demonstratePrecisionLoss() {
        System.out.println("=== Widening Does Not Guarantee Exact Precision ===");

        int original = 16_777_217;
        float converted = original;

        System.out.println("Original int: " + original);
        System.out.println("Converted float: " + converted);
        System.out.println("Converted back to int: " + (int) converted);

        System.out.println(
                "Same after conversion: " + (original == (int) converted)
        );
    }
}