package com.pvdev.javacore.day05;

import java.util.Arrays;
import java.util.Objects;

public class StringDemo {

    public static void main(String[] args) {
        demonstrateStringBasics();
        demonstrateImmutability();
        demonstrateReassignment();
        demonstrateStringPool();
        demonstrateEquality();
        demonstrateCommonMethods();
        demonstrateNullEmptyAndBlank();
        demonstrateStringAndCharArray();
        demonstrateSplitAndJoin();
        demonstrateParsing();
    }

    private static void demonstrateStringBasics() {
        System.out.println(
                "=== String Basics ==="
        );

        String language = "Java";

        char letter = 'J';
        String text = "J";

        System.out.println(
                "language = " + language
        );

        System.out.println(
                "language.length() = "
                        + language.length()
        );

        System.out.println(
                "char value = " + letter
        );

        System.out.println(
                "String value = " + text
        );

        /*
         * char is a primitive type.
         *
         * String is a reference type.
         */

        System.out.println();
    }

    private static void demonstrateImmutability() {
        System.out.println(
                "=== String Immutability ==="
        );

        String text = "Java";

        System.out.println(
                "Before concat(): " + text
        );

        text.concat(" Core");

        System.out.println(
                "After ignored concat(): " + text
        );

        text = text.concat(" Core");

        System.out.println(
                "After capturing result: " + text
        );

        /*
         * String objects are immutable.
         *
         * concat() does not modify the existing
         * String object.
         *
         * It returns a String result.
         */

        System.out.println();
    }

    private static void demonstrateReassignment() {
        System.out.println(
                "=== Reassignment Is Not Mutation ==="
        );

        String text = "Java";

        System.out.println(
                "Before reassignment: " + text
        );

        text = "Python";

        System.out.println(
                "After reassignment: " + text
        );

        /*
         * The String object "Java" was not
         * changed into "Python".
         *
         * The variable 'text' was simply
         * reassigned to another String reference.
         */

        System.out.println();
    }

    private static void demonstrateStringPool() {
        System.out.println(
                "=== String Pool ==="
        );

        String first = "Java";
        String second = "Java";

        String third =
                new String("Java");

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "first == third: "
                        + (first == third)
        );

        System.out.println(
                "first.equals(third): "
                        + first.equals(third)
        );

        /*
         * first and second refer to the same
         * interned literal String.
         *
         * third refers to a distinct String
         * object created by new.
         *
         * Never rely on == for general
         * String content comparison.
         */

        System.out.println();
    }

    private static void demonstrateEquality() {
        System.out.println(
                "=== String Equality ==="
        );

        String first = "Java";

        String second =
                new String("Java");

        String third = "java";

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "first.equals(second): "
                        + first.equals(second)
        );

        System.out.println(
                "first.equals(third): "
                        + first.equals(third)
        );

        System.out.println(
                "first.equalsIgnoreCase(third): "
                        + first.equalsIgnoreCase(third)
        );

        String nullable = null;

        System.out.println(
                "\"Java\".equals(nullable): "
                        + "Java".equals(nullable)
        );

        System.out.println(
                "Objects.equals(first, nullable): "
                        + Objects.equals(first, nullable)
        );

        System.out.println();
    }

    private static void demonstrateCommonMethods() {
        System.out.println(
                "=== Common String Methods ==="
        );

        String text = "Java Core";

        System.out.println(
                "text = " + text
        );

        System.out.println(
                "length(): " + text.length()
        );

        System.out.println(
                "charAt(0): " + text.charAt(0)
        );

        System.out.println(
                "substring(0, 4): "
                        + text.substring(0, 4)
        );

        System.out.println(
                "substring(5): "
                        + text.substring(5)
        );

        System.out.println(
                "contains(\"Core\"): "
                        + text.contains("Core")
        );

        System.out.println(
                "startsWith(\"Java\"): "
                        + text.startsWith("Java")
        );

        System.out.println(
                "endsWith(\"Core\"): "
                        + text.endsWith("Core")
        );

        System.out.println(
                "indexOf(\"Core\"): "
                        + text.indexOf("Core")
        );

        System.out.println(
                "indexOf(\"Python\"): "
                        + text.indexOf("Python")
        );

        System.out.println(
                "toUpperCase(): "
                        + text.toUpperCase()
        );

        System.out.println(
                "toLowerCase(): "
                        + text.toLowerCase()
        );

        String padded = "   Java   ";

        System.out.println(
                "trim(): ["
                        + padded.trim()
                        + "]"
        );

        System.out.println(
                "strip(): ["
                        + padded.strip()
                        + "]"
        );

        System.out.println();
    }

    private static void demonstrateNullEmptyAndBlank() {
        System.out.println(
                "=== null vs Empty vs Blank ==="
        );

        String nullText = null;
        String emptyText = "";
        String blankText = "   ";

        System.out.println(
                "nullText == null: "
                        + (nullText == null)
        );

        System.out.println(
                "emptyText.isEmpty(): "
                        + emptyText.isEmpty()
        );

        System.out.println(
                "emptyText.isBlank(): "
                        + emptyText.isBlank()
        );

        System.out.println(
                "blankText.isEmpty(): "
                        + blankText.isEmpty()
        );

        System.out.println(
                "blankText.isBlank(): "
                        + blankText.isBlank()
        );

        /*
         * DO NOT call:
         *
         * nullText.length();
         *
         * That would throw NullPointerException.
         */

        if (
                nullText != null
                        && !nullText.isEmpty()
        ) {
            System.out.println(nullText);
        }

        /*
         * Short-circuit evaluation prevents
         * nullText.isEmpty() from being evaluated
         * when nullText is null.
         */

        System.out.println();
    }

    private static void demonstrateStringAndCharArray() {
        System.out.println(
                "=== String and char[] ==="
        );

        String text = "Java";

        char[] characters =
                text.toCharArray();

        System.out.println(
                "char[]: "
                        + Arrays.toString(characters)
        );

        characters[0] = 'L';

        System.out.println(
                "Modified char[]: "
                        + Arrays.toString(characters)
        );

        System.out.println(
                "Original String: " + text
        );

        String newText =
                new String(characters);

        System.out.println(
                "New String: " + newText
        );

        /*
         * String and char[] are different objects.
         *
         * Modifying the char[] does not mutate
         * the original String.
         */

        System.out.println();
    }

    private static void demonstrateSplitAndJoin() {
        System.out.println(
                "=== split() and join() ==="
        );

        String languages =
                "Java,Python,C++";

        String[] parts =
                languages.split(",");

        System.out.println(
                "Split: "
                        + Arrays.toString(parts)
        );

        String joined =
                String.join(
                        " | ",
                        parts
                );

        System.out.println(
                "Joined: " + joined
        );

        System.out.println();
    }

    private static void demonstrateParsing() {
        System.out.println(
                "=== Parsing ==="
        );

        String integerText = "123";
        String doubleText = "19.99";

        int integerValue =
                Integer.parseInt(integerText);

        double doubleValue =
                Double.parseDouble(doubleText);

        System.out.println(
                "Parsed int: "
                        + integerValue
        );

        System.out.println(
                "Parsed double: "
                        + doubleValue
        );

        String numberAsText =
                String.valueOf(456);

        System.out.println(
                "String.valueOf(456): "
                        + numberAsText
        );

        try {
            Integer.parseInt("Java");
        } catch (NumberFormatException exception) {
            System.out.println(
                    "Cannot parse \"Java\" as int: "
                            + exception.getClass()
                            .getSimpleName()
            );
        }

        /*
         * Parsing is NOT casting.
         *
         * This is invalid:
         *
         * int value = (int) "123";
         */

        System.out.println();
    }
}