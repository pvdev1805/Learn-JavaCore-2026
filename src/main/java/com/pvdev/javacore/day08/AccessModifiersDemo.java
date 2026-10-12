package com.pvdev.javacore.day08;

public class AccessModifiersDemo {

    public static void main(String[] args) {
        demonstrateAccessLevels();
        demonstratePackagePrivateAccess();
        demonstratePrivateAccess();
        demonstratePublicAccess();
        demonstratePrivateConstructor();
    }

    private static void demonstrateAccessLevels() {
        System.out.println(
                "=== Access Levels ==="
        );

        AccessExample example =
                new AccessExample();

        /*
         * public:
         * accessible here
         */
        System.out.println(
                "publicValue = "
                        + example.publicValue
        );

        /*
         * protected:
         *
         * Accessible here because both classes
         * are in the same package.
         */
        System.out.println(
                "protectedValue = "
                        + example.protectedValue
        );

        /*
         * package-private:
         *
         * Accessible here because both classes
         * are in the same package.
         */
        System.out.println(
                "packageValue = "
                        + example.packageValue
        );

        /*
         * This would NOT compile:
         *
         * System.out.println(
         *         example.privateValue
         * );
         *
         * privateValue can only be accessed
         * inside AccessExample itself.
         */

        example.printPrivateValue();

        System.out.println();
    }

    private static void demonstratePackagePrivateAccess() {
        System.out.println(
                "=== Package-Private Access ==="
        );

        PackageService service =
                new PackageService();

        service.performInternalOperation();

        /*
         * PackageService itself is also
         * package-private because it has
         * no explicit access modifier.
         */

        System.out.println();
    }

    private static void demonstratePrivateAccess() {
        System.out.println(
                "=== Private Access ==="
        );

        SecretHolder holder =
                new SecretHolder(
                        "Java Core"
                );

        /*
         * This does NOT compile:
         *
         * System.out.println(
         *         holder.secret
         * );
         */

        System.out.println(
                "Has expected secret: "
                        + holder.matches(
                        "Java Core"
                )
        );

        /*
         * Instead of exposing the secret,
         * the object exposes useful behaviour.
         */

        System.out.println();
    }

    private static void demonstratePublicAccess() {
        System.out.println(
                "=== Public API ==="
        );

        Calculator calculator =
                new Calculator();

        int result =
                calculator.add(
                        10,
                        20
                );

        System.out.println(
                "10 + 20 = " + result
        );

        /*
         * add() is intentionally part
         * of Calculator's public API.
         */

        System.out.println();
    }

    private static void demonstratePrivateConstructor() {
        System.out.println(
                "=== Private Constructor ==="
        );

        /*
         * This does NOT compile:
         *
         * Utility utility =
         *         new Utility();
         */

        System.out.println(
                Utility.formatName(
                        "alice"
                )
        );

        System.out.println();
    }
}

class AccessExample {

    public int publicValue = 10;

    protected int protectedValue = 20;

    int packageValue = 30;

    private int privateValue = 40;

    public void printPrivateValue() {
        System.out.println(
                "privateValue = "
                        + privateValue
        );
    }
}

class PackageService {

    void performInternalOperation() {
        System.out.println(
                "Package-level operation"
        );
    }
}

class SecretHolder {

    private String secret;

    SecretHolder(String secret) {
        this.secret = secret;
    }

    public boolean matches(
            String candidate
    ) {
        return secret.equals(candidate);
    }
}

class Calculator {

    public int add(
            int first,
            int second
    ) {
        return first + second;
    }
}

class Utility {

    private Utility() {
        /*
         * Prevent ordinary external
         * instantiation.
         */
    }

    public static String formatName(
            String name
    ) {
        if (
                name == null
                        || name.isBlank()
        ) {
            return "Unknown";
        }

        return name
                .substring(0, 1)
                .toUpperCase()
                + name
                .substring(1)
                .toLowerCase();
    }
}