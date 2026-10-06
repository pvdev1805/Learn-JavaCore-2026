package com.pvdev.javacore.day07;

public class ThisKeywordDemo {

    public static void main(String[] args) {
        demonstrateFieldShadowing();
        demonstrateExplicitThis();
        demonstrateMethodInvocation();
        demonstratePassingThis();
        demonstrateReturningThis();
    }

    private static void demonstrateFieldShadowing() {
        System.out.println(
                "=== Field Shadowing ==="
        );

        Employee employee =
                new Employee(
                        "Alice",
                        27
                );

        employee.printDetails();

        /*
         * Constructor:
         *
         * this.name = name;
         *
         * this.name
         * -> instance field
         *
         * name
         * -> constructor parameter
         */

        System.out.println();
    }

    private static void demonstrateExplicitThis() {
        System.out.println(
                "=== Explicit this ==="
        );

        Counter counter =
                new Counter();

        counter.increment();
        counter.increment();

        counter.printValue();

        /*
         * Inside Counter:
         *
         * this.value++
         *
         * and:
         *
         * value++
         *
         * would mean the same thing here
         * because there is no local variable
         * shadowing value.
         */

        System.out.println();
    }

    private static void demonstrateMethodInvocation() {
        System.out.println(
                "=== Calling Methods with this ==="
        );

        Printer printer =
                new Printer();

        printer.printReport();

        /*
         * Inside printReport():
         *
         * this.printHeader();
         * this.printBody();
         *
         * explicitly invoke methods
         * on the current Printer object.
         */

        System.out.println();
    }

    private static void demonstratePassingThis() {
        System.out.println(
                "=== Passing this ==="
        );

        Member member =
                new Member("Bob");

        RegistrationService service =
                new RegistrationService();

        member.register(service);

        /*
         * member.register(service)
         *
         * Inside Member.register():
         *
         * service.register(this);
         *
         * this refers to the current
         * Member object.
         */

        System.out.println();
    }

    private static void demonstrateReturningThis() {
        System.out.println(
                "=== Returning this ==="
        );

        Score score =
                new Score();

        score
                .add(10)
                .add(20)
                .add(5);

        score.print();

        /*
         * add() returns this.
         *
         * Therefore each call returns
         * the same Score object and allows
         * another method call to follow.
         *
         * This is basic method chaining.
         */

        System.out.println();
    }
}

class Employee {

    String name;
    int age;

    Employee(
            String name,
            int age
    ) {
        this.name = name;
        this.age = age;
    }

    void printDetails() {
        System.out.println(
                "Name: " + this.name
        );

        System.out.println(
                "Age: " + this.age
        );
    }
}

class Counter {

    int value;

    void increment() {
        this.value++;
    }

    void printValue() {
        System.out.println(
                "Value: " + this.value
        );
    }
}

class Printer {

    void printHeader() {
        System.out.println(
                "--- Report ---"
        );
    }

    void printBody() {
        System.out.println(
                "Java Core Day 7"
        );
    }

    void printReport() {
        this.printHeader();
        this.printBody();
    }
}

class Member {

    String name;

    Member(String name) {
        this.name = name;
    }

    void register(
            RegistrationService service
    ) {
        service.register(this);
    }
}

class RegistrationService {

    void register(Member member) {
        System.out.println(
                "Registering member: "
                        + member.name
        );
    }
}

class Score {

    int value;

    Score add(int amount) {
        this.value += amount;

        return this;
    }

    void print() {
        System.out.println(
                "Score: " + value
        );
    }
}