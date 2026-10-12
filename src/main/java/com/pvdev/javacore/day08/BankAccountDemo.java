package com.pvdev.javacore.day08;

public class BankAccountDemo {

    public static void main(String[] args) {
        demonstrateValidConstruction();
        demonstrateDeposit();
        demonstrateWithdrawal();
        demonstrateRejectedDeposit();
        demonstrateRejectedWithdrawal();
        demonstrateInvariant();
    }

    private static void demonstrateValidConstruction() {
        System.out.println(
                "=== Valid Construction ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1001",
                        "Alice",
                        1_000.0
                );

        account.printSummary();

        System.out.println();
    }

    private static void demonstrateDeposit() {
        System.out.println(
                "=== Deposit ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1002",
                        "Bob",
                        500.0
                );

        account.deposit(250.0);

        System.out.println(
                "Balance after deposit: $"
                        + account.getBalance()
        );

        System.out.println();
    }

    private static void demonstrateWithdrawal() {
        System.out.println(
                "=== Withdrawal ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1003",
                        "Charlie",
                        1_000.0
                );

        account.withdraw(300.0);

        System.out.println(
                "Balance after withdrawal: $"
                        + account.getBalance()
        );

        System.out.println();
    }

    private static void demonstrateRejectedDeposit() {
        System.out.println(
                "=== Rejected Deposit ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1004",
                        "David",
                        500.0
                );

        try {
            account.deposit(-100.0);
        } catch (
                IllegalArgumentException exception
        ) {
            System.out.println(
                    "Rejected: "
                            + exception.getMessage()
            );
        }

        System.out.println(
                "Balance remains: $"
                        + account.getBalance()
        );

        System.out.println();
    }

    private static void demonstrateRejectedWithdrawal() {
        System.out.println(
                "=== Rejected Withdrawal ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1005",
                        "Emma",
                        500.0
                );

        try {
            account.withdraw(800.0);
        } catch (
                IllegalStateException exception
        ) {
            System.out.println(
                    "Rejected: "
                            + exception.getMessage()
            );
        }

        System.out.println(
                "Balance remains: $"
                        + account.getBalance()
        );

        System.out.println();
    }

    private static void demonstrateInvariant() {
        System.out.println(
                "=== Invariant Protection ==="
        );

        BankAccount account =
                new BankAccount(
                        "ACC-1006",
                        "Frank",
                        100.0
                );

        /*
         * There is intentionally no:
         *
         * account.setBalance(-500);
         *
         * The account controls all balance
         * changes through meaningful operations.
         */

        account.deposit(50.0);
        account.withdraw(25.0);

        System.out.println(
                "Final balance: $"
                        + account.getBalance()
        );

        System.out.println(
                "Invariant balance >= 0: "
                        + (
                        account.getBalance()
                                >= 0
                )
        );

        System.out.println();
    }
}

class BankAccount {

    private final String accountNumber;

    private final String owner;

    private double balance;

    BankAccount(
            String accountNumber,
            String owner,
            double initialBalance
    ) {
        validateAccountNumber(
                accountNumber
        );

        validateOwner(owner);

        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative"
            );
        }

        this.accountNumber =
                accountNumber;

        this.owner = owner;

        this.balance =
                initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        validatePositiveAmount(
                amount
        );

        balance += amount;
    }

    public void withdraw(double amount) {
        validatePositiveAmount(
                amount
        );

        if (amount > balance) {
            throw new IllegalStateException(
                    "Insufficient balance"
            );
        }

        balance -= amount;
    }

    public void printSummary() {
        System.out.println(
                "Account number: "
                        + accountNumber
        );

        System.out.println(
                "Owner: " + owner
        );

        System.out.println(
                "Balance: $" + balance
        );
    }

    private void validatePositiveAmount(
            double amount
    ) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive"
            );
        }
    }

    private void validateAccountNumber(
            String accountNumber
    ) {
        if (
                accountNumber == null
                        || accountNumber.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Account number is required"
            );
        }
    }

    private void validateOwner(
            String owner
    ) {
        if (
                owner == null
                        || owner.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Owner is required"
            );
        }
    }
}