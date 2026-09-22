package com.pvdev.javacore.day06;

public class ReferenceSemanticsDemo {

    public static void main(String[] args) {
        demonstrateReferenceAssignment();
        demonstrateMutationThroughAlias();
        demonstratePassByValue();
        demonstrateParameterReassignment();
        demonstrateReturningObject();
        demonstrateNullAssignment();
    }

    private static void demonstrateReferenceAssignment() {
        System.out.println(
                "=== Reference Assignment ==="
        );

        Person first = new Person();

        first.name = "Alice";

        Person second = first;

        System.out.println(
                "first == second: "
                        + (first == second)
        );

        System.out.println(
                "first.name = " + first.name
        );

        System.out.println(
                "second.name = " + second.name
        );

        /*
         * second = first
         *
         * copies the reference value.
         *
         * It does NOT copy the Person object.
         */

        System.out.println();
    }

    private static void demonstrateMutationThroughAlias() {
        System.out.println(
                "=== Mutation Through an Alias ==="
        );

        Person first = new Person();

        first.name = "Alice";
        first.age = 27;

        Person second = first;

        second.name = "Bob";
        second.age = 30;

        System.out.println(
                "Access through first:"
        );

        first.printDetails();

        System.out.println(
                "Access through second:"
        );

        second.printDetails();

        /*
         * Both variables refer to the same object.
         *
         * Therefore mutation through second
         * is observable through first.
         */

        System.out.println();
    }

    private static void demonstratePassByValue() {
        System.out.println(
                "=== Pass-by-Value: Object Mutation ==="
        );

        Person user = new Person();

        user.name = "Alice";
        user.age = 27;

        System.out.println(
                "Before rename():"
        );

        user.printDetails();

        rename(user);

        System.out.println(
                "After rename():"
        );

        user.printDetails();

        /*
         * Java copies the reference value
         * stored in user into the parameter.
         *
         * The caller variable and method parameter
         * are different variables.
         *
         * However, both initially refer
         * to the same Person object.
         *
         * Therefore rename() can mutate
         * that shared object.
         */

        System.out.println();
    }

    private static void rename(Person person) {
        person.name = "Bob";

        System.out.println(
                "Inside rename():"
        );

        person.printDetails();
    }

    private static void demonstrateParameterReassignment() {
        System.out.println(
                "=== Pass-by-Value: Parameter Reassignment ==="
        );

        Person user = new Person();

        user.name = "Alice";
        user.age = 27;

        System.out.println(
                "Before replace():"
        );

        user.printDetails();

        replace(user);

        System.out.println(
                "After replace():"
        );

        user.printDetails();

        /*
         * Output still shows:
         *
         * Alice
         * 27
         *
         * replace() reassigns only its local
         * parameter variable.
         *
         * It cannot reassign the caller's
         * user variable.
         */

        System.out.println();
    }

    private static void replace(Person person) {
        person = new Person();

        person.name = "Charlie";
        person.age = 40;

        System.out.println(
                "Inside replace():"
        );

        person.printDetails();

        /*
         * person now refers to a different object.
         *
         * The caller's variable was not changed.
         */
    }

    private static void demonstrateReturningObject() {
        System.out.println(
                "=== Returning an Object Reference ==="
        );

        Person person = createPerson();

        person.printDetails();

        /*
         * createPerson() returns a reference
         * to the created Person object.
         */

        System.out.println();
    }

    private static Person createPerson() {
        Person person = new Person();

        person.name = "David";
        person.age = 35;

        return person;
    }

    private static void demonstrateNullAssignment() {
        System.out.println(
                "=== Assigning null ==="
        );

        Person person = new Person();

        person.name = "Alice";

        Person alias = person;

        System.out.println(
                "Before person = null:"
        );

        System.out.println(
                "person == null: "
                        + (person == null)
        );

        System.out.println(
                "alias == null: "
                        + (alias == null)
        );

        person = null;

        System.out.println(
                "\nAfter person = null:"
        );

        System.out.println(
                "person == null: "
                        + (person == null)
        );

        System.out.println(
                "alias == null: "
                        + (alias == null)
        );

        System.out.println(
                "alias.name = " + alias.name
        );

        /*
         * Assigning null to person does NOT
         * destroy the Person object.
         *
         * alias still refers to that object.
         *
         * Therefore the object remains reachable.
         */

        System.out.println();
    }
}

class Person {

    String name;
    int age;

    void printDetails() {
        System.out.println(
                "Name: " + name
        );

        System.out.println(
                "Age: " + age
        );
    }
}