package com.pvdev.javacore.day02;

public class OverflowDemo {

    public static void main(String[] args) {

        demonstrateIntOverflow();
        demonstrateByteOverflow();
        demonstrateExactArithmetic();
    }

    private static void demonstrateIntOverflow() {
        System.out.println("=== int Overflow ===");

        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;

        System.out.println("Integer.MAX_VALUE: " + max);
        System.out.println("MAX_VALUE + 1: " + (max + 1));

        System.out.println();

        System.out.println("Integer.MIN_VALUE: " + min);
        System.out.println("MIN_VALUE - 1: " + (min - 1));

        System.out.println();
    }

    private static void demonstrateByteOverflow() {
        System.out.println("=== byte Overflow Through Casting ===");

        int number = 127;

        byte valid = (byte) number;
        byte overflowed = (byte) (number + 1);

        System.out.println("127 -> byte: " + valid);
        System.out.println("128 -> byte: " + overflowed);

        System.out.println();
    }

    private static void demonstrateExactArithmetic() {
        System.out.println("=== Math.addExact ===");

        try {
            int result = Math.addExact(Integer.MAX_VALUE, 1);

            System.out.println(result);
        } catch (ArithmeticException exception) {
            System.out.println(
                    "Overflow detected: " + exception.getMessage()
            );
        }
    }
}