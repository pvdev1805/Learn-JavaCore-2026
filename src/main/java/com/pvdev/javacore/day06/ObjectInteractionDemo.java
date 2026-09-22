package com.pvdev.javacore.day06;

public class ObjectInteractionDemo {

    public static void main(String[] args) {
        demonstrateSimpleInteraction();
        demonstrateObjectAsArgument();
        demonstrateStateChangeThroughInteraction();
    }

    private static void demonstrateSimpleInteraction() {
        System.out.println(
                "=== Simple Object Interaction ==="
        );

        Message message = new Message();

        message.content =
                "Welcome to Java Core Day 6!";

        ConsolePrinter printer =
                new ConsolePrinter();

        printer.print(message);

        /*
         * The ConsolePrinter object receives
         * a reference to a Message object
         * and accesses its state.
         */

        System.out.println();
    }

    private static void demonstrateObjectAsArgument() {
        System.out.println(
                "=== Object as Method Argument ==="
        );

        User user = new User();

        user.name = "Alice";
        user.active = false;

        UserService service =
                new UserService();

        System.out.println(
                "Before activation:"
        );

        user.printStatus();

        service.activate(user);

        System.out.println(
                "After activation:"
        );

        user.printStatus();

        /*
         * service.activate(user)
         *
         * passes the reference value by value.
         *
         * The service receives a reference
         * to the same User object and can
         * therefore mutate that object's state.
         */

        System.out.println();
    }

    private static void demonstrateStateChangeThroughInteraction() {
        System.out.println(
                "=== Object Collaboration ==="
        );

        BankAccount account =
                new BankAccount();

        account.owner = "Alice";
        account.balance = 1000.0;

        PaymentService paymentService =
                new PaymentService();

        account.printDetails();

        paymentService.processPayment(
                account,
                250.0
        );

        account.printDetails();

        /*
         * PaymentService collaborates with
         * BankAccount through its public
         * behaviour.
         *
         * Later, encapsulation will help us
         * design these responsibilities more
         * safely.
         */

        System.out.println();
    }
}

class Message {

    String content;
}

class ConsolePrinter {

    void print(Message message) {
        System.out.println(
                "Message: " + message.content
        );
    }
}

class User {

    String name;
    boolean active;

    void activate() {
        active = true;
    }

    void printStatus() {
        System.out.println(
                "User: " + name
        );

        System.out.println(
                "Active: " + active
        );
    }
}

class UserService {

    void activate(User user) {
        user.activate();
    }
}

class BankAccount {

    String owner;
    double balance;

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(
                    "Amount must be positive."
            );

            return;
        }

        if (amount > balance) {
            System.out.println(
                    "Insufficient balance."
            );

            return;
        }

        balance -= amount;
    }

    void printDetails() {
        System.out.println(
                "Owner: " + owner
        );

        System.out.println(
                "Balance: $" + balance
        );
    }
}

class PaymentService {

    void processPayment(
            BankAccount account,
            double amount
    ) {
        System.out.println(
                "Processing payment: $" + amount
        );

        account.withdraw(amount);
    }
}