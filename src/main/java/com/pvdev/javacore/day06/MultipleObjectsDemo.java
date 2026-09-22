package com.pvdev.javacore.day06;

public class MultipleObjectsDemo {

    public static void main(String[] args) {
        demonstrateMultipleObjects();
        demonstrateIndependentState();
        demonstrateSameStateDifferentIdentity();
        demonstrateSameObject();
        demonstrateReferenceReassignment();
    }

    private static void demonstrateMultipleObjects() {
        System.out.println(
                "=== Multiple Objects ==="
        );

        Student first = new Student();
        Student second = new Student();

        first.name = "Alice";
        first.age = 21;

        second.name = "Bob";
        second.age = 23;

        first.printDetails();
        second.printDetails();

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        /*
         * Both objects were created from
         * the Student class.
         *
         * However, they are two separate objects.
         */

        System.out.println();
    }

    private static void demonstrateIndependentState() {
        System.out.println(
                "=== Independent Object State ==="
        );

        Student first = new Student();
        Student second = new Student();

        first.name = "Alice";
        first.age = 20;

        second.name = "Bob";
        second.age = 25;

        first.haveBirthday();

        System.out.println(
                "First student's age: "
                        + first.age
        );

        System.out.println(
                "Second student's age: "
                        + second.age
        );

        /*
         * Calling haveBirthday() on first
         * changes first's state.
         *
         * It does not automatically change
         * second's state.
         */

        System.out.println();
    }

    private static void demonstrateSameStateDifferentIdentity() {
        System.out.println(
                "=== Same State, Different Identity ==="
        );

        Student first = new Student();
        Student second = new Student();

        first.name = "Alice";
        first.age = 21;

        second.name = "Alice";
        second.age = 21;

        System.out.println(
                "First:"
        );

        first.printDetails();

        System.out.println(
                "Second:"
        );

        second.printDetails();

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        /*
         * The two objects currently contain
         * equivalent field values.
         *
         * However, they are still different
         * objects with different identities.
         *
         * == checks reference identity.
         *
         * Logical equality with equals()
         * will be studied on Day 13.
         */

        System.out.println();
    }

    private static void demonstrateSameObject() {
        System.out.println(
                "=== Two References, One Object ==="
        );

        Student first = new Student();

        first.name = "Alice";
        first.age = 21;

        Student second = first;

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        second.name = "Updated Alice";

        System.out.println(
                "first.name = " + first.name
        );

        System.out.println(
                "second.name = " + second.name
        );

        /*
         * No second Student object was created.
         *
         * The reference value stored in first
         * was copied into second.
         *
         * Both variables refer to the same object.
         */

        System.out.println();
    }

    private static void demonstrateReferenceReassignment() {
        System.out.println(
                "=== Reference Reassignment ==="
        );

        Student first = new Student();

        first.name = "Alice";
        first.age = 21;

        Student second = first;

        System.out.println(
                "Before reassignment:"
        );

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        second = new Student();

        second.name = "Bob";
        second.age = 25;

        System.out.println(
                "\nAfter reassignment:"
        );

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "\nFirst object:"
        );

        first.printDetails();

        System.out.println(
                "Second object:"
        );

        second.printDetails();

        /*
         * Reassigning second changes only
         * the reference value stored in second.
         *
         * first continues to refer to
         * the original Student object.
         */

        System.out.println();
    }
}

class Student {

    String name;
    int age;

    void haveBirthday() {
        age++;
    }

    void printDetails() {
        System.out.println(
                "Name: " + name
        );

        System.out.println(
                "Age: " + age
        );

        System.out.println();
    }
}