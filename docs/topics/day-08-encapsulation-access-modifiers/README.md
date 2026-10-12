# Day 08 — Encapsulation & Access Modifiers

## Learning Objectives

By the end of this topic, I should be able to:

- explain encapsulation in Java;
- distinguish encapsulation from simple data hiding;
- explain why exposing mutable fields directly is dangerous;
- understand Java's four access levels;
- use `private`, package-private, `protected`, and `public`;
- understand class-level and member-level accessibility;
- explain why top-level classes cannot be `private` or `protected`;
- use getters and setters appropriately;
- explain why getters and setters alone do not guarantee good encapsulation;
- validate state changes inside an object;
- protect object invariants;
- design behaviour-oriented APIs instead of exposing internal state unnecessarily;
- understand defensive copying;
- understand how mutable objects can break encapsulation;
- distinguish shallow protection from real encapsulation;
- understand read-only exposure at a basic level;
- recognize common encapsulation design mistakes;
- answer common Java interview questions about access modifiers.

---

# 1. From Day 7 to Day 8

On previous days, we often wrote classes like:

```java
class BankAccount {

    String owner;
    double balance;
}
```

Then other code could directly modify the fields:

```java
BankAccount account =
        new BankAccount();

account.owner = "Alice";
account.balance = 1000.0;

account.balance = -5000.0;
```

There is a problem.

Nothing prevents external code from putting the object into an invalid state.

For example:

```text
balance = -5000
```

might violate the rules of the application.

Day 8 introduces an important OOP principle:

> An object should control access to its internal state.

This is the foundation of encapsulation.

---

# 2. What Is Encapsulation?

A useful definition is:

> Encapsulation is the practice of bundling data and behaviour inside an object while controlling how the object's internal state can be accessed and modified.

In Java, encapsulation is commonly supported by:

- classes;
- access modifiers;
- private fields;
- constructors;
- controlled methods;
- validation;
- defensive copying;
- carefully designed public APIs.

Example:

```java
class BankAccount {

    private double balance;

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit must be positive"
            );
        }

        balance += amount;
    }

    public double getBalance() {
        return balance;
    }
}
```

External code cannot directly do:

```java
account.balance = -1000;
```

Instead, state changes go through controlled behaviour:

```java
account.deposit(500);
```

---

# 3. Encapsulation vs Data Hiding

These concepts are related but not identical.

## Data Hiding

Data hiding focuses on restricting direct access to implementation details.

For example:

```java
private double balance;
```

prevents arbitrary external field access.

## Encapsulation

Encapsulation is broader.

It involves:

```text
state
+
behaviour
+
controlled access
+
invariant protection
+
implementation hiding
```

Therefore:

```java
private
```

supports encapsulation, but using `private` alone does not automatically create good encapsulation.

---

# 4. A Weak Form of Encapsulation

Consider:

```java
class BankAccount {

    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
```

Technically, the field is private.

But external code can still write:

```java
account.setBalance(-1_000_000);
```

If negative balance is invalid, the class has not properly protected its invariant.

This is why:

> Private fields plus getters and setters are not automatically good encapsulation.

---

# 5. Behaviour-Oriented Encapsulation

Instead of:

```java
account.setBalance(1500);
```

a better API may expose meaningful operations:

```java
account.deposit(500);
account.withdraw(200);
```

Example:

```java
class BankAccount {

    private double balance;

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

    public double getBalance() {
        return balance;
    }
}
```

The object now controls how its state changes.

---

# 6. What Is an Invariant?

An invariant is a condition that should remain true for a valid object state.

Examples:

```text
BankAccount:
balance >= 0

Student:
age >= 0

Order:
total >= 0

Product:
price >= 0

User:
username must not be blank
```

Encapsulation helps protect these invariants.

Example:

```java
class Product {

    private double price;

    public Product(double price) {
        setPrice(price);
    }

    public void setPrice(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative"
            );
        }

        this.price = price;
    }
}
```

Now both construction and later modification can enforce:

```text
price >= 0
```

---

# 7. Java Access Control

Java provides four access levels:

| Modifier | Same Class | Same Package | Subclass in Different Package | Unrelated Class in Different Package |
|---|---:|---:|---:|---:|
| `private` | Yes | No | No | No |
| package-private | Yes | Yes | No | No |
| `protected` | Yes | Yes | Yes* | No |
| `public` | Yes | Yes | Yes | Yes |

`protected` has important inheritance-specific rules, especially across packages.

We will study those more deeply during inheritance.

---

# 8. `private`

A `private` member is accessible only within its declaring class.

Example:

```java
class User {

    private String password;
}
```

This cannot be accessed directly from another class:

```java
user.password
```

This helps hide internal implementation details.

---

# 9. Why Use `private` Fields?

Common reasons include:

- preventing arbitrary modification;
- validating state changes;
- hiding implementation details;
- reducing coupling;
- preserving invariants;
- allowing internal implementation to change later;
- exposing only necessary operations.

A common default design approach is:

> Keep fields private unless there is a strong reason not to.

---

# 10. Package-Private Access

When no access modifier is written:

```java
class User {

    String username;
}
```

the member has package-private access.

This means it is accessible from classes in the same package.

Example:

```java
package com.example.users;
```

Classes in that package may access the member.

Classes outside that package cannot.

---

# 11. Package-Private Is Not `private`

This:

```java
String name;
```

does NOT mean:

```java
private String name;
```

It means package-private.

This is a common beginner mistake.

---

# 12. `protected`

A `protected` member is accessible:

- inside the declaring class;
- from other classes in the same package;
- from subclasses under Java's inheritance access rules.

Example:

```java
class Animal {

    protected String name;
}
```

A subclass can potentially access:

```java
name
```

even when it is in another package, subject to Java's protected-access rules.

For Day 8, remember:

> `protected` is closely related to package access plus inheritance.

We will revisit the cross-package details during inheritance.

---

# 13. `public`

A `public` member is accessible wherever the declaring type itself is accessible.

Example:

```java
public void deposit(double amount) {
}
```

Public members form part of the externally visible API of a class.

Therefore:

> Making something public is a design decision, not just a syntax choice.

---

# 14. Access Modifiers and Top-Level Classes

A top-level class can be:

```java
public
```

or package-private.

Example:

```java
public class User {
}
```

or:

```java
class User {
}
```

A top-level class cannot be:

```java
private class User {
}
```

or:

```java
protected class User {
}
```

Nested classes have different possibilities, which can be studied later.

---

# 15. Public Class and File Name

If a top-level class is public:

```java
public class User {
}
```

the source file must normally be named:

```text
User.java
```

This is why our demo files usually contain one public demo class and package-private helper classes.

---

# 16. Access Modifiers Apply to Members

Access modifiers can control fields:

```java
private String name;
```

methods:

```java
public void printDetails() {
}
```

constructors:

```java
private UtilityClass() {
}
```

and nested types.

Constructor accessibility can control who is allowed to create objects.

---

# 17. Private Constructors

A constructor can be private:

```java
class Utility {

    private Utility() {
    }
}
```

External code cannot do:

```java
new Utility();
```

Private constructors can be useful in designs such as:

- utility classes;
- controlled object creation;
- factory-based designs;
- singleton-like designs.

We will study relevant design patterns later.

---

# 18. Getters

A getter exposes a value in a controlled way.

Example:

```java
class Student {

    private String name;

    public String getName() {
        return name;
    }
}
```

Usage:

```java
String name =
        student.getName();
```

The field remains private.

---

# 19. Setters

A setter allows controlled modification.

Example:

```java
class Student {

    private int age;

    public void setAge(int age) {

        if (age < 0) {
            throw new IllegalArgumentException(
                    "Age cannot be negative"
            );
        }

        this.age = age;
    }
}
```

The setter can enforce rules before changing state.

---

# 20. Not Every Field Needs a Setter

Consider:

```java
class User {

    private final String userId;

    public User(String userId) {
        this.userId = userId;
    }

    public String getUserId() {
        return userId;
    }
}
```

If the ID should never change after creation, there should be no:

```java
setUserId(...)
```

The absence of a setter is part of the class design.

---

# 21. Not Every Field Needs a Getter

Sometimes internal state should not be exposed at all.

Example:

```java
class PasswordManager {

    private String passwordHash;

    public boolean verifyPassword(
            String candidate
    ) {
        // Simplified example.
        return false;
    }
}
```

The class may intentionally avoid:

```java
getPasswordHash()
```

because callers do not need that internal representation.

---

# 22. Getter Does Not Necessarily Break Encapsulation

For immutable or primitive values:

```java
private int age;

public int getAge() {
    return age;
}
```

the returned primitive value is copied.

The caller cannot mutate the original field through that returned value.

Similarly, returning an immutable `String` is usually straightforward:

```java
public String getName() {
    return name;
}
```

because `String` itself is immutable.

---

# 23. Mutable References Are More Dangerous

Consider:

```java
class Team {

    private StringBuilder name;

    public StringBuilder getName() {
        return name;
    }
}
```

External code can do:

```java
team.getName().append(" HACKED");
```

Even though:

```java
name
```

is private, the caller obtained a reference to the same mutable object.

Therefore the caller can mutate internal state indirectly.

---

# 24. Private Reference Does Not Mean Private Object

This is a crucial mental model.

Given:

```java
private StringBuilder name;
```

`private` protects access to the field itself.

It does NOT automatically guarantee that the referenced object cannot be accessed or modified through another reference.

For example:

```text
Team
 │
 │ private field
 ▼
StringBuilder object
 ▲
 │
caller reference
```

Both references may still point to the same mutable object.

---

# 25. Defensive Copying

One way to protect mutable internal state is to return a copy.

Example:

```java
class Team {

    private StringBuilder name =
            new StringBuilder("Java");

    public StringBuilder getName() {
        return new StringBuilder(
                name.toString()
        );
    }
}
```

Now:

```java
StringBuilder copy =
        team.getName();

copy.append(" HACKED");
```

modifies the copy, not the internal object.

This technique is called:

> defensive copying

---

# 26. Defensive Copying on Input

The same problem can happen when receiving mutable objects.

Bad example:

```java
class Team {

    private StringBuilder name;

    Team(StringBuilder name) {
        this.name = name;
    }
}
```

External code can do:

```java
StringBuilder name =
        new StringBuilder("Java");

Team team =
        new Team(name);

name.append(" HACKED");
```

The object passed into the constructor and the internal field refer to the same mutable object.

---

# 27. Defensive Copy on Input

A safer approach:

```java
Team(StringBuilder name) {
    this.name =
            new StringBuilder(
                    name.toString()
            );
}
```

Now the class stores its own copy.

Conceptually:

```text
Caller object
    │
    X

Team
    │
    ▼
Independent internal object
```

---

# 28. Defensive Copy on Input and Output

For mutable data, strong encapsulation may require protection on both boundaries:

```text
input
  ↓
copy before storing
  ↓
internal state
  ↓
copy before returning
  ↓
output
```

This prevents callers from obtaining uncontrolled aliases to mutable internal state.

---

# 29. Arrays and Encapsulation

Arrays are mutable objects.

Consider:

```java
class Scores {

    private int[] values;

    Scores(int[] values) {
        this.values = values;
    }

    public int[] getValues() {
        return values;
    }
}
```

This is poorly encapsulated.

External code can modify the array.

---

# 30. Defensive Copying with Arrays

A better implementation:

```java
class Scores {

    private int[] values;

    Scores(int[] values) {
        this.values =
                values.clone();
    }

    public int[] getValues() {
        return values.clone();
    }
}
```

Now both input and output are copied.

For primitive arrays such as:

```java
int[]
```

this is sufficient to separate the elements because the elements themselves are primitive values.

---

# 31. Shallow Copy Warning

For:

```java
Person[]
```

calling:

```java
people.clone()
```

copies the array object, but the elements are still references to the same `Person` objects.

Conceptually:

```text
Original array ─┐
                ├──> Person A
Copied array ───┘
```

Therefore defensive copying can require deeper consideration when nested mutable objects are involved.

This connects directly to Day 5's shallow-copy discussion.

---

# 32. Collections Preview

Later we will use collections such as:

```java
List
Set
Map
```

These are also often mutable.

Returning an internal mutable collection directly can break encapsulation.

For example:

```java
public List<String> getMembers() {
    return members;
}
```

may allow callers to mutate internal state.

Possible strategies include:

- defensive copies;
- unmodifiable views;
- immutable representations;
- behaviour-oriented APIs.

Collections will be studied properly from Day 15 onward.

---

# 33. Behaviour Instead of Exposing Collections

Suppose:

```java
class Team {

    private List<String> members;
}
```

Instead of exposing:

```java
getMembers().add(...)
```

the class might provide:

```java
addMember(...)
removeMember(...)
hasMember(...)
getMemberCount()
```

This gives the class control over its own rules.

---

# 34. Tell, Don't Ask — Basic Idea

A useful OOP design idea is:

> Tell an object what to do instead of repeatedly asking for its internal state and manipulating that state externally.

Weak design:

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

Why?

Because:

```java
BankAccount
```

should understand and enforce its own withdrawal rules.

---

# 35. Encapsulation Reduces Coupling

Suppose external code directly depends on:

```java
public double balance;
```

Many classes may manipulate that field.

Changing the representation later becomes difficult.

With:

```java
private double balance;

public void deposit(double amount) {
    ...
}
```

external code depends on behaviour rather than the exact internal representation.

This reduces coupling.

---

# 36. Encapsulation Allows Internal Refactoring

Imagine the class originally stores:

```java
private double balance;
```

Later the implementation might use:

```java
private BigDecimal balance;
```

If callers depend only on carefully designed behaviour, internal changes may have less impact on external code.

This is one major benefit of information hiding.

---

# 37. Encapsulation and Validation

Consider:

```java
class User {

    private String username;

    public void setUsername(
            String username
    ) {
        if (
                username == null
                || username.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Username cannot be blank"
            );
        }

        this.username = username;
    }
}
```

All changes through:

```java
setUsername(...)
```

must satisfy the validation rule.

Without controlled access, callers could bypass that rule.

---

# 38. Constructor + Setter Validation

Sometimes constructor and setter need the same validation.

Example:

```java
class Product {

    private double price;

    Product(double price) {
        setPrice(price);
    }

    public void setPrice(double price) {

        if (price < 0) {
            throw new IllegalArgumentException(
                    "Price cannot be negative"
            );
        }

        this.price = price;
    }
}
```

This avoids duplicating validation.

However, whether constructors should call overridable methods becomes important with inheritance.

We will revisit that issue later.

---

# 39. Prefer Meaningful Domain Methods

Instead of:

```java
order.setStatus("SHIPPED");
```

consider:

```java
order.ship();
```

Instead of:

```java
user.setActive(false);
```

consider:

```java
user.deactivate();
```

Instead of:

```java
account.setBalance(
        account.getBalance() - amount
);
```

use:

```java
account.withdraw(amount);
```

These APIs communicate intent and allow business rules to remain inside the object.

---

# 40. Encapsulation Is About Responsibility

Good encapsulation asks:

```text
Who should be responsible for maintaining this state?
```

If:

```java
BankAccount
```

owns:

```text
balance
```

then `BankAccount` should normally be responsible for ensuring that balance-related rules remain valid.

External code should not need to know every internal rule.

---

# 41. Public API vs Internal Implementation

Think of a class as having two sides.

```text
Outside world
     │
     ▼
┌───────────────────────┐
│      Public API       │
│                       │
│ deposit()             │
│ withdraw()            │
│ getBalance()          │
├───────────────────────┤
│ Internal implementation
│                       │
│ private balance       │
│ validation rules      │
│ helper methods        │
└───────────────────────┘
```

The public API defines what callers are allowed to do.

The private implementation defines how the class performs those operations.

---

# 42. Private Helper Methods

Not every method should be public.

Example:

```java
class BankAccount {

    private double balance;

    public void withdraw(double amount) {
        validateWithdrawal(amount);
        balance -= amount;
    }

    private void validateWithdrawal(
            double amount
    ) {
        if (amount <= 0) {
            throw new IllegalArgumentException();
        }

        if (amount > balance) {
            throw new IllegalStateException();
        }
    }
}
```

External callers do not need:

```java
validateWithdrawal(...)
```

It is an implementation detail.

Therefore:

```java
private
```

is appropriate.

---

# 43. Minimize the Public Surface

A useful design principle is:

> Expose only what callers genuinely need.

Making everything:

```java
public
```

increases the API surface.

A larger public surface:

- increases coupling;
- makes refactoring harder;
- exposes implementation details;
- creates more ways to misuse the class.

---

# 44. Access Modifier Selection

A useful starting strategy:

```text
private
    ↓
package-private
    ↓
protected
    ↓
public
```

Start restrictive and widen access when there is a clear requirement.

This is not an absolute law, but it is a useful design mindset.

---

# 45. `protected` Is Not "Almost Public"

A common misunderstanding is:

```text
private
<
protected
<
public
```

as if they were simply security levels.

`protected` has specific package and inheritance semantics.

It exists mainly to support controlled access involving:

- the same package;
- subclasses.

It should not be used simply because `private` feels inconvenient.

---

# 46. Access Modifiers Are Compile-Time Access Control

Java access modifiers primarily control whether source-level access is permitted by Java's language rules.

For example:

```java
private int value;
```

prevents ordinary direct access from unrelated Java code.

Do not describe `private` as a security mechanism that makes data impossible to inspect under all circumstances.

Encapsulation is a software design and language-access concept, not cryptographic protection.

---

# 47. Encapsulation and Object References

Recall Day 6:

```java
Person first = person;
Person second = person;
```

Both references may point to the same object.

Encapsulation does not change Java's reference semantics.

Instead, it controls which operations are exposed through that object.

For example:

```java
private int age;
```

means both references still point to the same object, but neither can arbitrarily write:

```java
person.age = -100;
```

from outside the declaring class.

---

# 48. Encapsulation and `final`

Consider:

```java
private final String id;
```

This means the field cannot be reassigned after initialization.

Combined with encapsulation, this can help establish stable object state.

Example:

```java
class User {

    private final String id;
    private String displayName;

    User(
            String id,
            String displayName
    ) {
        this.id = id;
        this.displayName =
                displayName;
    }

    public String getId() {
        return id;
    }
}
```

There is intentionally no:

```java
setId(...)
```

---

# 49. `final` Is Not Full Immutability

Consider:

```java
private final StringBuilder builder =
        new StringBuilder();
```

The field cannot be reassigned:

```java
builder = new StringBuilder();
```

But the object can still be mutated:

```java
builder.append("Java");
```

Therefore:

```text
final reference
≠
immutable object
```

This connects to Day 2 and will become important again on Day 26.

---

# 50. Encapsulation vs Immutability

They are related but different.

Encapsulation:

```text
controls access to internal state
```

Immutability:

```text
state cannot change after object creation
```

A mutable object can still be well encapsulated:

```java
account.deposit(100);
account.withdraw(50);
```

Its state changes, but only through controlled operations.

---

# 51. Example — Poorly Encapsulated Class

```java
class BankAccount {

    public String owner;
    public double balance;
}
```

External code can do:

```java
account.balance = -999999;
account.owner = null;
```

The object cannot protect itself.

---

# 52. Example — Better Encapsulation

```java
class BankAccount {

    private final String owner;
    private double balance;

    BankAccount(
            String owner,
            double initialBalance
    ) {
        if (
                owner == null
                || owner.isBlank()
        ) {
            throw new IllegalArgumentException(
                    "Owner is required"
            );
        }

        if (initialBalance < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative"
            );
        }

        this.owner = owner;
        this.balance =
                initialBalance;
    }

    public String getOwner() {
        return owner;
    }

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

Notice that there is no:

```java
setBalance(...)
```

because arbitrary balance replacement is not a meaningful domain operation.

---

# 53. Why This Design Is Better

The class guarantees:

```text
owner is established during construction

owner cannot be reassigned

initial balance cannot be negative

deposit must be positive

withdrawal must be positive

withdrawal cannot exceed balance
```

Callers only need to know:

```text
deposit
withdraw
getBalance
getOwner
```

They do not need to manually maintain the account rules.

---

# 54. Common Mistakes

## Mistake 1 — Making every field public

```java
public double balance;
```

This exposes internal state directly.

---

## Mistake 2 — Thinking private fields automatically mean good encapsulation

```java
private double balance;

public void setBalance(double balance) {
    this.balance = balance;
}
```

This may still allow invalid state.

---

## Mistake 3 — Generating getters and setters for everything

Not every field should be readable or writable externally.

---

## Mistake 4 — Returning mutable internal objects directly

```java
public int[] getScores() {
    return scores;
}
```

The caller can modify the internal array.

---

## Mistake 5 — Copying only on output

If a mutable object was stored directly from constructor input, the original caller may still hold an alias.

---

## Mistake 6 — Thinking `final` makes an object immutable

It only prevents reassignment of that reference.

---

## Mistake 7 — Thinking package-private means private

No modifier means package-private.

---

## Mistake 8 — Making everything public for convenience

This increases coupling and weakens control over the object's API.

---

## Mistake 9 — Treating `protected` as a general compromise between private and public

`protected` has package/inheritance semantics and should be used intentionally.

---

## Mistake 10 — Exposing implementation instead of behaviour

Weak:

```java
setBalance(...)
```

Better domain behaviour:

```java
deposit(...)
withdraw(...)
```

when those operations match the domain.

---

# 55. Mental Model — Encapsulation

Poor:

```text
External code
    │
    │ directly modifies
    ▼
Object internal state
```

Better:

```text
External code
    │
    │ calls public behaviour
    ▼
┌──────────────────────┐
│      Object API      │
│                      │
│ deposit()            │
│ withdraw()           │
├──────────────────────┤
│ validation           │
│ invariants           │
│ private state        │
└──────────────────────┘
```

---

# 56. Mental Model — Mutable Reference Leak

Bad:

```java
private int[] scores;

public int[] getScores() {
    return scores;
}
```

Conceptually:

```text
Object
  │
  │ private field
  ▼
Array object
  ▲
  │
Caller
```

The field is private, but the mutable object is shared.

Therefore the caller can still mutate internal state.

---

# 57. Mental Model — Defensive Copy

Better:

```java
public int[] getScores() {
    return scores.clone();
}
```

Conceptually:

```text
Internal array
      │
      │ copy
      ▼
Returned array
      │
      ▼
Caller
```

Mutating the returned array does not mutate the internal array.

---

# 58. Access Modifier Summary

## `private`

```text
declaring class only
```

Use for internal implementation details.

---

## package-private

```text
same package
```

Declared by omitting an access modifier.

---

## `protected`

```text
same package
+
subclass access under inheritance rules
```

Study cross-package details with inheritance.

---

## `public`

```text
accessible wherever the declaring type is accessible
```

Use for intentionally exposed API.

---

# 59. Encapsulation Checklist

When designing a class, ask:

1. Which state must remain valid?
2. Which fields really need to be externally readable?
3. Which fields really need to be externally writable?
4. Can a meaningful behaviour replace a generic setter?
5. Should this member be public at all?
6. Can callers obtain references to mutable internal objects?
7. Should input objects be defensively copied?
8. Should returned objects be defensively copied?
9. What invariants should the constructor enforce?
10. Can the implementation change without breaking callers?

---

# 60. Day 8 Summary

I should remember:

1. Encapsulation combines state, behaviour, and controlled access.
2. Data hiding is part of encapsulation but is not the entire concept.
3. `private` helps hide implementation details.
4. Private fields alone do not guarantee good encapsulation.
5. Getters and setters alone do not guarantee good encapsulation.
6. Objects should protect their invariants.
7. Behaviour-oriented methods can be better than generic setters.
8. Java has `private`, package-private, `protected`, and `public` access levels.
9. No modifier means package-private.
10. Top-level classes can be public or package-private, not private or protected.
11. Public members form part of a class's visible API.
12. Minimize unnecessary public surface.
13. Not every field needs a getter.
14. Not every field needs a setter.
15. Mutable references can leak internal state.
16. A private reference does not automatically make the referenced object private.
17. Defensive copying can protect mutable state.
18. Defensive copying may be needed on both input and output.
19. Array cloning is shallow for arrays of object references.
20. `final` reference does not mean immutable object.
21. Encapsulation and immutability are different concepts.
22. Private helper methods can hide implementation details.
23. Encapsulation reduces coupling.
24. Encapsulation makes internal refactoring easier.
25. Good encapsulation gives an object responsibility for maintaining its own valid state.

The most important principle is:

> Encapsulation is not about mechanically making fields private. It is about designing a controlled boundary around an object's state and behaviour so that the object can protect its own rules and invariants.