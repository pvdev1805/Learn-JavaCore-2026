package com.pvdev.javacore.day06;

public class ClassAndObjectDemo {

    public static void main(String[] args) {
        demonstrateObjectCreation();
        demonstrateDefaultFieldValues();
        demonstrateStateAndBehaviour();
        demonstrateReferenceVariable();
        demonstrateNullReference();
    }

    private static void demonstrateObjectCreation() {
        System.out.println(
                "=== Object Creation ==="
        );

        Car car = new Car();

        car.brand = "Toyota";
        car.model = "Corolla";
        car.speed = 0;

        System.out.println(
                "Brand: " + car.brand
        );

        System.out.println(
                "Model: " + car.model
        );

        System.out.println(
                "Speed: " + car.speed
        );

        /*
         * Car
         * -> class / reference type
         *
         * car
         * -> reference variable
         *
         * new Car()
         * -> creates a Car object
         *
         * The reference produced by new Car()
         * is assigned to car.
         */

        System.out.println();
    }

    private static void demonstrateDefaultFieldValues() {
        System.out.println(
                "=== Default Field Values ==="
        );

        Car car = new Car();

        System.out.println(
                "brand = " + car.brand
        );

        System.out.println(
                "model = " + car.model
        );

        System.out.println(
                "speed = " + car.speed
        );

        System.out.println(
                "electric = " + car.electric
        );

        /*
         * Instance fields receive default values.
         *
         * Reference field -> null
         * int             -> 0
         * boolean         -> false
         *
         * This differs from local variables,
         * which must be definitely assigned
         * before they are read.
         */

        System.out.println();
    }

    private static void demonstrateStateAndBehaviour() {
        System.out.println(
                "=== State and Behaviour ==="
        );

        Car car = new Car();

        car.brand = "Toyota";
        car.model = "Corolla";
        car.speed = 50;

        System.out.println(
                "Initial state:"
        );

        car.printDetails();

        car.accelerate();

        System.out.println(
                "\nAfter accelerate():"
        );

        car.printDetails();

        car.brake();

        System.out.println(
                "\nAfter brake():"
        );

        car.printDetails();

        /*
         * Fields represent object state.
         *
         * Instance methods represent behaviour
         * associated with the object.
         *
         * accelerate() and brake() modify
         * the state of this particular Car object.
         */

        System.out.println();
    }

    private static void demonstrateReferenceVariable() {
        System.out.println(
                "=== Reference Variable ==="
        );

        Car car = new Car();

        car.brand = "Honda";

        printCar(car);

        /*
         * The variable car is not the object itself.
         *
         * It stores a reference value that refers
         * to the Car object.
         */

        System.out.println();
    }

    private static void demonstrateNullReference() {
        System.out.println(
                "=== null Reference ==="
        );

        Car car = null;

        System.out.println(
                "car == null: " + (car == null)
        );

        /*
         * car currently does not refer
         * to a Car object.
         *
         * The following would throw
         * NullPointerException:
         *
         * car.accelerate();
         */

        if (car != null) {
            car.accelerate();
        } else {
            System.out.println(
                    "Cannot call an instance method "
                            + "through a null reference."
            );
        }

        System.out.println();
    }

    private static void printCar(Car car) {
        System.out.println(
                "Referenced car brand: " + car.brand
        );
    }
}

/*
 * A simple class used for Day 6.
 *
 * We intentionally keep the fields simple here.
 * Encapsulation with private fields and
 * getters/setters will be studied on Day 8.
 */
class Car {

    String brand;
    String model;
    int speed;
    boolean electric;

    void accelerate() {
        speed += 10;
    }

    void brake() {
        if (speed >= 10) {
            speed -= 10;
        } else {
            speed = 0;
        }
    }

    void printDetails() {
        System.out.println(
                "Brand: " + brand
        );

        System.out.println(
                "Model: " + model
        );

        System.out.println(
                "Speed: " + speed
        );

        System.out.println(
                "Electric: " + electric
        );
    }
}