package com.pvdev.javacore.day02;

public class VariablesDemo {

    private int instanceField;
    private boolean active;
    private String name;

    private static int staticField;

    public static void main(String[] args) {

        VariablesDemo demo = new VariablesDemo();

        demo.showDefaultFieldValues();
        demonstrateLocalVariable();
        demonstrateFinalVariable();
        demonstrateVar();
    }

    private void showDefaultFieldValues() {
        System.out.println("=== Default Field Values ===");

        System.out.println("instanceField = " + instanceField);
        System.out.println("active = " + active);
        System.out.println("name = " + name);
        System.out.println("staticField = " + staticField);

        System.out.println();
    }

    private static void demonstrateLocalVariable() {
        System.out.println("=== Local Variable ===");

        int localVariable;

        /*
         * This would NOT compile:
         *
         * System.out.println(localVariable);
         *
         * A local variable must be definitely assigned
         * before it is read.
         */

        localVariable = 10;

        System.out.println(
                "localVariable = " + localVariable
        );

        System.out.println();
    }

    private static void demonstrateFinalVariable() {
        System.out.println("=== final Variable ===");

        final int maxRetries = 3;

        System.out.println("maxRetries = " + maxRetries);

        /*
         * This would NOT compile:
         *
         * maxRetries = 5;
         */

        System.out.println();
    }

    private static void demonstrateVar() {
        System.out.println("=== var ===");

        var name = "Alice";
        var age = 27;
        var salary = 50_000.0;

        System.out.println(
                "name = " + name
                        + ", type = "
                        + name.getClass().getSimpleName()
        );

        System.out.println("age = " + age);
        System.out.println("salary = " + salary);

        /*
         * var does NOT mean dynamic typing.
         *
         * After:
         *
         * var age = 27;
         *
         * age is statically inferred as int.
         *
         * This would NOT compile:
         *
         * age = "twenty-seven";
         */
    }
}