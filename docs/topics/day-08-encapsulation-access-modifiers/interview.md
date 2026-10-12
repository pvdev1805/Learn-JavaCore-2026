# Day 08 — Encapsulation & Access Modifiers: Interview Notes

## Purpose

This document covers common Java interview questions about:

- encapsulation;
- data hiding;
- access modifiers;
- getters and setters;
- object invariants;
- defensive copying;
- mutable state;
- API design;
- `private`;
- package-private;
- `protected`;
- `public`.

---

# 1. Encapsulation Fundamentals

## Q1. What is encapsulation in Java?

### Short Answer

Encapsulation is the practice of bundling data and behaviour inside an object while controlling how its internal state can be accessed and modified.

### Strong Interview Answer

> Encapsulation means that an object owns its internal state and exposes a controlled API for interacting with that state. In Java, this is commonly supported by private fields, access modifiers, constructors, validation, and behaviour-oriented methods. The goal is not simply to hide fields, but to protect invariants and reduce coupling between the class and its callers.

---

## Q2. Why is encapsulation important?

### Answer

Encapsulation helps:

- protect object invariants;
- prevent uncontrolled state changes;
- hide implementation details;
- reduce coupling;
- make code easier to maintain;
- make internal refactoring safer;
- create clearer APIs.

---

## Q3. Is encapsulation the same as data hiding?

### Answer

Not exactly.

Data hiding focuses on restricting direct access to implementation details.

Encapsulation is broader and includes:

- state;
- behaviour;
- controlled access;
- invariant protection;
- abstraction of implementation details.

Data hiding is one mechanism that supports encapsulation.

---

## Q4. Does making every field private guarantee encapsulation?

### Answer

No.

For example:

```java
private double balance;

public void setBalance(double balance) {
    this.balance = balance;
}
```

If any value can be assigned through the setter, external code may still violate the object's rules.

Good encapsulation requires meaningful control over state changes.

---

# 2. Getters and Setters

## Q5. Are getters and setters required for encapsulation?

### Answer

No.

Encapsulation does not mean automatically generating getters and setters for every field.

A class should expose only the operations required by its API.

---

## Q6. Should every private field have a getter?

### Answer

No.

If callers do not need to observe that state, exposing a getter unnecessarily increases the public API.

---

## Q7. Should every private field have a setter?

### Answer

No.

Some values should not be arbitrarily changed after construction.

For example:

```java
private final String userId;
```

may have a getter but intentionally no setter.

---

## Q8. Why can domain methods be better than setters?

### Answer

Domain methods communicate intent and allow the object to enforce its own rules.

Instead of:

```java
account.setBalance(
        account.getBalance() - 100
);
```

prefer:

```java
account.withdraw(100);
```

The `BankAccount` class can validate the withdrawal itself.

---

## Q9. What is wrong with this?

```java
public void setBalance(double balance) {
    this.balance = balance;
}
```

### Answer

Nothing is inherently wrong syntactically, but it may be poor domain design if arbitrary balance replacement should not be allowed.

The setter may bypass rules that should be enforced through operations such as:

```java
deposit()
withdraw()
```

---

# 3. Object Invariants

## Q10. What is an object invariant?

### Answer

An invariant is a condition that should remain true whenever an object is in a valid observable state.

Examples:

```text
balance >= 0
price >= 0
age >= 0
username is not blank
```

---

## Q11. How does encapsulation protect invariants?

### Answer

By preventing uncontrolled direct modification and routing state changes through constructors or methods that validate the requested change.

---

## Q12. Where can validation occur?

### Answer

Common locations include:

- constructors;
- controlled setters;
- domain methods.

Example:

```java
public void deposit(double amount) {

    if (amount <= 0) {
        throw new IllegalArgumentException();
    }

    balance += amount;
}
```

---

# 4. Access Modifiers

## Q13. What access levels exist in Java?

### Answer

Java has four access levels:

```text
private
package-private
protected
public
```

Package-private is obtained by declaring no access modifier.

---

## Q14. What does `private` mean?

### Answer

A private member is accessible only within its declaring class.

---

## Q15. What is package-private access?

### Answer

If no access modifier is specified, the member is accessible to classes in the same package.

Example:

```java
String name;
```

is package-private.

---

## Q16. Is package-private the same as private?

### Answer

No.

`private` limits access to the declaring class.

Package-private allows access throughout the same package.

---

## Q17. What does `protected` mean?

### Short Answer

A protected member is accessible within the same package and also participates in special subclass access rules.

The cross-package subclass rules should be understood together with inheritance.

---

## Q18. What does `public` mean?

### Answer

A public member is accessible wherever its declaring type is itself accessible.

Public members form part of the externally visible API.

---

# 5. Access Table

## Q19. Compare Java access modifiers.

### Answer

| Modifier | Same Class | Same Package | Subclass in Different Package | Unrelated Different Package |
|---|---:|---:|---:|---:|
| `private` | Yes | No | No | No |
| package-private | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes* | No |
| `public` | Yes | Yes | Yes | Yes |

The `protected` cross-package case has additional rules related to inheritance.

---

# 6. Top-Level Classes

## Q20. Which access modifiers can be used on a top-level class?

### Answer

A top-level class can be:

```text
public
```

or package-private.

It cannot be:

```text
private
protected
```

---

## Q21. Is this valid?

```java
private class User {
}
```

as a top-level class?

### Answer

No.

A top-level class cannot be private.

---

## Q22. What is the relationship between a public class and its source filename?

### Answer

A public top-level class must normally be declared in a source file with the same name.

For example:

```java
public class User {
}
```

belongs in:

```text
User.java
```

---

# 7. Constructor Accessibility

## Q23. Can a constructor be private?

### Answer

Yes.

Example:

```java
class Utility {

    private Utility() {
    }
}
```

This prevents ordinary external construction using:

```java
new Utility();
```

---

## Q24. Why would a class use a private constructor?

### Answer

Possible reasons include:

- preventing unnecessary instances of a utility class;
- controlling object creation;
- supporting factory-based designs;
- supporting certain design patterns.

---

# 8. Private Helper Methods

## Q25. Why make helper methods private?

### Answer

If a method is only an implementation detail of the class, callers should not depend on it.

Making it private:

- reduces public API surface;
- hides implementation details;
- reduces coupling.

---

## Q26. Should methods be public by default?

### Answer

No.

A useful design approach is to expose only methods that callers genuinely need.

---

# 9. Mutable State and Encapsulation

## Q27. Can a private field still expose mutable internal state?

### Answer

Yes.

Example:

```java
class Scores {

    private int[] scores;

    public int[] getScores() {
        return scores;
    }
}
```

The field itself is private, but the returned reference points to the same mutable array.

The caller can modify the object's internal state indirectly.

---

## Q28. Why does `private` not fully protect a referenced object?

### Answer

`private` controls access to the field.

It does not guarantee that no other reference points to the same object.

Java reference aliasing still applies.

---

## Q29. What is defensive copying?

### Short Answer

Defensive copying means creating copies of mutable data when receiving or returning it so external code cannot unintentionally mutate internal state through shared references.

---

## Q30. Give an example of defensive copying with arrays.

### Answer

```java
class Scores {

    private int[] scores;

    Scores(int[] scores) {
        this.scores = scores.clone();
    }

    public int[] getScores() {
        return scores.clone();
    }
}
```

The class copies the array both when receiving and returning it.

---

## Q31. Why copy both input and output?

### Answer

If input is not copied, the caller may keep the original reference and modify the object's internal state later.

If output is not copied, the caller may obtain the internal reference and mutate it.

Therefore mutable state may need protection at both boundaries.

---

# 10. Shallow Copy

## Q32. Is `array.clone()` always a deep copy?

### Answer

No.

For an array of object references:

```java
Person[] people;
```

`clone()` creates a new array, but the elements still refer to the same `Person` objects.

This is a shallow copy.

---

## Q33. Why can shallow copying matter for encapsulation?

### Answer

Because callers may still mutate shared nested objects even though the outer array or collection was copied.

---

# 11. `final` and Encapsulation

## Q34. Does `final` make an object immutable?

### Answer

No.

Example:

```java
final StringBuilder builder =
        new StringBuilder();
```

The reference cannot be reassigned, but the object can still be modified:

```java
builder.append("Java");
```

---

## Q35. What does this mean?

```java
private final String id;
```

### Answer

The field is accessible only inside the class and its reference/value cannot be reassigned after initialization.

If `String` is used, its immutability also means the referenced String value cannot itself be mutated.

---

## Q36. What is the difference between encapsulation and immutability?

### Answer

Encapsulation controls how state is accessed and modified.

Immutability means the object's state does not change after construction.

An object can be mutable but still well encapsulated.

---

# 12. Behaviour-Oriented Design

## Q37. Which is usually better for a bank account?

```java
setBalance(...)
```

or:

```java
deposit(...)
withdraw(...)
```

### Answer

Usually `deposit()` and `withdraw()` because they represent meaningful domain behaviour and allow the account to enforce its own rules.

---

## Q38. What does "Tell, Don't Ask" mean at a basic level?

### Answer

Instead of repeatedly retrieving an object's internal state and performing its business logic elsewhere, tell the object to perform the behaviour it is responsible for.

Example:

Weak:

```java
if (account.getBalance() >= amount) {
    account.setBalance(
            account.getBalance() - amount
    );
}
```

Better:

```java
account.withdraw(amount);
```

---

## Q39. Why does behaviour-oriented design improve encapsulation?

### Answer

Because rules remain close to the state they govern.

Callers depend on meaningful operations instead of manipulating internal representation.

---

# 13. Coupling

## Q40. How does encapsulation reduce coupling?

### Answer

Callers depend on a stable public API instead of directly depending on internal fields and implementation details.

This allows the implementation to change with less impact on callers.

---

## Q41. Give an example.

### Answer

Suppose a class initially stores:

```java
private double balance;
```

and later changes to:

```java
private BigDecimal balance;
```

If callers interact through carefully designed methods rather than directly accessing the field, the internal representation can potentially change without requiring widespread caller changes.

---

# 14. Public API

## Q42. Why should public API surface be minimized?

### Answer

Every public member creates something callers may depend on.

Unnecessary public members:

- increase coupling;
- make refactoring harder;
- expose implementation details;
- increase opportunities for misuse.

---

## Q43. Should everything be private?

### Answer

No.

A class needs to expose the operations required by its users.

The goal is controlled and intentional access, not making everything inaccessible.

---

# 15. Tricky Questions

## Q44. What happens here?

```java
class Account {

    private double balance;
}

Account account = new Account();

account.balance = 100;
```

### Answer

It does not compile because `balance` is private and the access occurs outside its declaring class.

---

## Q45. What happens here?

```java
class Account {

    double balance;
}
```

Can another class in the same package access `balance`?

### Answer

Yes.

`balance` has package-private access.

---

## Q46. What happens here?

```java
class Scores {

    private int[] scores =
            {10, 20, 30};

    public int[] getScores() {
        return scores;
    }
}
```

Then:

```java
int[] values =
        scores.getScores();

values[0] = 999;
```

### Answer

The object's internal array is modified.

The getter returned a reference to the same mutable array.

---

## Q47. How can Q46 be improved?

### Answer

Return a defensive copy:

```java
public int[] getScores() {
    return scores.clone();
}
```

---

## Q48. Is this completely safe for arbitrary object arrays?

```java
return people.clone();
```

### Answer

Not necessarily.

The array itself is copied, but its elements may still reference the same mutable objects.

The clone is shallow.

---

# 16. Access Modifier Traps

## Q49. Is no modifier equivalent to `private`?

### Answer

No.

No modifier means package-private.

---

## Q50. Can a top-level class be `protected`?

### Answer

No.

A top-level class can be public or package-private.

---

## Q51. Can a top-level class be `private`?

### Answer

No.

---

## Q52. Can a constructor be `private`?

### Answer

Yes.

---

## Q53. Can a method be `private`?

### Answer

Yes.

---

## Q54. Can a field be `protected`?

### Answer

Yes.

---

## Q55. Can a static member also be private?

### Answer

Yes.

For example:

```java
private static int count;
```

`static` controls whether the member is class-level.

`private` controls accessibility.

They describe different properties.

---

# 17. Encapsulation Traps

## Q56. True or false:

> If all fields are private, the class is fully encapsulated.

### Answer

False.

The class may still expose uncontrolled setters or mutable internal objects.

---

## Q57. True or false:

> Encapsulation means every field must have a getter and setter.

### Answer

False.

---

## Q58. True or false:

> A getter is always harmless.

### Answer

False.

Returning mutable internal objects can expose internal state.

---

## Q59. True or false:

> A setter is always good practice because fields should be private.

### Answer

False.

A setter should exist only when that state change is a valid part of the class API.

---

## Q60. True or false:

> `private final List<String>` guarantees the list cannot change.

### Answer

False.

`final` prevents the field from being reassigned.

The referenced list may still be mutable.

---

# 18. Strong Interview Answer — Encapsulation

### Question

What is encapsulation in Java?

### Strong Answer

> Encapsulation is the practice of keeping an object's state and related behaviour together while controlling how that state can be accessed or modified. In Java, I usually support encapsulation with private fields and a carefully designed public API. However, encapsulation is more than just adding getters and setters. The object should protect its invariants and avoid exposing mutable internal state unnecessarily.

---

# 19. Strong Interview Answer — Access Modifiers

### Question

What are Java's access modifiers?

### Strong Answer

> Java has four access levels. `private` restricts access to the declaring class. Package-private, which is used when no modifier is specified, allows access within the same package. `protected` allows same-package access and also provides subclass access under Java's inheritance rules. `public` provides the broadest access wherever the declaring type itself is accessible.

---

# 20. Strong Interview Answer — Getters and Setters

### Question

Does encapsulation mean using getters and setters?

### Strong Answer

> Getters and setters can support encapsulation, but they are not the definition of encapsulation. If I make every field private and then expose unrestricted getters and setters for everything, I may still expose the object's internal state too freely. I prefer exposing only the operations callers actually need and keeping validation and invariants inside the class.

---

# 21. Strong Interview Answer — Defensive Copying

### Question

What is defensive copying and why is it useful?

### Strong Answer

> Defensive copying means copying mutable data when it crosses an object's boundary. For example, if a class stores an array supplied by a caller, it can clone the array before storing it and return another copy from its getter. This prevents callers from mutating internal state through shared references. For nested mutable objects, I also need to consider whether a shallow copy is sufficient.

---

# 22. Strong Interview Answer — `private final`

### Question

Does `private final` make a field's object immutable?

### Strong Answer

> Not necessarily. `private` controls access to the field, while `final` prevents the field from being reassigned after initialization. If the field refers to a mutable object, that object may still change. Immutability depends on the behaviour of the referenced object as well.

---

# 23. Rapid-Fire Revision

**What is encapsulation?**

Controlled access to an object's state and behaviour.

**Is encapsulation just private fields?**

No.

**Is encapsulation just getters and setters?**

No.

**What is an invariant?**

A condition that should remain true for valid object state.

**What does `private` mean?**

Accessible only within the declaring class.

**What does no access modifier mean?**

Package-private.

**What does package-private mean?**

Accessible within the same package.

**What does `protected` roughly provide?**

Same-package access plus subclass-related access.

**What does `public` mean?**

Broadly accessible wherever the declaring type is accessible.

**Can a top-level class be private?**

No.

**Can a constructor be private?**

Yes.

**Does every private field need a getter?**

No.

**Does every private field need a setter?**

No.

**Why can returning an array be dangerous?**

Arrays are mutable and the caller may receive the internal reference.

**What is defensive copying?**

Copying mutable data to prevent uncontrolled aliasing.

**Is array `clone()` always a deep copy?**

No.

**Does `final` mean immutable?**

No.

**Why prefer `withdraw()` over `setBalance()`?**

It represents meaningful behaviour and lets the object enforce its rules.

---

# 24. Mini Interview Drills

## Drill 1

Why is this class poorly encapsulated?

```java
class Account {

    public double balance;
}
```

---

## Drill 2

Is this automatically good encapsulation?

```java
class Account {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(
            double balance
    ) {
        this.balance = balance;
    }
}
```

Explain why or why not.

---

## Drill 3

What is the difference between:

```java
private
```

and package-private?

---

## Drill 4

Why does this expose internal state?

```java
class Example {

    private int[] values;

    public int[] getValues() {
        return values;
    }
}
```

---

## Drill 5

How would you protect both constructor input and getter output for:

```java
private int[] values;
```

?

---

## Drill 6

Explain why:

```java
private final StringBuilder value;
```

does not make the `StringBuilder` immutable.

---

## Drill 7

Which API is better for a bank account and why?

```java
setBalance(...)
```

or:

```java
deposit(...)
withdraw(...)
```

---

## Drill 8

Explain the difference between:

```text
encapsulation
data hiding
immutability
```

---

# 25. My Weak Points to Watch

During revision, pay particular attention to:

1. Encapsulation is broader than private fields.
2. Encapsulation is broader than getters/setters.
3. Data hiding vs encapsulation.
4. Object invariants.
5. Behaviour-oriented APIs.
6. `private`.
7. package-private.
8. `protected`.
9. `public`.
10. No modifier means package-private.
11. Top-level class access restrictions.
12. Private constructors.
13. Private helper methods.
14. Not every field needs a getter.
15. Not every field needs a setter.
16. Mutable reference leaks.
17. Defensive copying.
18. Defensive copy on input.
19. Defensive copy on output.
20. Shallow copy vs deep-copy concerns.
21. `final` reference vs immutable object.
22. Encapsulation vs immutability.
23. Minimizing public API.
24. Reducing coupling.
25. Keeping business rules close to the state they govern.

---

# 26. Interview English Vocabulary

Useful terms:

- encapsulation
- data hiding
- access control
- access modifier
- visibility
- internal state
- public API
- implementation detail
- invariant
- validation
- controlled mutation
- mutable state
- immutable state
- defensive copy
- shallow copy
- deep copy
- aliasing
- coupling
- information hiding
- getter
- setter
- behaviour-oriented API
- package-private
- declaring class
- subclass
- public surface

Useful sentences:

> **Encapsulation is broader than simply making fields private.**

> **The object should be responsible for maintaining its own invariants.**

> **I would avoid exposing unrestricted setters when a more meaningful domain operation is available.**

> **Returning a mutable internal object can break encapsulation because the caller receives an alias to that state.**

> **Defensive copying can prevent callers from mutating internal state through shared references.**

> **No access modifier means package-private access in Java.**

> **`final` prevents reassignment of the reference; it does not necessarily make the referenced object immutable.**

---

# 27. Important Interview Comparison

## Encapsulation

```text
Control how internal state is accessed
and modified.
```

Example:

```java
private double balance;

public void withdraw(double amount) {
    ...
}
```

## Data Hiding

```text
Hide implementation details from callers.
```

Example:

```java
private double balance;
```

## Immutability

```text
Object state cannot change after creation.
```

Example conceptually:

```java
final class Money {

    private final long cents;
}
```

These concepts overlap, but they are not interchangeable.

---

# 28. Access Modifier Mental Model

Think:

```text
private
│
└── declaring class


package-private
│
└── package


protected
│
├── package
└── subclass rules


public
│
└── broad external API
```

Do not memorize only:

```text
private < protected < public
```

because `protected` has special package/inheritance semantics.

---

# 29. Encapsulation Mental Model

Consider:

```java
class BankAccount {

    private double balance;

    public void deposit(double amount) {
        ...
    }

    public void withdraw(double amount) {
        ...
    }

    public double getBalance() {
        return balance;
    }
}
```

Think:

```text
              Outside Code
                   │
          ┌────────┼────────┐
          │        │        │
          ▼        ▼        ▼
      deposit   withdraw  getBalance
          │        │
          ▼        ▼
      ┌─────────────────────┐
      │    BankAccount      │
      │                     │
      │ validation          │
      │ business rules      │
      │                     │
      │ private balance     │
      └─────────────────────┘
```

The caller interacts with the object's API.

The object remains responsible for its internal rules.

---

# 30. Final Self-Check

Before considering Day 8 complete, I should be able to explain:

1. what encapsulation means;
2. encapsulation vs data hiding;
3. why private fields alone are insufficient;
4. why getters/setters alone are insufficient;
5. what an invariant is;
6. why objects should protect their own invariants;
7. `private`;
8. package-private;
9. `protected`;
10. `public`;
11. access modifier differences;
12. top-level class access rules;
13. why public API should be minimized;
14. private constructors;
15. private helper methods;
16. when getters are useful;
17. why not every field needs a getter;
18. when setters are useful;
19. why not every field needs a setter;
20. behaviour-oriented methods;
21. `withdraw()` vs `setBalance()`;
22. mutable reference leaks;
23. defensive copying;
24. defensive copy on input;
25. defensive copy on output;
26. shallow-copy limitations;
27. `final` references;
28. why `final` does not guarantee immutability;
29. encapsulation vs immutability;
30. how encapsulation reduces coupling;
31. how encapsulation supports refactoring.

Most importantly, I should be able to explain why this:

```java
class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(
            double balance
    ) {
        this.balance = balance;
    }
}
```

is not necessarily well encapsulated just because:

```java
balance
```

is private.

And why this design may be stronger:

```java
class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit must be positive"
            );
        }

        balance += amount;
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal must be positive"
            );
        }

        if (amount > balance) {
            throw new IllegalStateException(
                    "Insufficient balance"
            );
        }

        balance -= amount;
    }
}
```

The key idea is:

> **Good encapsulation is about protecting the object's rules, not merely hiding its fields.**