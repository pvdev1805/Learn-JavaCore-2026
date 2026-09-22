# Day 06 — Classes & Objects: Interview Notes

## Purpose

This document contains interview questions related to:

- classes;
- objects;
- instances;
- reference variables;
- fields;
- instance methods;
- object state;
- object behaviour;
- object identity;
- reference assignment;
- aliasing;
- `null`;
- object parameter passing;
- basic composition;
- object interaction.

The most important mental model is:

> **A reference variable is not the object itself. It stores a reference value that can refer to an object.**

---

# 1. Classes

## Q1. What is a class in Java?

### Short Answer

A class is a type definition that describes the state and behaviour that its objects can have.

State is commonly represented by fields.

Behaviour is commonly represented by methods.

---

## Q2. Does declaring a class automatically create an object?

### Answer

No.

A class defines a type.

Objects are created separately, commonly using `new`.

Example:

```java
class Person {
    String name;
}
```

does not itself create a particular `Person` instance.

---

## Q3. What can a class contain?

### Short Answer

A class can contain members such as:

- fields;
- methods;
- constructors;
- nested types.

For Day 6, the main focus is instance fields and instance methods.

---

# 2. Objects

## Q4. What is an object?

### Short Answer

An object is a runtime instance of a class.

It can contain state defined by instance fields and provide behaviour through instance methods.

---

## Q5. What is the difference between a class and an object?

### Short Answer

A class defines a type and its structure and behaviour.

An object is a particular runtime instance of that class.

---

## Q6. What does "instance" mean?

### Answer

An instance is an object created from a particular class.

For example:

```java
Person person = new Person();
```

the created object is an instance of `Person`.

---

# 3. Object Creation

## Q7. What does `new` do?

### Short Answer

At a high level, `new` creates a new object and produces a reference to that object.

Example:

```java
Person person = new Person();
```

Detailed constructor execution and object initialisation will be studied on Day 7.

---

## Q8. Explain this statement.

```java
Person person = new Person();
```

### Answer

`Person` is the reference type.

`person` is a reference variable.

`new Person()` creates a `Person` object and produces a reference to it.

That reference is assigned to `person`.

---

## Q9. Is `person` the object?

Given:

```java
Person person = new Person();
```

### Answer

Strictly speaking, no.

`person` is a reference variable.

It stores a reference value that refers to the created `Person` object.

---

# 4. Fields

## Q10. What is a field?

### Short Answer

A field is a variable declared as a member of a class.

Instance fields represent part of an object's state.

---

## Q11. What is an instance field?

### Answer

An instance field is associated with an instance of a class.

Different objects can have different values for their instance fields.

Example:

```java
class Person {
    String name;
}
```

Two `Person` objects can have different `name` values.

---

## Q12. Do instance fields receive default values?

### Answer

Yes.

Examples include:

```text
numeric primitive → 0 / 0.0
boolean           → false
char              → '\u0000'
reference         → null
```

---

## Q13. Do local variables receive the same automatic usable defaults?

### Answer

No.

Local variables must be definitely assigned before they can be read.

This differs from instance fields.

---

# 5. Methods and Behaviour

## Q14. What is an instance method?

### Short Answer

An instance method is a method that executes in the context of a particular object.

It can operate on that object's instance state.

---

## Q15. What is meant by object state and behaviour?

### Answer

State describes the data currently held by an object, usually through fields.

Behaviour describes operations the object can perform, usually through methods.

Example:

```java
class BankAccount {

    double balance;

    void deposit(double amount) {
        balance += amount;
    }
}
```

`balance` represents state.

`deposit()` represents behaviour.

---

# 6. Multiple Objects

## Q16. Can multiple objects be created from the same class?

### Answer

Yes.

Example:

```java
Person first = new Person();
Person second = new Person();
```

These are normally two separate objects with independent instance state.

---

## Q17. If two objects come from the same class, do they share their instance fields?

### Short Answer

No.

Each object normally has its own instance field state.

Static fields are different and will be studied on Day 7.

---

# 7. Object Identity

## Q18. Can two objects have the same field values but still be different objects?

### Answer

Yes.

Object state and object identity are different concepts.

Example:

```java
Person first = new Person();
Person second = new Person();

first.name = "Alice";
second.name = "Alice";
```

They can have equivalent state while:

```java
first == second
```

is `false`.

---

## Q19. What does `==` compare for object references?

### Short Answer

Reference identity.

It asks whether the two references refer to the same object.

---

## Q20. Does `==` compare all fields inside objects?

### Answer

No.

For object references, `==` compares whether the references refer to the same object.

---

# 8. Reference Assignment

## Q21. What happens here?

```java
Person first = new Person();
Person second = first;
```

### Answer

The reference value stored in `first` is copied into `second`.

Both variables then refer to the same `Person` object.

No second `Person` object is created.

---

## Q22. Does assigning one object reference variable to another copy the object?

### Answer

No.

It copies the reference value.

---

## Q23. What is aliasing?

### Short Answer

Aliasing occurs when multiple references refer to the same object.

Example:

```java
Person first = new Person();
Person second = first;
```

`first` and `second` are aliases for the same object.

---

# 9. Reference Reassignment

## Q24. What happens here?

```java
Person first = new Person();
Person second = first;

second = new Person();
```

### Answer

Initially both variables refer to the same object.

After:

```java
second = new Person();
```

`second` refers to a newly created object.

`first` continues to refer to the original object.

---

## Q25. Does reassigning one reference change another reference?

### Answer

No.

Reference variables are separate variables.

Changing the reference value stored in one variable does not automatically change another variable.

---

# 10. `null`

## Q26. What does `null` mean in Java?

### Short Answer

For a reference variable, `null` means that it currently does not refer to an object.

---

## Q27. Is `null` an object?

### Answer

No.

`null` represents the absence of an object reference.

---

## Q28. What happens here?

```java
Person person = null;

person.printDetails();
```

### Answer

A `NullPointerException` is thrown at runtime because the program attempts to invoke an instance method through a null reference.

---

## Q29. How can you perform a basic null check?

### Answer

```java
if (person != null) {
    person.printDetails();
}
```

---

# 11. Objects and Pass-by-Value

## Q30. Are objects passed by reference in Java?

### Short Answer

No.

Java is always pass-by-value.

When an object is supplied as an argument, the reference value is copied into the method parameter.

---

## Q31. Why can a method modify an object passed by the caller?

### Short Answer

Because the copied reference value can refer to the same object as the caller's reference.

The method can therefore mutate that shared object.

---

## Q32. Explain this code.

```java
static void rename(Person person) {
    person.name = "Bob";
}

Person user = new Person();
user.name = "Alice";

rename(user);

System.out.println(user.name);
```

### Answer

The output is:

```text
Bob
```

`user` and the parameter `person` are different variables, but their reference values refer to the same `Person` object.

`rename()` modifies that shared object's `name` field.

---

## Q33. Does this replace the caller's object reference?

```java
static void replace(Person person) {
    person = new Person();
}
```

### Answer

No.

`person` is a local parameter variable.

Reassigning it does not change the reference value stored in the caller's variable.

---

## Q34. What is the difference between mutating an object and reassigning a reference?

### Answer

Mutation changes the state of the object:

```java
person.name = "Bob";
```

Reference reassignment changes which object a variable refers to:

```java
person = new Person();
```

These are fundamentally different operations.

---

# 12. Returning Objects

## Q35. Can a method return an object?

### Short Answer

A method can return a reference to an object.

Example:

```java
static Person createPerson() {
    return new Person();
}
```

The returned reference can be assigned to a compatible variable.

---

# 13. Objects Containing Objects

## Q36. Can an object contain another object?

### Short Answer

An object can have a field containing a reference to another object.

Example:

```java
class Person {
    Address address;
}
```

A `Person` object can therefore refer to an `Address` object.

---

## Q37. What is an object graph?

### Short Answer

An object graph is a network of objects connected through references.

For example:

```text
Order
  ↓
Customer
  ↓
Address
```

or:

```text
Order
  ↓
OrderItem[]
  ↓
Product
```

---

# 14. Composition

## Q38. What is composition?

### Short Answer

Composition is an object-oriented relationship where an object contains or uses another object as part of its structure or behaviour.

It is commonly associated with a:

```text
has-a
```

relationship.

---

## Q39. Give an example of composition.

### Answer

```java
class Engine {
}

class Car {
    Engine engine;
}
```

A `Car` has an `Engine`.

---

## Q40. What is the basic difference between composition and inheritance?

### Short Answer

At an introductory level:

```text
composition → has-a relationship
inheritance → is-a relationship
```

For example:

```text
Car has an Engine.
Dog is an Animal.
```

Inheritance will be studied later.

---

# 15. Object Interaction

## Q41. Can one object call methods on another object?

### Answer

Yes.

Objects frequently collaborate.

Example:

```java
class Printer {

    void print(String text) {
        System.out.println(text);
    }
}

class Report {

    void printUsing(Printer printer) {
        printer.print("Report");
    }
}
```

The `Report` object uses a `Printer` object.

---

# 16. Local Variables vs Fields

## Q42. What is the difference between an instance field and a local variable?

### Short Answer

An instance field belongs to an object's state and receives a default value.

A local variable belongs to a method or block execution and must be definitely assigned before being read.

---

## Q43. What is the difference between a parameter and a field?

### Answer

A field is part of a class or object's state.

A parameter is a variable that receives an argument value when a method is invoked.

Example:

```java
class Player {

    int health;

    void damage(int amount) {
        health -= amount;
    }
}
```

`health` is a field.

`amount` is a parameter.

---

# 17. Shadowing Preview

## Q44. What is variable shadowing?

### Short Answer

Shadowing occurs when a variable declared in a narrower scope has the same name as another accessible variable, causing the nearer declaration to be used by the simple name.

Example:

```java
class Person {

    String name;

    void rename(String name) {
    }
}
```

The parameter `name` shadows the field name within the method.

---

## Q45. How can the field be distinguished from the parameter?

### Short Answer

Using:

```java
this.name
```

Example:

```java
this.name = name;
```

`this` will be studied properly on Day 7.

---

# 18. Object Lifetime Preview

## Q46. What happens if an object no longer has any reachable references?

### Short Answer

It may become eligible for garbage collection.

This does not mean it is immediately destroyed.

Garbage collection will be studied later.

---

## Q47. Does assigning `null` immediately destroy an object?

### Answer

No.

Example:

```java
person = null;
```

removes that particular reference to the object.

If the object is no longer reachable through any reference path, it may become eligible for garbage collection.

Collection is not necessarily immediate.

---

# 19. Bonus Interview Questions

## Q48. How many objects and references are involved here?

```java
Person first = new Person();
Person second = first;
Person third = second;
```

### Answer

Ignoring unrelated JVM objects, this code explicitly creates:

```text
1 Person object
```

and declares:

```text
3 Person reference variables
```

All three variables refer to the same `Person` object.

---

## Q49. How many `Person` objects are created here?

```java
Person first = new Person();
Person second = new Person();
```

### Answer

Two separate `Person` objects.

---

## Q50. How many `Person` objects are created here?

```java
Person person = null;
```

### Answer

Zero.

No `Person` object is created.

---

## Q51. What happens here?

```java
Person first = new Person();
Person second = first;

second.name = "Alice";

System.out.println(first.name);
```

### Answer

It prints:

```text
Alice
```

because both references refer to the same object.

---

## Q52. What happens here?

```java
Person first = new Person();
Person second = first;

second = new Person();
second.name = "Bob";

System.out.println(first.name);
```

### Answer

Assuming `name` was never assigned on the original object, it prints:

```text
null
```

`second` was reassigned to a new object before changing `name`.

`first` still refers to the original object.

---

## Q53. What is the difference between these two lines?

```java
Person person;
```

and:

```java
Person person = null;
```

### Answer

For a local variable:

```java
Person person;
```

declares the variable without definitely assigning it a value.

```java
Person person = null;
```

explicitly assigns the null reference value.

In the second case, the variable can be read, although dereferencing it would cause `NullPointerException`.

---

## Q54. What is the difference between these two lines?

```java
Person person = null;
```

and:

```java
Person person = new Person();
```

### Answer

The first creates no `Person` object and stores `null`.

The second creates a `Person` object and stores a reference to it.

---

## Q55. Can one object have multiple references pointing to it?

### Answer

Yes.

Example:

```java
Person a = new Person();
Person b = a;
Person c = a;
```

All three references can refer to the same object.

---

## Q56. Can one reference variable point to different objects during its lifetime?

### Answer

Yes.

Example:

```java
Person person = new Person();

person = new Person();
```

The same variable first refers to one object and later refers to another.

---

## Q57. If two references point to the same object, is `==` true?

### Answer

Yes.

Example:

```java
Person first = new Person();
Person second = first;

System.out.println(first == second);
```

prints:

```text
true
```

---

## Q58. If two separate objects have identical fields, is `==` true?

### Answer

No.

`==` checks identity for object references.

Logical equality is a separate concept.

---

## Q59. Is every class supposed to represent a physical real-world object?

### Answer

No.

Classes can represent physical entities, domain concepts, technical abstractions, results, configurations, requests, services, and many other responsibilities.

Examples include:

```text
User
Payment
ValidationResult
Configuration
HttpRequest
DateRange
```

---

## Q60. Is OOP simply putting data and functions inside classes?

### Short Answer

That is part of the syntax, but good object-oriented design goes further.

It considers:

- responsibilities;
- encapsulation;
- abstraction;
- relationships;
- collaboration;
- cohesion;
- polymorphism.

These topics will be developed throughout the OOP section.

---

# 20. Common Interview Traps

## Trap 1

> A class and an object are the same thing.

❌ Incorrect.

A class defines a type.

An object is an instance of that class.

---

## Trap 2

> `Person person` creates a Person object.

❌ Incorrect.

It declares a reference variable.

An object requires creation, such as:

```java
new Person()
```

---

## Trap 3

> The reference variable is the object.

❌ Imprecise.

The variable stores a reference value referring to the object.

---

## Trap 4

> `second = first` copies the object.

❌ Incorrect.

It copies the reference value.

---

## Trap 5

> Java passes objects by reference.

❌ Incorrect.

Java is always pass-by-value.

The object reference value is copied.

---

## Trap 6

> Reassigning a parameter changes the caller's reference.

❌ Incorrect.

The parameter is a separate local variable.

---

## Trap 7

> `null` is an empty object.

❌ Incorrect.

`null` means the reference does not refer to an object.

---

## Trap 8

> Assigning `null` immediately destroys the object.

❌ Incorrect.

It removes one reference.

The object may become eligible for garbage collection if it becomes unreachable.

---

## Trap 9

> Objects with the same fields are automatically equal with `==`.

❌ Incorrect.

`==` checks reference identity.

---

## Trap 10

> Instance fields and local variables both automatically receive usable default values.

❌ Incorrect.

Instance fields receive defaults.

Local variables require definite assignment.

---

# 21. Rapid-Fire Revision

**What is a class?**

A type definition describing state and behaviour.

**What is an object?**

A runtime instance of a class.

**What is an instance?**

An object created from a particular class.

**What does `new` do at a high level?**

Creates an object and produces a reference to it.

**Is a reference variable the object itself?**

No.

**What represents object state?**

Typically instance fields.

**What represents object behaviour?**

Typically methods.

**Can two objects from the same class have different state?**

Yes.

**Do instance fields receive defaults?**

Yes.

**Do local variables receive automatic usable defaults?**

No.

**What does object-reference `==` test?**

Reference identity.

**Does reference assignment copy an object?**

No.

**What is aliasing?**

Multiple references referring to the same object.

**What does `null` mean?**

The reference currently refers to no object.

**What can happen when dereferencing `null`?**

`NullPointerException`.

**Does Java pass objects by reference?**

No.

**What does Java copy when an object is passed as an argument?**

The reference value.

**Can a method mutate a shared object?**

Yes.

**Can parameter reassignment change the caller's reference variable?**

No.

**What is composition?**

An object relationship commonly described as has-a.

**Can objects contain references to other objects?**

Yes.

---

# 22. Mini Interview Drills

Try these without reading the answers.

## Drill 1

Explain every part:

```java
Person person = new Person();
```

Identify:

- type;
- variable;
- object creation;
- reference.

---

## Drill 2

What is printed?

```java
Person first = new Person();
Person second = first;

first.name = "Alice";

System.out.println(second.name);
```

Explain why.

---

## Drill 3

What is printed?

```java
Person first = new Person();
Person second = first;

second = new Person();
second.name = "Bob";

System.out.println(first.name);
```

Assume `name` was never assigned on `first`.

---

## Drill 4

What happens?

```java
Person person = null;

System.out.println(person.name);
```

Explain the difference between:

```text
null reference
```

and:

```text
object with null fields
```

---

## Drill 5

What is printed?

```java
static void rename(Person person) {
    person.name = "Bob";
}

Person user = new Person();
user.name = "Alice";

rename(user);

System.out.println(user.name);
```

Explain using pass-by-value.

---

## Drill 6

What is printed?

```java
static void replace(Person person) {
    person = new Person();
    person.name = "Bob";
}

Person user = new Person();
user.name = "Alice";

replace(user);

System.out.println(user.name);
```

Why?

---

## Drill 7

How many `Person` objects are explicitly created?

```java
Person a = new Person();
Person b = a;
Person c = b;
```

How many reference variables exist?

---

## Drill 8

How many objects are explicitly created here?

```java
Person a = new Person();
Person b = new Person();
Person c = b;
```

How many `Person` reference variables exist?

---

## Drill 9

Explain the relationship:

```java
class Engine {
}

class Car {
    Engine engine;
}
```

Is this closer to:

```text
has-a
```

or:

```text
is-a
```

?

---

## Drill 10

Explain why these can both be true:

```text
Two objects have the same state.

Two objects have different identities.
```

---

# 23. My Weak Points to Watch

During revision, pay particular attention to:

1. Class vs object.
2. Object vs reference variable.
3. `new` creates the object.
4. Reference assignment does not copy objects.
5. Multiple references can refer to one object.
6. Multiple objects can come from one class.
7. Object state vs object identity.
8. Instance fields vs local variables.
9. Default field values.
10. `null` is not an object.
11. Dereferencing `null`.
12. Java is always pass-by-value.
13. Object reference values are passed by value.
14. Mutation vs reference reassignment.
15. Basic composition.
16. Objects can form object graphs.
17. `==` vs logical equality.
18. Do not assume `equals()` semantics before checking the class implementation.

---

# 24. Interview English Vocabulary

Useful terms:

- class
- object
- instance
- instantiate
- object creation
- reference
- reference variable
- reference value
- instance field
- instance method
- object state
- object behaviour
- object identity
- alias
- aliasing
- mutable object
- null reference
- dereference
- shared object
- composition
- has-a relationship
- object graph
- object collaboration
- member
- field
- local variable
- parameter
- shadowing
- garbage-collection eligibility

Useful answer patterns:

> **A class defines a type, while an object is a runtime instance of that class.**

> **The variable stores a reference value; it is not the object itself.**

> **Both reference variables refer to the same object.**

> **The assignment copies the reference value rather than copying the object.**

> **The two objects have equivalent state but different identities.**

> **Java is always pass-by-value, including when object references are involved.**

> **The method receives a copy of the reference value.**

> **The method can mutate the shared object, but reassigning the local parameter does not change the caller's reference.**

> **`null` means that the reference currently refers to no object.**

> **Composition models a relationship where one object contains or uses another object.**

---

# 25. Strong Interview Answer — Class vs Object

### Question

What is the difference between a class and an object?

### Good Answer

> A class defines a type, including the state and behaviour that its instances can have. An object is a particular runtime instance of that class. For example, a `Car` class might define fields such as `brand` and `speed` and methods such as `accelerate()`. Each `Car` object then has its own instance state.

### Possible Follow-Up

Is the variable holding the object itself?

### Answer

> No. For a reference type, the variable stores a reference value that refers to the object.

---

# 26. Strong Interview Answer — Reference Assignment

### Question

What happens when you assign one object variable to another?

### Good Answer

> Java copies the reference value, not the object itself. After the assignment, both variables can refer to the same object. Therefore, if that object is mutable and I modify it through one reference, the change can be observed through the other reference as well.

Example:

```java
Person first = new Person();
Person second = first;

second.name = "Alice";

System.out.println(first.name);
```

Output:

```text
Alice
```

---

# 27. Strong Interview Answer — Pass-by-Value

### Question

Does Java pass objects by reference?

### Good Answer

> No. Java is always pass-by-value. When I pass an object to a method, the value being copied is the object reference. The caller's variable and the method parameter are different variables, but they can refer to the same object. That is why the method can mutate the shared object, while reassigning the parameter does not change the caller's reference.

This distinction is one of the most important Java interview concepts.

---

# 28. Strong Interview Answer — Object Identity

### Question

Can two objects be equal in state but still be different objects?

### Good Answer

> Yes. Object state and object identity are separate concepts. Two objects can contain the same field values while having different identities because they were created as separate objects. Reference `==` checks identity, while logical equality depends on the class's `equals()` implementation.

---

# 29. The Three Diagrams I Must Remember

## Diagram 1 — Two Independent Objects

```java
Person first = new Person();
Person second = new Person();
```

```text
first                second
  │                    │
  ▼                    ▼
Person Object A     Person Object B
```

Therefore:

```java
first == second
```

is:

```text
false
```

---

## Diagram 2 — Two References, One Object

```java
Person first = new Person();
Person second = first;
```

```text
first ───────┐
             ▼
         Person Object
             ▲
second ──────┘
```

Therefore:

```java
first == second
```

is:

```text
true
```

---

## Diagram 3 — Pass-by-Value

```java
static void modify(Person person) {
    person.name = "Bob";
}

Person user = new Person();

modify(user);
```

```text
user ─────────┐
              ▼
          Person Object
              ▲
person ───────┘
```

But:

```text
user
```

and:

```text
person
```

are still separate variables.

They simply contain reference values referring to the same object.

---

# 30. Final Self-Check

Before considering Day 6 complete, I should be able to explain without reading:

1. what a class is;
2. what an object is;
3. class vs object;
4. object vs instance;
5. what `new` does at a high level;
6. object vs reference variable;
7. what a field is;
8. what an instance field is;
9. what an instance method is;
10. state vs behaviour;
11. default field values;
12. field vs local variable;
13. multiple objects from one class;
14. object identity;
15. reference `==`;
16. reference assignment;
17. aliasing;
18. reference reassignment;
19. `null`;
20. `NullPointerException`;
21. passing objects to methods;
22. why Java is still pass-by-value;
23. mutation vs parameter reassignment;
24. returning object references;
25. objects containing references to other objects;
26. object graphs;
27. basic composition;
28. has-a vs is-a at an introductory level;
29. object interaction;
30. equality preview.

Most importantly, I should be able to explain this correctly:

```java
Person first = new Person();
Person second = first;

second.name = "Alice";
second = new Person();
second.name = "Bob";

System.out.println(first.name);
```

The result is:

```text
Alice
```

because:

1. `second = first` copies the reference value;
2. both references initially refer to the same object;
3. `second.name = "Alice"` mutates that shared object;
4. `second = new Person()` then reassigns only `second`;
5. `second.name = "Bob"` modifies the new object;
6. `first` still refers to the original object whose name is `"Alice"`.

If I can explain this without saying "Java passes objects by reference", then I understand the central mental model of Day 6.