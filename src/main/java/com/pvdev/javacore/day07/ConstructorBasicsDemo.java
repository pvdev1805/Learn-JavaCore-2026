package com.pvdev.javacore.day07;

public class ConstructorBasicsDemo {

    public static void main(String[] args) {
        demonstrateParameterizedConstructor();
        demonstrateNoArgumentConstructor();
        demonstrateCompilerProvidedDefaultConstructor();
        demonstrateConstructorValidation();
    }

    private static void demonstrateParameterizedConstructor() {
        System.out.println(
                "=== Parameterized Constructor ==="
        );

        Student student =
                new Student("Alice", 21);

        student.printDetails();

        /*
         * new Student("Alice", 21)
         *
         * creates a Student object and invokes
         * the matching constructor.
         *
         * The constructor initializes:
         *
         * name = "Alice"
         * age  = 21
         */

        System.out.println();
    }

    private static void demonstrateNoArgumentConstructor() {
        System.out.println(
                "=== No-Argument Constructor ==="
        );

        Book book = new Book();

        book.printDetails();

        /*
         * Book explicitly declares:
         *
         * Book() { ... }
         *
         * Therefore this is a manually declared
         * no-argument constructor.
         *
         * It is NOT the compiler-provided
         * default constructor.
         */

        System.out.println();
    }

    private static void demonstrateCompilerProvidedDefaultConstructor() {
        System.out.println(
                "=== Compiler-Provided Default Constructor ==="
        );

        EmptyExample example =
                new EmptyExample();

        System.out.println(
                "Object created: "
                        + (example != null)
        );

        /*
         * EmptyExample declares no constructor.
         *
         * Therefore the compiler provides
         * a default constructor.
         *
         * Conceptually:
         *
         * EmptyExample() {
         *     super();
         * }
         */

        System.out.println();
    }

    private static void demonstrateConstructorValidation() {
        System.out.println(
                "=== Constructor Validation ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1001",
                        1_000.0
                );

        account.printDetails();

        /*
         * Uncommenting this would cause
         * IllegalArgumentException:
         *
         * BankAccount invalid =
         *         new BankAccount(
         *                 "ACC-1002",
         *                 -500.0
         *         );
         */

        System.out.println();
    }
}

class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void printDetails() {
        System.out.println(
                "Name: " + name
        );

        System.out.println(
                "Age: " + age
        );
    }
}

class Book {

    String title;
    int pages;

    Book() {
        title = "Untitled";
        pages = 0;
    }

    void printDetails() {
        System.out.println(
                "Title: " + title
        );

        System.out.println(
                "Pages: " + pages
        );
    }
}

/*
 * No constructor is explicitly declared.
 *
 * Therefore Java provides a default
 * constructor automatically.
 */
class EmptyExample {
}

class BankAccount {

    String accountNumber;
    double balance;

    BankAccount(
            String accountNumber,
            double balance
    ) {
        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative"
            );
        }

        this.accountNumber =
                accountNumber;

        this.balance =
                balance;
    }

    void printDetails() {
        System.out.println(
                "Account: " + accountNumber
        );

        System.out.println(
                "Balance: $" + balance
        );
    }
}