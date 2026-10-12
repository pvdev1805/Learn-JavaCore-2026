package com.pvdev.javacore.day08;

public class EncapsulationBasicsDemo {

    public static void main(String[] args) {
        demonstratePoorEncapsulation();
        demonstrateControlledEncapsulation();
        demonstrateInvariantProtection();
    }

    private static void demonstratePoorEncapsulation() {
        System.out.println(
                "=== Poor Encapsulation ==="
        );

        PoorlyDesignedProduct product =
                new PoorlyDesignedProduct();

        /*
         * External code can directly modify
         * the object's internal state.
         */
        product.name = "Laptop";
        product.price = 1_500.0;

        System.out.println(
                "Product: " + product.name
        );

        System.out.println(
                "Price: $" + product.price
        );

        /*
         * Nothing prevents this:
         */
        product.price = -10_000.0;

        System.out.println(
                "Invalid price: $"
                        + product.price
        );

        System.out.println();
    }

    private static void demonstrateControlledEncapsulation() {
        System.out.println(
                "=== Controlled Encapsulation ==="
        );

        Product product =
                new Product(
                        "Laptop",
                        1_500.0
                );

        System.out.println(
                "Product: "
                        + product.getName()
        );

        System.out.println(
                "Price: $"
                        + product.getPrice()
        );

        product.changePrice(1_299.99);

        System.out.println(
                "Updated price: $"
                        + product.getPrice()
        );

        System.out.println();
    }

    private static void demonstrateInvariantProtection() {
        System.out.println(
                "=== Invariant Protection ==="
        );

        Product product =
                new Product(
                        "Keyboard",
                        120.0
                );

        /*
         * The invariant is:
         *
         * price >= 0
         */

        try {
            product.changePrice(-50.0);
        } catch (
                IllegalArgumentException exception
        ) {
            System.out.println(
                    "Rejected: "
                            + exception.getMessage()
            );
        }

        System.out.println(
                "Price after rejected change: $"
                        + product.getPrice()
        );

        /*
         * The object remains in a valid state.
         */

        System.out.println();
    }
}

/*
 * Poor design for demonstration purposes.
 *
 * External code can directly manipulate
 * every field.
 */
class PoorlyDesignedProduct {

    public String name;
    public double price;
}

class Product {

    private String name;
    private double price;

    Product(
            String name,
            double price
    ) {
        validateName(name);
        validatePrice(price);

        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void rename(String newName) {
        validateName(newName);
        this.name = newName;
    }

    public void changePrice(
            double newPrice
    ) {
        validatePrice(newPrice);
        this.price = newPrice;
    }

    private void validateName(
            String name
    ) {
        if (
                name == null
                        || name.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Product name cannot be blank"
            );
        }
    }

    private void validatePrice(
            double price
    ) {
        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative"
            );
        }
    }
}