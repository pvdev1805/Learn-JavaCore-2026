package com.pvdev.javacore.day07;

public class StaticMembersDemo {

    public static void main(String[] args) {
        demonstrateStaticField();
        demonstrateInstanceVsStatic();
        demonstrateStaticMethod();
        demonstrateStaticMethodWithObject();
        demonstrateStaticFinalConstant();
    }

    private static void demonstrateStaticField() {
        System.out.println(
                "=== Static Field ==="
        );

        StudentRecord first =
                new StudentRecord("Alice");

        StudentRecord second =
                new StudentRecord("Bob");

        StudentRecord third =
                new StudentRecord("Charlie");

        first.printDetails();
        second.printDetails();
        third.printDetails();

        System.out.println(
                "Total students: "
                        + StudentRecord.studentCount
        );

        /*
         * studentCount belongs to the class.
         *
         * All constructor executions update
         * the same static field.
         */

        System.out.println();
    }

    private static void demonstrateInstanceVsStatic() {
        System.out.println(
                "=== Instance vs Static State ==="
        );

        Device first =
                new Device("Laptop");

        Device second =
                new Device("Phone");

        System.out.println(
                "First device: "
                        + first.name
        );

        System.out.println(
                "Second device: "
                        + second.name
        );

        System.out.println(
                "Manufacturer: "
                        + Device.manufacturer
        );

        /*
         * name
         * -> instance field
         *
         * manufacturer
         * -> static field
         */

        System.out.println(
                "\nChanging class-level manufacturer..."
        );

        Device.manufacturer =
                "Updated Technology Ltd.";

        first.printDetails();
        second.printDetails();

        /*
         * Both objects observe the updated
         * static field because it is shared
         * class-level state.
         */

        System.out.println();
    }

    private static void demonstrateStaticMethod() {
        System.out.println(
                "=== Static Method ==="
        );

        int first =
                MathHelper.square(5);

        int second =
                MathHelper.max(
                        10,
                        20
                );

        System.out.println(
                "square(5) = " + first
        );

        System.out.println(
                "max(10, 20) = " + second
        );

        /*
         * No MathHelper object is required.
         *
         * These methods do not depend on
         * the state of a particular
         * MathHelper instance.
         */

        System.out.println();
    }

    private static void demonstrateStaticMethodWithObject() {
        System.out.println(
                "=== Static Method Using an Object ==="
        );

        Customer customer =
                new Customer("Alice");

        CustomerPrinter.print(customer);

        /*
         * CustomerPrinter.print() is static.
         *
         * It has no implicit current Customer.
         *
         * However, it can access instance data
         * through the explicit reference:
         *
         * customer
         */

        System.out.println();
    }

    private static void demonstrateStaticFinalConstant() {
        System.out.println(
                "=== static final Constant ==="
        );

        System.out.println(
                "Maximum login attempts: "
                        + SecurityConfiguration
                        .MAX_LOGIN_ATTEMPTS
        );

        System.out.println(
                "Default timeout: "
                        + SecurityConfiguration
                        .DEFAULT_TIMEOUT_SECONDS
                        + " seconds"
        );

        /*
         * static
         * -> class-level
         *
         * final
         * -> cannot be reassigned after
         *    initialization
         */

        System.out.println();
    }
}

class StudentRecord {

    static int studentCount;

    String name;

    StudentRecord(String name) {
        this.name = name;

        StudentRecord.studentCount++;
    }

    void printDetails() {
        System.out.println(
                "Student: " + name
        );
    }
}

class Device {

    static String manufacturer =
            "Example Technology Pty Ltd.";

    String name;

    Device(String name) {
        this.name = name;
    }

    void printDetails() {
        System.out.println(
                "Device: " + name
        );

        System.out.println(
                "Manufacturer: "
                        + Device.manufacturer
        );

        System.out.println();
    }
}

class MathHelper {

    static int square(int number) {
        return number * number;
    }

    static int max(
            int first,
            int second
    ) {
        return first > second
                ? first
                : second;
    }
}

class Customer {

    String name;

    Customer(String name) {
        this.name = name;
    }
}

class CustomerPrinter {

    static void print(
            Customer customer
    ) {
        System.out.println(
                "Customer: "
                        + customer.name
        );
    }

    /*
     * This would NOT work:
     *
     * static void invalid() {
     *     System.out.println(this);
     * }
     *
     * A static method has no implicit
     * current object.
     */
}

class SecurityConfiguration {

    static final int MAX_LOGIN_ATTEMPTS =
            3;

    static final int DEFAULT_TIMEOUT_SECONDS =
            30;
}