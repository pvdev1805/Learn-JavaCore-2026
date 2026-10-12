package com.pvdev.javacore.day08;

import java.util.Arrays;

public class FinalReferenceDemo {

    public static void main(String[] args) {
        demonstrateFinalPrimitive();
        demonstrateFinalImmutableReference();
        demonstrateFinalMutableReference();
        demonstratePrivateFinalArray();
        demonstrateEncapsulationWithFinal();
    }

    private static void demonstrateFinalPrimitive() {
        System.out.println(
                "=== final Primitive ==="
        );

        final int maximumAttempts = 3;

        System.out.println(
                "Maximum attempts: "
                        + maximumAttempts
        );

        /*
         * This does NOT compile:
         *
         * maximumAttempts = 5;
         */

        System.out.println();
    }

    private static void demonstrateFinalImmutableReference() {
        System.out.println(
                "=== final String Reference ==="
        );

        final String language =
                "Java";

        System.out.println(
                "Language: " + language
        );

        /*
         * This does NOT compile:
         *
         * language = "Python";
         *
         * The reference cannot be reassigned.
         *
         * String itself is also immutable,
         * but that is a property of String,
         * not a consequence of final.
         */

        System.out.println();
    }

    private static void demonstrateFinalMutableReference() {
        System.out.println(
                "=== final Mutable Reference ==="
        );

        final StringBuilder builder =
                new StringBuilder(
                        "Java"
                );

        /*
         * The reference cannot be reassigned:
         *
         * builder =
         *         new StringBuilder("Python");
         *
         * But the referenced object
         * is still mutable.
         */

        builder.append(
                " Core"
        );

        System.out.println(
                builder
        );

        /*
         * Output:
         *
         * Java Core
         */

        System.out.println();
    }

    private static void demonstratePrivateFinalArray() {
        System.out.println(
                "=== private final Array ==="
        );

        Configuration configuration =
                new Configuration(
                        new String[]{
                                "Java",
                                "Spring",
                                "PostgreSQL"
                        }
                );

        String[] technologies =
                configuration
                        .getTechnologies();

        technologies[0] =
                "HACKED";

        System.out.println(
                "Returned array: "
                        + Arrays.toString(
                        technologies
                )
        );

        System.out.println(
                "Internal array: "
                        + Arrays.toString(
                        configuration
                                .getTechnologies()
                )
        );

        /*
         * final prevents the field reference
         * from being reassigned.
         *
         * Defensive copying protects the
         * mutable array contents from callers.
         */

        System.out.println();
    }

    private static void demonstrateEncapsulationWithFinal() {
        System.out.println(
                "=== Encapsulation with final ==="
        );

        Customer customer =
                new Customer(
                        "CUS-1001",
                        "Alice"
                );

        System.out.println(
                "Customer ID: "
                        + customer.getCustomerId()
        );

        System.out.println(
                "Name: "
                        + customer.getName()
        );

        customer.rename(
                "Alice Smith"
        );

        System.out.println(
                "Updated name: "
                        + customer.getName()
        );

        /*
         * customerId is stable after
         * construction.
         *
         * name is intentionally mutable,
         * but changes through controlled
         * behaviour.
         */

        System.out.println();
    }
}

class Configuration {

    private final String[] technologies;

    Configuration(
            String[] technologies
    ) {
        if (technologies == null) {
            throw new IllegalArgumentException(
                    "Technologies cannot be null"
            );
        }

        /*
         * final alone is not enough.
         *
         * Copy mutable constructor input.
         */
        this.technologies =
                technologies.clone();
    }

    public String[] getTechnologies() {
        /*
         * Do not expose the mutable
         * internal array.
         */
        return technologies.clone();
    }
}

class Customer {

    private final String customerId;

    private String name;

    Customer(
            String customerId,
            String name
    ) {
        validateCustomerId(
                customerId
        );

        validateName(name);

        this.customerId =
                customerId;

        this.name = name;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public void rename(
            String newName
    ) {
        validateName(newName);

        name = newName;
    }

    private void validateCustomerId(
            String customerId
    ) {
        if (
                customerId == null
                        || customerId.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Customer ID is required"
            );
        }
    }

    private void validateName(
            String name
    ) {
        if (
                name == null
                        || name.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Customer name is required"
            );
        }
    }
}