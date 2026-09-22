# Day 06 — Classes & Objects

## Learning Objectives

By the end of this topic, I should be able to:

- explain what a class is;
- explain what an object is;
- distinguish a class from an object;
- understand the relationship between a class and its instances;
- define fields and instance methods;
- explain object state and behaviour;
- create objects using `new`;
- access fields and invoke methods through references;
- understand reference variables;
- distinguish an object from a reference to an object;
- understand object identity;
- understand multiple independent instances of the same class;
- explain reference assignment and aliasing;
- understand `null`;
- recognise `NullPointerException`;
- pass objects to methods using Java's pass-by-value semantics;
- understand basic object interaction;
- understand basic composition;
- distinguish local variables, parameters, and instance fields;
- answer common interview questions about Java classes and objects.

---

# 1. Object-Oriented Programming

Java is commonly used as an object-oriented programming language.

Object-oriented programming models a program using objects that combine:

```text
state
+
behaviour
```

For example, consider a bank account.

State might include:

```text
accountNumber
ownerName
balance
```

Behaviour might include:

```text
deposit()
withdraw()
printDetails()
```

A Java class can define these characteristics.

---

# 2. What Is a Class?

A class is a type definition that describes the state and behaviour that its objects can have.

Example:

```java
class Car {

    String brand;
    int speed;

    void accelerate() {
        speed += 10;
    }
}
```

The class defines:

```text
State
├── brand
└── speed

Behaviour
└── accelerate()
```

Declaring the class does not mean that a particular `Car` object already exists.

The class defines a type from which objects can be created.

---

# 3. What Is an Object?

An object is an instance of a class created at runtime.

Example:

```java
Car car = new Car();
```

Here:

```text
Car
```

is the type.

```text
car
```

is a reference variable.

```text
new Car()
```

creates a new `Car` object.

Conceptually:

```text
car
 │
 ▼
Car object
├── brand = null
└── speed = 0
```

---

# 4. Class vs Object

A useful distinction is:

```text
Class
→ defines a type and its structure/behaviour

Object
→ a particular runtime instance of that class
```

For example:

```java
class Student {
    String name;
    int age;
}
```

can be used to create:

```java
Student first = new Student();
Student second = new Student();
```

`first` and `second` can refer to different objects created from the same class.

---

# 5. Instance

The term:

```text
instance
```

usually means an object created from a particular class.

For example:

```java
Student student = new Student();
```

The created object is:

> an instance of `Student`.

Therefore the terms:

```text
object
instance
```

are often closely related in Java discussions.

---

# 6. Creating an Object

Objects are commonly created using:

```java
new
```

Example:

```java
Car car = new Car();
```

Conceptually:

```text
new Car()
   │
   ▼
create a Car object

car
 │
 ▼
reference to that object
```

The expression:

```java
new Car()
```

produces a reference to the newly created object.

That reference can then be stored in a compatible reference variable.

---

# 7. Reference Variables

Consider:

```java
Car car = new Car();
```

A useful mental model is:

```text
car
 │
 │ reference value
 ▼
Car object
```

The variable `car` is not the object itself.

It stores a reference value that allows the program to access the object.

This distinction becomes extremely important when working with:

- assignment;
- method arguments;
- `null`;
- object identity;
- shared mutable objects.

---

# 8. Fields

Fields are variables declared as members of a class.

Example:

```java
class Car {

    String brand;
    int speed;
}
```

Here:

```text
brand
speed
```

are fields.

For each ordinary `Car` instance, these fields represent part of that object's state.

---

# 9. Instance Fields

Consider:

```java
class Car {

    String brand;
    int speed;
}
```

Then:

```java
Car first = new Car();
Car second = new Car();
```

Each object has its own instance field state.

For example:

```java
first.brand = "Toyota";
first.speed = 50;

second.brand = "Honda";
second.speed = 80;
```

Conceptually:

```text
first
 │
 ▼
Car object A
├── brand = "Toyota"
└── speed = 50


second
 │
 ▼
Car object B
├── brand = "Honda"
└── speed = 80
```

Changing the state of one object does not automatically change the state of the other.

---

# 10. Default Values of Instance Fields

Instance fields receive default values when an object is created.

Example:

```java
class Person {
    String name;
    int age;
    boolean active;
}
```

After:

```java
Person person = new Person();
```

the fields initially have values equivalent to:

```text
name   → null
age    → 0
active → false
```

This is different from local variables.

Local variables must be definitely assigned before they are read.

---

# 11. Object State

The values stored in an object's instance fields represent its state.

Example:

```java
class Player {
    String name;
    int health;
}
```

For:

```java
Player player = new Player();

player.name = "Kai";
player.health = 100;
```

the object's state includes:

```text
name = "Kai"
health = 100
```

If:

```java
player.health = 80;
```

the object's state has changed.

---

# 12. Methods

Methods define operations or behaviour associated with a class.

Example:

```java
class Car {

    int speed;

    void accelerate() {
        speed += 10;
    }
}
```

Calling:

```java
car.accelerate();
```

changes the state of the `car` object.

---

# 13. Instance Methods

An instance method executes in the context of a particular object.

Example:

```java
class BankAccount {

    double balance;

    void deposit(double amount) {
        balance += amount;
    }
}
```

Usage:

```java
BankAccount account =
        new BankAccount();

account.balance = 100;

account.deposit(50);
```

The resulting balance is:

```text
150
```

The method operates on the state of the object through which it was invoked.

---

# 14. State and Behaviour

A central OOP mental model is:

```text
Object
├── State
│   └── fields
│
└── Behaviour
    └── methods
```

For example:

```java
class BankAccount {

    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) {
        balance -= amount;
    }
}
```

The field represents state.

The methods represent behaviour.

Later, encapsulation will improve how this state is protected and modified.

---

# 15. Accessing Object Members

Given:

```java
Car car = new Car();
```

fields can be accessed using:

```java
car.brand
car.speed
```

Methods can be invoked using:

```java
car.accelerate();
```

The dot operator:

```text
.
```

is used to access members through a reference.

---

# 16. Multiple Objects

A class can be used to create many objects.

Example:

```java
Car first = new Car();
Car second = new Car();
Car third = new Car();
```

These can be three separate objects.

Each object can maintain its own instance state.

---

# 17. Object Identity

Two objects can contain equivalent state while still being different objects.

Example:

```java
Person first = new Person();
Person second = new Person();

first.name = "Alice";
second.name = "Alice";
```

Even though their field values may look identical:

```java
first == second
```

is:

```text
false
```

if they are separate objects.

For reference types:

```java
==
```

tests whether two references refer to the same object.

Content or logical equality using `equals()` will be studied properly on Day 13.

---

# 18. Reference Assignment

Consider:

```java
Person first = new Person();

Person second = first;
```

This does not create another `Person` object.

It copies the reference value.

Conceptually:

```text
first ──────┐
            │
            ▼
        Person object
            ▲
            │
second ─────┘
```

Both variables refer to the same object.

---

# 19. Aliasing

When multiple references refer to the same mutable object, this is commonly called:

```text
aliasing
```

Example:

```java
Person first = new Person();
Person second = first;

second.name = "Alice";
```

Now:

```java
System.out.println(first.name);
```

prints:

```text
Alice
```

because both references access the same object.

---

# 20. Reassigning a Reference

Consider:

```java
Person first = new Person();

Person second = first;
```

Initially:

```text
first ──────┐
            ▼
        Object A
            ▲
second ─────┘
```

Then:

```java
second = new Person();
```

Now:

```text
first ─────> Object A

second ────> Object B
```

Reassigning `second` does not change what `first` refers to.

---

# 21. `null`

A reference variable can contain:

```java
null
```

Example:

```java
Person person = null;
```

This means:

> `person` currently does not refer to a `Person` object.

It does not mean that there is a special `Person` object called `null`.

---

# 22. NullPointerException

Consider:

```java
Person person = null;

System.out.println(person.name);
```

or:

```java
person.printDetails();
```

These operations attempt to access an object through a null reference.

This causes:

```text
NullPointerException
```

at runtime.

---

# 23. Null Checking

A basic check is:

```java
if (person != null) {
    person.printDetails();
}
```

Short-circuit logic can also be useful:

```java
if (person != null && person.isActive()) {
}
```

The second condition is not evaluated if:

```java
person == null
```

---

# 24. Objects as Method Arguments

Objects can be supplied as method arguments.

Example:

```java
static void rename(Person person) {
    person.name = "Alice";
}
```

Caller:

```java
Person user = new Person();

rename(user);
```

If `rename()` modifies the object:

```java
person.name = "Alice";
```

the caller can observe the modification.

This does NOT mean Java uses pass-by-reference.

---

# 25. Java Still Uses Pass-by-Value

From Day 4:

> **Java is always pass-by-value.**

When an object reference is passed to a method, Java copies the reference value.

Example:

```java
rename(user);
```

Conceptually:

```text
caller:

user
 │
 └──────────┐
            ▼
        Person object
            ▲
            │
person ─────┘

method parameter
```

`user` and `person` are different variables containing reference values that refer to the same object.

Therefore:

```java
person.name = "Alice";
```

changes the shared object.

---

# 26. Parameter Reassignment

Consider:

```java
static void replace(Person person) {
    person = new Person();
    person.name = "Bob";
}
```

Caller:

```java
Person user = new Person();
user.name = "Alice";

replace(user);
```

The caller's `user` variable still refers to the original object.

Why?

Because:

```java
person = new Person();
```

only reassigns the method's local parameter.

It does not reassign the caller's variable.

---

# 27. Returning Objects

Methods can return references to objects.

Example:

```java
static Person createPerson() {
    Person person = new Person();
    person.name = "Alice";

    return person;
}
```

Usage:

```java
Person user = createPerson();
```

The returned reference allows `user` to refer to the created object.

---

# 28. Objects Can Refer to Other Objects

An object's fields can themselves be reference types.

Example:

```java
class Address {
    String city;
}

class Person {
    String name;
    Address address;
}
```

Usage:

```java
Address address = new Address();
address.city = "Brisbane";

Person person = new Person();
person.name = "Alice";
person.address = address;
```

Conceptually:

```text
person
  │
  ▼
Person object
├── name ───────> "Alice"
└── address ───────────┐
                       ▼
                  Address object
                  └── city → "Brisbane"
```

Objects therefore form object graphs through references.

---

# 29. Basic Composition

Composition is an OOP relationship where one object contains or uses another object as part of its state.

Example:

```java
class Engine {

    void start() {
        System.out.println("Engine started");
    }
}

class Car {

    Engine engine;

    void start() {
        engine.start();
    }
}
```

Conceptually:

```text
Car
 │
 └── has an Engine
```

This is often described informally as a:

```text
has-a relationship
```

For example:

```text
Car has an Engine.
Order has OrderItems.
Person has an Address.
```

Composition will become more important when designing real applications.

---

# 30. Composition vs Inheritance Preview

Do not confuse:

```text
has-a
```

with:

```text
is-a
```

Example:

```text
Car has an Engine.
```

suggests composition.

Later:

```text
Dog is an Animal.
```

may suggest inheritance.

Inheritance will be studied on Day 9.

For now:

```text
composition → has-a
inheritance → is-a
```

is a useful introductory mental model, but real design decisions require more thought than simply applying these phrases mechanically.

---

# 31. Object Interaction

Objects often collaborate by invoking methods on other objects.

Example:

```java
class Printer {

    void print(String message) {
        System.out.println(message);
    }
}

class Report {

    String title;

    void printUsing(Printer printer) {
        printer.print(title);
    }
}
```

A `Report` object can interact with a `Printer` object.

Object-oriented applications are therefore not simply isolated objects.

They are networks of collaborating objects.

---

# 32. Local Variables vs Instance Fields

Consider:

```java
class Person {

    String name;

    void printAge() {
        int age = 27;

        System.out.println(age);
    }
}
```

Here:

```text
name
```

is an instance field.

```text
age
```

is a local variable.

Important differences:

| Instance field | Local variable |
|---|---|
| belongs to object state | belongs to a method/block execution |
| receives default value | requires definite assignment before reading |
| lifetime associated with object | lifetime associated with method/block execution |
| accessible according to member rules | scoped to its block |

---

# 33. Parameters vs Fields

Consider:

```java
class Player {

    int health;

    void damage(int amount) {
        health -= amount;
    }
}
```

Here:

```text
health
```

is an instance field.

```text
amount
```

is a parameter.

The parameter receives a value when the method is invoked:

```java
player.damage(20);
```

---

# 34. Variable Shadowing Preview

Consider:

```java
class Person {

    String name;

    void rename(String name) {
        // Which "name" is which?
    }
}
```

The parameter:

```java
name
```

shadows the field name inside the method.

Java provides:

```java
this
```

to explicitly refer to the current object's field:

```java
this.name = name;
```

We will study `this` properly on Day 7.

For Day 6, simply recognise that local variables and parameters can have the same names as fields.

---

# 35. Object State Can Change

If an object exposes mutable state:

```java
class Counter {

    int value;

    void increment() {
        value++;
    }
}
```

Then:

```java
Counter counter = new Counter();

counter.increment();
counter.increment();
```

changes:

```text
value
```

from:

```text
0
```

to:

```text
2
```

The object retains state across method calls as long as the object remains accessible.

---

# 36. Objects Can Be Mutable or Immutable

Many custom classes are mutable.

Example:

```java
class Counter {
    int value;
}
```

The object's state can change.

Other classes can be designed to be immutable.

`String` from Day 5 is an important example:

```text
String
→ immutable
```

We will study immutability as a design concept in more detail on Day 26.

---

# 37. Object Identity vs Object State

These are different concepts.

Two separate objects can have the same state:

```text
Person A
name = "Alice"

Person B
name = "Alice"
```

but still have different identities.

Similarly, one object can change its state over time while remaining the same object.

Example:

```text
same Counter object

value = 0
   ↓
value = 1
   ↓
value = 2
```

The state changes.

The object identity does not.

---

# 38. Reference Identity with `==`

For object references:

```java
first == second
```

asks:

> Do these references refer to the same object?

Example:

```java
Person first = new Person();
Person second = first;

System.out.println(first == second);
```

Output:

```text
true
```

But:

```java
Person first = new Person();
Person second = new Person();

System.out.println(first == second);
```

Output:

```text
false
```

even if their fields contain identical values.

---

# 39. `equals()` Preview

All Java objects ultimately have an `equals()` method inherited through `Object`.

However, logical equality depends on how the class defines `equals()`.

Do not assume:

```java
equals()
```

always means:

```text
all fields have equal values
```

We will study:

```text
Object
equals()
hashCode()
toString()
```

properly on Day 13.

For now, understand:

```text
==
→ reference identity

equals()
→ behaviour depends on the class implementation
```

---

# 40. Object Creation vs Reference Declaration

These statements are very different:

```java
Person person;
```

and:

```java
Person person = new Person();
```

The first declares a local reference variable.

The second creates an object and stores its reference.

Likewise:

```java
Person person = null;
```

creates no `Person` object.

It creates a reference variable whose current value is `null`.

---

# 41. One Object Can Have Multiple References

Example:

```java
Person first = new Person();
Person second = first;
Person third = second;
```

Conceptually:

```text
first ──────┐
second ─────┼────> Person object
third ──────┘
```

There are:

```text
3 reference variables
1 Person object
```

This distinction is a common interview topic.

---

# 42. One Reference Variable Can Refer to Different Objects Over Time

Example:

```java
Person person = new Person();
```

Initially:

```text
person → Object A
```

Then:

```java
person = new Person();
```

Now:

```text
person → Object B
```

The variable is the same variable.

The referenced object changed.

If no reachable references remain to Object A, it may eventually become eligible for garbage collection.

Garbage collection will be studied later.

---

# 43. Anonymous Object Creation

An object can be created without storing its reference in a named variable.

Example:

```java
new Printer().print("Hello");
```

The newly created `Printer` object is used immediately.

However, if an object needs to be reused, storing its reference is usually clearer.

---

# 44. Class Members Preview

Classes can contain different kinds of members, including:

```text
fields
methods
constructors
nested types
```

Over the next several days, we will progressively study these.

For Day 6, focus mainly on:

```text
instance fields
instance methods
objects
references
```

---

# 45. Class Design: Data + Behaviour

A weak beginner design often treats a class as only a bag of public data:

```java
class BankAccount {
    double balance;
}
```

and modifies everything externally:

```java
account.balance -= 100;
```

A more object-oriented direction is to associate behaviour with the object:

```java
account.withdraw(100);
```

This allows the class to control how its state changes.

We will formalise this idea when studying encapsulation on Day 8.

---

# 46. Behaviour Should Belong Where It Makes Sense

Consider:

```java
class Rectangle {

    double width;
    double height;

    double calculateArea() {
        return width * height;
    }
}
```

The area calculation naturally depends on the Rectangle's state.

Therefore the behaviour can belong to the `Rectangle` class.

This is preferable to unnecessarily scattering related behaviour throughout unrelated code.

---

# 47. Objects Model Concepts, Not Just Real-World Things

An object does not have to represent a physical object.

Java classes can represent concepts such as:

```text
User
Order
Payment
Configuration
ValidationResult
HttpRequest
Session
Coordinate
DateRange
```

OOP is not simply about copying real-world nouns into code.

Classes should represent useful responsibilities and abstractions in the software.

---

# 48. Avoid the "Everything Must Be a Class" Mental Model

Java uses classes extensively, but good object-oriented design does not mean creating a class for every noun or every tiny operation.

A useful class should normally have a meaningful responsibility in the system.

Good design involves:

```text
responsibilities
relationships
cohesion
encapsulation
abstraction
```

These concepts will become clearer later.

---

# 49. Common Mistakes

## Mistake 1 — Saying a variable is the object

Consider:

```java
Person person = new Person();
```

`person` is a reference variable.

The object is created by:

```java
new Person()
```

---

## Mistake 2 — Thinking assignment copies the object

```java
Person second = first;
```

does not create a new `Person`.

It copies the reference value.

---

## Mistake 3 — Saying objects are passed by reference

Java is always pass-by-value.

Object reference values are passed by value.

---

## Mistake 4 — Confusing object identity with state

Two objects can contain identical state while still being different objects.

---

## Mistake 5 — Dereferencing `null`

```java
person.name
```

when:

```java
person == null
```

causes `NullPointerException`.

---

## Mistake 6 — Assuming instance fields behave like local variables

Instance fields receive default values.

Local variables require definite assignment before reading.

---

## Mistake 7 — Assuming `equals()` always compares all fields

Equality semantics depend on the class implementation.

---

## Mistake 8 — Confusing composition with inheritance

Basic mental model:

```text
composition → has-a
inheritance → is-a
```

They represent different relationships.

---

# 50. Mental Model — Class and Objects

Given:

```java
class Car {
    String brand;
    int speed;
}
```

and:

```java
Car first = new Car();
Car second = new Car();
```

think:

```text
Class definition
     │
     ├──────────────┐
     ▼              ▼

first           second
  │               │
  ▼               ▼
Car Object A    Car Object B
brand = null   brand = null
speed = 0      speed = 0
```

The class defines the type.

Each object has its own instance state.

---

# 51. Mental Model — Reference Assignment

```java
Person first = new Person();
Person second = first;
```

Think:

```text
first ───────┐
             ▼
         Person object
             ▲
second ──────┘
```

NOT:

```text
first  → Person object A
second → copied Person object B
```

No object copy occurs automatically.

---

# 52. Mental Model — Pass-by-Value

```java
static void modify(Person person) {
    person.name = "Bob";
}

Person user = new Person();
modify(user);
```

Think:

```text
user
 │
 │ copied reference value
 │
 ├──────────────┐
 ▼              ▼

Person object ← person
```

There are two variables:

```text
user
person
```

but they initially contain reference values to the same object.

Therefore mutation can be visible to the caller.

---

# 53. Day 6 Summary

I should remember:

1. A class defines a type.
2. An object is a runtime instance of a class.
3. `new` creates an object.
4. A reference variable is not the object itself.
5. Fields represent object state.
6. Instance methods represent behaviour associated with an object.
7. Each object normally has its own instance field state.
8. Instance fields receive default values.
9. Local variables require definite assignment before reading.
10. Multiple objects can be created from the same class.
11. Multiple references can refer to one object.
12. Reference assignment does not copy an object.
13. Aliasing occurs when multiple references refer to the same object.
14. `null` means a reference currently refers to no object.
15. Dereferencing `null` can cause `NullPointerException`.
16. Java is always pass-by-value.
17. Passing an object means copying its reference value.
18. A method can mutate a shared object through its copied reference.
19. Reassigning a parameter does not reassign the caller's variable.
20. Objects can contain references to other objects.
21. Composition represents a has-a relationship at a basic level.
22. Objects can collaborate by calling methods on each other.
23. Object identity and object state are different concepts.
24. `==` checks reference identity for objects.
25. `equals()` semantics depend on the class implementation.
26. Classes should represent meaningful responsibilities and abstractions.

The most important mental model is:

> **A reference variable is not the object. It stores a reference value that can refer to an object.**

This explains:

- object assignment;
- aliasing;
- `null`;
- method argument behaviour;
- object identity;
- shared mutation.