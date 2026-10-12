package com.pvdev.javacore.day08;

public class GetterSetterDemo {

    public static void main(String[] args) {
        demonstrateControlledSetter();
        demonstrateNoSetter();
        demonstrateNoGetter();
        demonstrateDomainMethod();
    }

    private static void demonstrateControlledSetter() {
        System.out.println(
                "=== Controlled Setter ==="
        );

        Student student =
                new Student(
                        "Alice",
                        21
                );

        System.out.println(
                "Age: "
                        + student.getAge()
        );

        student.setAge(22);

        System.out.println(
                "Updated age: "
                        + student.getAge()
        );

        try {
            student.setAge(-10);
        } catch (
                IllegalArgumentException exception
        ) {
            System.out.println(
                    "Rejected: "
                            + exception.getMessage()
            );
        }

        System.out.println();
    }

    private static void demonstrateNoSetter() {
        System.out.println(
                "=== Not Every Field Needs a Setter ==="
        );

        User user =
                new User(
                        "USR-1001",
                        "Alice"
                );

        System.out.println(
                "ID: "
                        + user.getUserId()
        );

        System.out.println(
                "Display name: "
                        + user.getDisplayName()
        );

        user.changeDisplayName(
                "Alice Smith"
        );

        /*
         * userId has no setter because
         * changing it is not allowed
         * by this class design.
         */

        System.out.println(
                "Updated display name: "
                        + user.getDisplayName()
        );

        System.out.println();
    }

    private static void demonstrateNoGetter() {
        System.out.println(
                "=== Not Every Field Needs a Getter ==="
        );

        PasswordManager manager =
                new PasswordManager(
                        "java123"
                );

        /*
         * There is intentionally no:
         *
         * manager.getPassword()
         *
         * Callers only need to ask whether
         * a candidate matches.
         */

        System.out.println(
                "Correct password: "
                        + manager.verify(
                        "java123"
                )
        );

        System.out.println(
                "Wrong password: "
                        + manager.verify(
                        "python123"
                )
        );

        System.out.println();
    }

    private static void demonstrateDomainMethod() {
        System.out.println(
                "=== Domain Method vs Generic Setter ==="
        );

        Light light =
                new Light();

        System.out.println(
                "Initially on: "
                        + light.isOn()
        );

        light.turnOn();

        System.out.println(
                "After turnOn(): "
                        + light.isOn()
        );

        light.turnOff();

        System.out.println(
                "After turnOff(): "
                        + light.isOn()
        );

        /*
         * Instead of:
         *
         * light.setOn(true);
         *
         * the API exposes meaningful
         * operations:
         *
         * turnOn()
         * turnOff()
         */

        System.out.println();
    }
}

class Student {

    private String name;
    private int age;

    Student(
            String name,
            int age
    ) {
        this.name = name;
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {

        if (age < 0) {
            throw new IllegalArgumentException(
                    "Age cannot be negative"
            );
        }

        this.age = age;
    }
}

class User {

    private final String userId;

    private String displayName;

    User(
            String userId,
            String displayName
    ) {
        if (
                userId == null
                        || userId.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "User ID is required"
            );
        }

        this.userId = userId;

        changeDisplayName(
                displayName
        );
    }

    public String getUserId() {
        return userId;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void changeDisplayName(
            String newDisplayName
    ) {
        if (
                newDisplayName == null
                        || newDisplayName.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Display name is required"
            );
        }

        this.displayName =
                newDisplayName;
    }
}

class PasswordManager {

    /*
     * Simplified learning example only.
     *
     * Real applications should never store
     * passwords as plain text.
     */
    private String password;

    PasswordManager(String password) {
        this.password = password;
    }

    public boolean verify(
            String candidate
    ) {
        return password.equals(
                candidate
        );
    }
}

class Light {

    private boolean on;

    public void turnOn() {
        on = true;
    }

    public void turnOff() {
        on = false;
    }

    public boolean isOn() {
        return on;
    }
}