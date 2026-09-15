package com.pvdev.javacore.day02;

public class PrimitiveTypesDemo {

    public static void main(String[] args) {

        // Integer primitive types
        byte smallNumber = 100;
        short mediumNumber = 30_000;
        int population = 1_000_000;
        long largePopulation = 8_000_000_000L;

        // Floating-point primitive types
        float temperature = 23.5F;
        double price = 19.99;

        // Character primitive type
        char grade = 'A';

        // Boolean primitive type
        boolean active = true;

        System.out.println("=== Primitive Types ===");
        System.out.println("byte: " + smallNumber);
        System.out.println("short: " + mediumNumber);
        System.out.println("int: " + population);
        System.out.println("long: " + largePopulation);
        System.out.println("float: " + temperature);
        System.out.println("double: " + price);
        System.out.println("char: " + grade);
        System.out.println("boolean: " + active);

        System.out.println();

        demonstrateChar();
        demonstrateIntegerDivision();
        demonstrateFloatingPointPrecision();
    }

    private static void demonstrateChar() {
        System.out.println("=== char as an Integral Type ===");

        char letter = 'A';

        System.out.println("Character: " + letter);
        System.out.println("Numeric value: " + (int) letter);

        System.out.println();
    }

    private static void demonstrateIntegerDivision() {
        System.out.println("=== Integer Division ===");

        int integerResult = 5 / 2;
        double unexpectedResult = 5 / 2;
        double correctResult = 5.0 / 2;

        System.out.println("5 / 2 as int: " + integerResult);
        System.out.println("5 / 2 assigned to double: " + unexpectedResult);
        System.out.println("5.0 / 2: " + correctResult);

        System.out.println();
    }

    private static void demonstrateFloatingPointPrecision() {
        System.out.println("=== Floating-Point Precision ===");

        double result = 0.1 + 0.2;

        System.out.println("0.1 + 0.2 = " + result);
        System.out.println("0.1 + 0.2 == 0.3: " + (result == 0.3));
    }
}