package com.pvdev.javacore.day04;

public class ReferencePassingDemo {

    public static void main(String[] args) {
        demonstrateSharedObjectMutation();
        demonstrateReferenceReassignment();
        demonstrateMutationThenReassignment();
        demonstrateStringBehaviour();
        demonstrateReturnedReference();
    }

    private static void demonstrateSharedObjectMutation() {
        System.out.println(
                "=== Shared Object Mutation ==="
        );

        StringBuilder text =
                new StringBuilder("Java");

        System.out.println(
                "Before method: " + text
        );

        appendCore(text);

        System.out.println(
                "After method: " + text
        );

        /*
         * Output:
         *
         * Java Core
         *
         * Why?
         *
         * Java copied the reference value stored
         * in 'text' into the parameter 'builder'.
         *
         * Both references therefore refer to
         * the SAME StringBuilder object.
         *
         * append() mutates that shared object.
         */

        System.out.println();
    }

    private static void appendCore(
            StringBuilder builder
    ) {
        builder.append(" Core");

        System.out.println(
                "Inside method: " + builder
        );
    }

    private static void demonstrateReferenceReassignment() {
        System.out.println(
                "=== Reference Reassignment ==="
        );

        StringBuilder text =
                new StringBuilder("Java");

        System.out.println(
                "Before replace(): " + text
        );

        replace(text);

        System.out.println(
                "After replace(): " + text
        );

        /*
         * Output remains:
         *
         * Java
         *
         * Reassigning the method parameter does NOT
         * reassign the caller's variable.
         */

        System.out.println();
    }

    private static void replace(
            StringBuilder builder
    ) {
        System.out.println(
                "Inside replace() before reassignment: "
                        + builder
        );

        builder =
                new StringBuilder("Python");

        System.out.println(
                "Inside replace() after reassignment: "
                        + builder
        );
    }

    private static void demonstrateMutationThenReassignment() {
        System.out.println(
                "=== Mutation Then Reassignment ==="
        );

        StringBuilder text =
                new StringBuilder("Java");

        mutateThenReplace(text);

        System.out.println(
                "Caller sees: " + text
        );

        /*
         * Step 1:
         *
         * builder.append(" Core")
         *
         * mutates the shared original object.
         *
         *
         * Step 2:
         *
         * builder = new StringBuilder("Python")
         *
         * reassigns only the local parameter.
         *
         *
         * Therefore caller sees:
         *
         * Java Core
         *
         * NOT:
         *
         * Python
         */

        System.out.println();
    }

    private static void mutateThenReplace(
            StringBuilder builder
    ) {
        builder.append(" Core");

        System.out.println(
                "After mutation: " + builder
        );

        builder =
                new StringBuilder("Python");

        System.out.println(
                "After reassignment: " + builder
        );
    }

    private static void demonstrateStringBehaviour() {
        System.out.println(
                "=== String Parameter ==="
        );

        String language = "Java";

        System.out.println(
                "Before method: " + language
        );

        changeString(language);

        System.out.println(
                "After method: " + language
        );

        /*
         * Output remains:
         *
         * Java
         *
         * String is immutable.
         *
         * text + " Core" produces a new String.
         *
         * The local parameter is then reassigned
         * to refer to that new String.
         *
         * The caller's reference is unchanged.
         */

        System.out.println();
    }

    private static void changeString(String text) {
        text = text + " Core";

        System.out.println(
                "Inside method: " + text
        );
    }

    private static void demonstrateReturnedReference() {
        System.out.println(
                "=== Returning a New Reference ==="
        );

        String language = "Java";

        System.out.println(
                "Before: " + language
        );

        language = addCore(language);

        System.out.println(
                "After: " + language
        );
    }

    private static String addCore(String text) {
        return text + " Core";
    }
}