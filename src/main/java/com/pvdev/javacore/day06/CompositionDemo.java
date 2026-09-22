package com.pvdev.javacore.day06;

public class CompositionDemo {

    public static void main(String[] args) {
        demonstratePersonAndAddress();
        demonstrateCarAndEngine();
        demonstrateObjectGraph();
        demonstrateSharedObjectReference();
    }

    private static void demonstratePersonAndAddress() {
        System.out.println(
                "=== Person and Address ==="
        );

        Address address =
                new Address();

        address.street =
                "123 Example Street";

        address.city =
                "Brisbane";

        address.state =
                "Queensland";

        PersonProfile person =
                new PersonProfile();

        person.name = "Alice";
        person.address = address;

        person.printDetails();

        /*
         * PersonProfile contains a reference
         * to an Address object.
         *
         * Conceptually:
         *
         * PersonProfile has an Address.
         */

        System.out.println();
    }

    private static void demonstrateCarAndEngine() {
        System.out.println(
                "=== Car and Engine ==="
        );

        Engine engine =
                new Engine();

        engine.type = "Hybrid";

        Vehicle car =
                new Vehicle();

        car.brand = "Toyota";
        car.engine = engine;

        car.start();

        /*
         * Vehicle delegates part of its behaviour
         * to the Engine object.
         *
         * This demonstrates basic object
         * composition and collaboration.
         */

        System.out.println();
    }

    private static void demonstrateObjectGraph() {
        System.out.println(
                "=== Object Graph ==="
        );

        Address address =
                new Address();

        address.street =
                "10 Java Street";

        address.city =
                "Brisbane";

        address.state =
                "Queensland";

        Customer customer =
                new Customer();

        customer.name = "Bob";
        customer.address = address;

        Order order =
                new Order();

        order.orderNumber = "ORD-1001";
        order.customer = customer;

        System.out.println(
                "Order: " + order.orderNumber
        );

        System.out.println(
                "Customer: "
                        + order.customer.name
        );

        System.out.println(
                "City: "
                        + order.customer.address.city
        );

        /*
         * Object graph:
         *
         * Order
         *   |
         *   v
         * Customer
         *   |
         *   v
         * Address
         */

        System.out.println();
    }

    private static void demonstrateSharedObjectReference() {
        System.out.println(
                "=== Shared Referenced Object ==="
        );

        Address sharedAddress =
                new Address();

        sharedAddress.street =
                "20 Shared Street";

        sharedAddress.city =
                "Brisbane";

        sharedAddress.state =
                "Queensland";

        PersonProfile first =
                new PersonProfile();

        first.name = "Alice";
        first.address = sharedAddress;

        PersonProfile second =
                new PersonProfile();

        second.name = "Bob";
        second.address = sharedAddress;

        System.out.println(
                "Before address change:"
        );

        System.out.println(
                first.name
                        + ": "
                        + first.address.city
        );

        System.out.println(
                second.name
                        + ": "
                        + second.address.city
        );

        second.address.city =
                "Toowoomba";

        System.out.println(
                "\nAfter changing the shared Address:"
        );

        System.out.println(
                first.name
                        + ": "
                        + first.address.city
        );

        System.out.println(
                second.name
                        + ": "
                        + second.address.city
        );

        /*
         * Both PersonProfile objects contain
         * references to the SAME Address object.
         *
         * Therefore mutation through one path
         * is observable through the other path.
         *
         * This is another example of aliasing.
         */

        System.out.println();
    }
}

class Address {

    String street;
    String city;
    String state;

    void printDetails() {
        System.out.println(
                street
                        + ", "
                        + city
                        + ", "
                        + state
        );
    }
}

class PersonProfile {

    String name;
    Address address;

    void printDetails() {
        System.out.println(
                "Name: " + name
        );

        System.out.print(
                "Address: "
        );

        if (address != null) {
            address.printDetails();
        } else {
            System.out.println(
                    "No address"
            );
        }
    }
}

class Engine {

    String type;
    boolean running;

    void start() {
        running = true;

        System.out.println(
                type + " engine started."
        );
    }

    void stop() {
        running = false;

        System.out.println(
                type + " engine stopped."
        );
    }
}

class Vehicle {

    String brand;
    Engine engine;

    void start() {
        System.out.println(
                "Starting " + brand + "..."
        );

        if (engine != null) {
            engine.start();
        } else {
            System.out.println(
                    "No engine available."
            );
        }
    }
}

class Customer {

    String name;
    Address address;
}

class Order {

    String orderNumber;
    Customer customer;
}