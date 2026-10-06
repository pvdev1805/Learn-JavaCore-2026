package com.pvdev.javacore.day07;

public class InitializationDemo {

    public static void main(String[] args) {
        demonstrateStaticInitialization();
        demonstrateInstanceInitialization();
        demonstrateMultipleObjects();
    }

    private static void demonstrateStaticInitialization() {
        System.out.println(
                "=== Static Initialization ==="
        );

        System.out.println(
                "Environment: "
                        + ApplicationConfiguration
                        .environment
        );

        System.out.println(
                "Port: "
                        + ApplicationConfiguration
                        .port
        );

        /*
         * Referencing the class can trigger
         * class initialization if it has not
         * already occurred.
         *
         * Static field initializers and
         * static initialization blocks
         * participate in class initialization.
         *
         * Detailed JVM initialization rules
         * are outside Day 7 scope.
         */

        System.out.println();
    }

    private static void demonstrateInstanceInitialization() {
        System.out.println(
                "=== Instance Initialization ==="
        );

        new ExampleObject("First");

        /*
         * Simplified order within this class:
         *
         * 1. Instance field initialization
         * 2. Instance initializer block
         * 3. Constructor body
         *
         * Superclass initialization happens
         * before subclass instance initialization,
         * but inheritance is covered later.
         */

        System.out.println();
    }

    private static void demonstrateMultipleObjects() {
        System.out.println(
                "=== Multiple Objects ==="
        );

        ExampleObject first =
                new ExampleObject("Alice");

        System.out.println();

        ExampleObject second =
                new ExampleObject("Bob");

        System.out.println();

        System.out.println(
                "First name: "
                        + first.name
        );

        System.out.println(
                "Second name: "
                        + second.name
        );

        /*
         * The instance initializer executes
         * for each new object.
         *
         * Static initialization is associated
         * with class initialization rather than
         * every object creation.
         */

        System.out.println();
    }
}

class ApplicationConfiguration {

    static String environment =
            initializeEnvironment();

    static int port;

    static {
        System.out.println(
                "Static initialization block"
        );

        port = 8080;
    }

    private static String initializeEnvironment() {
        System.out.println(
                "Static field initializer"
        );

        return "development";
    }
}

class ExampleObject {

    String status =
            initializeStatus();

    String name;

    {
        System.out.println(
                "Instance initializer block"
        );
    }

    ExampleObject(String name) {
        System.out.println(
                "Constructor body"
        );

        this.name = name;
    }

    private String initializeStatus() {
        System.out.println(
                "Instance field initializer"
        );

        return "NEW";
    }
}