package com.pvdev.javacore.day07;

public class ConstructorChainingDemo {

    public static void main(String[] args) {
        demonstrateConstructorChaining();
        demonstrateExecutionOrder();
        demonstrateSingleObject();
    }

    private static void demonstrateConstructorChaining() {
        System.out.println(
                "=== Constructor Chaining ==="
        );

        User first =
                new User();

        User second =
                new User("Alice");

        User third =
                new User(
                        "Bob",
                        27
                );

        System.out.println(
                "\nFirst:"
        );

        first.printDetails();

        System.out.println(
                "\nSecond:"
        );

        second.printDetails();

        System.out.println(
                "\nThird:"
        );

        third.printDetails();

        System.out.println();
    }

    private static void demonstrateExecutionOrder() {
        System.out.println(
                "=== Constructor Execution Order ==="
        );

        new Order();

        /*
         * Expected output:
         *
         * Order(String, double)
         * Order(String)
         * Order()
         *
         * Why?
         *
         * Order()
         *      |
         *      v
         * Order("UNKNOWN")
         *      |
         *      v
         * Order("UNKNOWN", 0.0)
         *
         * The most deeply chained constructor
         * executes its body first.
         *
         * Control then returns to the previous
         * constructor.
         */

        System.out.println();
    }

    private static void demonstrateSingleObject() {
        System.out.println(
                "=== Chaining Initializes One Object ==="
        );

        Profile profile =
                new Profile();

        profile.printDetails();

        /*
         * Profile()
         *
         * chains to:
         *
         * Profile("Guest")
         *
         * which chains to:
         *
         * Profile("Guest", false)
         *
         * These constructor calls initialize
         * ONE Profile object.
         *
         * They do not create three objects.
         */

        System.out.println();
    }
}

class User {

    String name;
    int age;

    User() {
        this("Unknown", 0);
    }

    User(String name) {
        this(name, 0);
    }

    User(
            String name,
            int age
    ) {
        this.name = name;
        this.age = age;
    }

    void printDetails() {
        System.out.println(
                "Name: " + name
        );

        System.out.println(
                "Age: " + age
        );
    }
}

class Order {

    String orderNumber;
    double total;

    Order() {
        this("UNKNOWN");

        System.out.println(
                "Order()"
        );
    }

    Order(String orderNumber) {
        this(
                orderNumber,
                0.0
        );

        System.out.println(
                "Order(String)"
        );
    }

    Order(
            String orderNumber,
            double total
    ) {
        this.orderNumber =
                orderNumber;

        this.total =
                total;

        System.out.println(
                "Order(String, double)"
        );
    }
}

class Profile {

    String username;
    boolean active;

    Profile() {
        this("Guest");
    }

    Profile(String username) {
        this(
                username,
                false
        );
    }

    Profile(
            String username,
            boolean active
    ) {
        this.username =
                username;

        this.active =
                active;
    }

    void printDetails() {
        System.out.println(
                "Username: " + username
        );

        System.out.println(
                "Active: " + active
        );
    }
}