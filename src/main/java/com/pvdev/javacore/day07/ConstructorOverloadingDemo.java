package com.pvdev.javacore.day07;

public class ConstructorOverloadingDemo {

    public static void main(String[] args) {
        demonstrateDifferentArgumentCounts();
        demonstrateDifferentParameterTypes();
        demonstrateDifferentParameterOrder();
    }

    private static void demonstrateDifferentArgumentCounts() {
        System.out.println(
                "=== Different Argument Counts ==="
        );

        Product first =
                new Product();

        Product second =
                new Product("Laptop");

        Product third =
                new Product(
                        "Laptop",
                        1_499.99
                );

        first.printDetails();
        second.printDetails();
        third.printDetails();

        System.out.println();
    }

    private static void demonstrateDifferentParameterTypes() {
        System.out.println(
                "=== Different Parameter Types ==="
        );

        Identifier numeric =
                new Identifier(1001);

        Identifier text =
                new Identifier("USR-1001");

        numeric.printDetails();
        text.printDetails();

        System.out.println();
    }

    private static void demonstrateDifferentParameterOrder() {
        System.out.println(
                "=== Different Parameter Order ==="
        );

        Course first =
                new Course(
                        "Java Core",
                        30
                );

        Course second =
                new Course(
                        20,
                        "Data Structures"
                );

        first.printDetails();
        second.printDetails();

        /*
         * These constructors are valid overloads:
         *
         * Course(String, int)
         * Course(int, String)
         */

        System.out.println();
    }
}

class Product {

    String name;
    double price;

    Product() {
        name = "Unknown";
        price = 0.0;
    }

    Product(String name) {
        this.name = name;
        price = 0.0;
    }

    Product(
            String name,
            double price
    ) {
        this.name = name;
        this.price = price;
    }

    void printDetails() {
        System.out.println(
                "Product: " + name
        );

        System.out.println(
                "Price: $" + price
        );

        System.out.println();
    }

    /*
     * Invalid overload:
     *
     * Product(String productName) {
     * }
     *
     * Parameter names do not participate
     * in constructor signatures.
     */
}

class Identifier {

    String value;

    Identifier(int value) {
        this.value =
                "NUM-" + value;
    }

    Identifier(String value) {
        this.value = value;
    }

    void printDetails() {
        System.out.println(
                "Identifier: " + value
        );
    }
}

class Course {

    String title;
    int durationHours;

    Course(
            String title,
            int durationHours
    ) {
        this.title = title;
        this.durationHours =
                durationHours;
    }

    Course(
            int durationHours,
            String title
    ) {
        this.title = title;
        this.durationHours =
                durationHours;
    }

    void printDetails() {
        System.out.println(
                "Course: " + title
        );

        System.out.println(
                "Duration: "
                        + durationHours
                        + " hours"
        );

        System.out.println();
    }
}