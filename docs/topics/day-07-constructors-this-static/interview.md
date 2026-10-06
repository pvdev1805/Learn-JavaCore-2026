# Day 07 — Constructors, `this` & `static`: Interview Notes

## Purpose

This document covers common Java interview questions about:

- constructors;
- default constructors;
- no-argument constructors;
- parameterized constructors;
- constructor overloading;
- constructor chaining;
- `this`;
- `this(...)`;
- instance members;
- static fields;
- static methods;
- static initialization;
- class-level versus object-level state.

---

# 1. Constructors

## Q1. What is a constructor in Java?

### Short Answer

A constructor is a special class member used during object creation to initialize a newly created object.

Example:

```java
class Person {

    String name;

    Person(String name) {
        this.name = name;
    }
}
```

---

## Q2. What are the main characteristics of a constructor?

### Answer

A constructor:

- has the same name as its class;
- has no return type;
- can accept parameters;
- can be overloaded;
- participates in object initialization.

---

## Q3. Is a constructor a method?

### Short Answer

No.

A constructor is a special class member used during object initialization, while a method defines behaviour that can be invoked normally.

---

## Q4. Does a constructor have a return type?

### Answer

No.

Not even:

```java
void
```

---

## Q5. What is this?

```java
void Person() {
}
```

### Answer

It is a method named `Person` with a `void` return type.

It is not a constructor.

---

# 2. Default Constructor

## Q6. What is a default constructor?

### Short Answer

A default constructor is a no-argument constructor automatically provided by the compiler when a class declares no constructors.

---

## Q7. Does every Java class automatically receive a default constructor?

### Answer

No.

The compiler provides one only when the class declares no constructor.

---

## Q8. What happens here?

```java
class Person {

    Person(String name) {
    }
}
```

Can I write:

```java
new Person();
```

### Answer

No.

Because the class explicitly declares a constructor, the compiler does not provide the default no-argument constructor.

---

## Q9. How can I support both forms?

```java
new Person();
new Person("Alice");
```

### Answer

Declare both constructors:

```java
Person() {
}

Person(String name) {
}
```

---

## Q10. Is every no-argument constructor a default constructor?

### Answer

No.

A no-argument constructor simply has zero parameters.

The term default constructor specifically refers to the one automatically provided by the compiler when no constructor is declared.

---

# 3. Parameterized Constructors

## Q11. What is a parameterized constructor?

### Answer

A constructor that accepts one or more parameters.

Example:

```java
Person(String name, int age) {
    this.name = name;
    this.age = age;
}
```

---

## Q12. Why use constructors instead of assigning every field after object creation?

### Answer

Constructors can establish required initial state immediately during object creation.

They can also centralize initialization and validation logic.

---

# 4. Constructor Overloading

## Q13. Can constructors be overloaded?

### Answer

Yes.

Example:

```java
Student() {
}

Student(String name) {
}

Student(String name, int age) {
}
```

---

## Q14. What determines whether constructors are overloaded?

### Answer

Their parameter lists must differ in number, types, or order of parameter types.

Changing only parameter names does not create another overload.

---

## Q15. Is this valid?

```java
Student(String name) {
}

Student(String studentName) {
}
```

### Answer

No.

The parameter types are identical.

Changing the parameter name does not change the constructor signature.

---

# 5. Constructor Chaining

## Q16. What is constructor chaining?

### Short Answer

Constructor chaining occurs when one constructor invokes another constructor as part of object initialization.

Within the same class, this can be done using:

```java
this(...)
```

---

## Q17. What does `this(...)` do?

### Answer

It invokes another constructor in the same class.

Example:

```java
Student() {
    this("Unknown", 0);
}
```

---

## Q18. Where must `this(...)` appear?

### Answer

It must be the first statement in the constructor.

---

## Q19. Is this valid?

```java
Student() {
    System.out.println("Creating");
    this("Unknown");
}
```

### Answer

No.

`this(...)` must be the first statement.

---

## Q20. Can constructors recursively call each other forever?

### Answer

No.

A constructor invocation cycle is invalid and results in a compile-time error.

---

## Q21. Does constructor chaining create multiple objects?

### Answer

No.

The chained constructors participate in initializing the same object.

For example:

```java
Student() {
    this("Unknown");
}

Student(String name) {
    this(name, 0);
}
```

Calling:

```java
new Student();
```

does not create three Student objects.

---

# 6. `this`

## Q22. What does `this` mean in Java?

### Short Answer

In an instance context, `this` refers to the current object.

---

## Q23. Why is `this` commonly used in constructors?

### Answer

To distinguish instance fields from parameters with the same names.

Example:

```java
Person(String name) {
    this.name = name;
}
```

Here:

```text
this.name
```

is the field.

```text
name
```

is the parameter.

---

## Q24. What is wrong here?

```java
Person(String name) {
    name = name;
}
```

### Answer

The parameter shadows the field.

The statement assigns the parameter to itself.

It does not initialize the instance field.

---

## Q25. Is `this` always required when accessing an instance field?

### Answer

No.

If there is no naming conflict:

```java
value++;
```

can be equivalent to:

```java
this.value++;
```

inside an instance context.

---

## Q26. Can `this` be passed as an argument?

### Answer

Yes.

`this` is a reference to the current object.

Example:

```java
service.register(this);
```

---

## Q27. Can a method return `this`?

### Answer

Yes.

Example:

```java
Counter increment() {
    value++;
    return this;
}
```

This can support method chaining.

---

## Q28. Can `this` be used inside a static method?

### Answer

No.

A static method has no implicit current object.

Therefore there is no `this` reference.

---

# 7. Instance Members

## Q29. What is an instance field?

### Short Answer

A field associated with individual instances of a class.

Each object normally has its own value for that field.

---

## Q30. What is an instance method?

### Short Answer

A method invoked in the context of a particular object.

It can directly access that object's instance members.

---

# 8. Static Fields

## Q31. What does `static` mean for a field?

### Short Answer

The field is associated with the class rather than being an ordinary per-instance field.

---

## Q32. Are static fields copied into every object?

### Answer

No.

A static field represents class-level state rather than separate ordinary instance state for each object.

---

## Q33. Give a common use case for a static field.

### Answer

Tracking information shared across instances.

Example:

```java
class Student {

    static int count;

    Student() {
        count++;
    }
}
```

---

## Q34. How should a static field normally be accessed?

### Answer

Through the class name:

```java
Student.count
```

This makes its class-level nature clear.

---

# 9. Static Methods

## Q35. What is a static method?

### Short Answer

A method associated with the class rather than requiring a particular instance.

Example:

```java
Math.max(10, 20);
```

---

## Q36. Does a static method require an object to be called?

### Answer

No.

It can normally be invoked through the class:

```java
MathHelper.square(5);
```

---

## Q37. Why can't a static method directly access an instance field?

### Answer

An instance field belongs to a particular object.

A static method has no implicit current instance, so there is no way to know which object's field should be accessed.

---

## Q38. Can a static method access a static field?

### Answer

Yes.

Both belong to the class-level context.

---

## Q39. Can an instance method access a static field?

### Answer

Yes.

An instance method can access both instance members and static members.

Using the class name for static members can make the code clearer.

---

## Q40. Can a static method access instance data at all?

### Answer

Yes, if it has an explicit object reference.

Example:

```java
static void printName(Person person) {
    System.out.println(person.name);
}
```

The static method accesses the field through:

```java
person
```

rather than through an implicit `this`.

---

# 10. `static` vs `final`

## Q41. Does `static` mean constant?

### Answer

No.

`static` means class-level.

`final` prevents reassignment after initialization.

Example:

```java
static int count;
```

can change.

---

## Q42. What does `static final` commonly represent?

### Answer

A class-level constant.

Example:

```java
static final int MAX_RETRIES = 3;
```

---

## Q43. Does a `static final` object reference make the object immutable?

### Answer

No.

Example:

```java
static final StringBuilder BUILDER =
        new StringBuilder();
```

This prevents:

```java
BUILDER = new StringBuilder();
```

but the referenced object can still be mutated:

```java
BUILDER.append("Java");
```

`final` reference and object immutability are different concepts.

---

# 11. Static Initialization

## Q44. What is a static initialization block?

### Answer

A block used for class-level initialization logic.

Example:

```java
static {
    configuration = loadConfiguration();
}
```

It executes as part of class initialization.

---

## Q45. Does a static initialization block execute every time an object is created?

### Answer

No.

It belongs to class initialization, not per-object construction.

---

# 12. `main()` Revisited

## Q46. Why is `main()` static?

### Short Answer

Because the Java launcher can invoke the entry point without first creating an instance of the application class.

---

## Q47. Can `main()` directly access an instance field?

Given:

```java
public class Application {

    String name = "Java";

    public static void main(String[] args) {
        System.out.println(name);
    }
}
```

### Answer

No.

`main()` is static.

It has no implicit `Application` instance.

It would need an explicit object:

```java
Application app =
        new Application();

System.out.println(app.name);
```

---

# 13. Constructor Validation

## Q48. Can constructors contain validation logic?

### Answer

Yes.

Example:

```java
Student(String name, int age) {

    if (age < 0) {
        throw new IllegalArgumentException(
                "Age cannot be negative"
        );
    }

    this.name = name;
    this.age = age;
}
```

A constructor can reject invalid initialization.

---

## Q49. What should ideally be true after successful construction?

### Answer

The object should satisfy the invariants required for its valid initial state.

For example, required fields should be initialized and invalid values should ideally have been rejected.

---

# 14. Tricky Output Questions

## Q50. What is the output?

```java
class Counter {

    static int count = 0;

    Counter() {
        count++;
    }
}

new Counter();
new Counter();
new Counter();

System.out.println(Counter.count);
```

### Answer

```text
3
```

All constructor executions update the same static field.

---

## Q51. What happens here?

```java
class Person {

    String name;

    Person(String name) {
        name = name;
    }
}

Person person =
        new Person("Alice");

System.out.println(person.name);
```

### Answer

It prints:

```text
null
```

The parameter shadows the field.

```java
name = name;
```

assigns the parameter to itself.

The field remains at its default value:

```text
null
```

---

## Q52. How should Q51 be fixed?

### Answer

```java
Person(String name) {
    this.name = name;
}
```

---

## Q53. What happens here?

```java
class Person {

    Person(String name) {
    }
}

Person person =
        new Person();
```

### Answer

Compile-time error.

Because a constructor was explicitly declared, the compiler does not provide a default no-argument constructor.

---

## Q54. What is the output?

```java
class Example {

    static int value = 10;

    void change() {
        value = 20;
    }
}

Example first = new Example();
Example second = new Example();

first.change();

System.out.println(second.value);
```

### Answer

```text
20
```

`value` is static, so both references access the same class-level field.

However, it is clearer to write:

```java
Example.value
```

rather than:

```java
second.value
```

---

## Q55. What is the output?

```java
class Example {

    int value = 10;

    void change() {
        value = 20;
    }
}

Example first = new Example();
Example second = new Example();

first.change();

System.out.println(second.value);
```

### Answer

```text
10
```

`value` is an instance field.

`first` and `second` refer to separate objects with independent instance state.

---

# 15. Constructor Chaining Question

## Q56. What happens when this executes?

```java
class Student {

    Student() {
        this("Unknown");
        System.out.println("A");
    }

    Student(String name) {
        System.out.println("B");
    }
}

new Student();
```

### Answer

Output:

```text
B
A
```

The no-argument constructor first invokes:

```java
Student(String name)
```

After that constructor returns, execution continues in the no-argument constructor.

---

## Q57. Does `this(...)` create another object?

### Answer

No.

It invokes another constructor as part of initializing the same object.

---

# 16. `this` vs `this(...)`

## Q58. What is the difference between `this` and `this(...)`?

### Answer

`this` is a reference to the current object.

Example:

```java
this.name
```

`this(...)` invokes another constructor in the same class.

Example:

```java
this("Unknown", 0);
```

---

# 17. `this(...)` vs `super(...)`

## Q59. What is the basic difference between `this(...)` and `super(...)`?

### Answer

```java
this(...)
```

invokes another constructor in the same class.

```java
super(...)
```

invokes a constructor of the superclass.

`super` will be covered properly when studying inheritance.

---

## Q60. Can a constructor directly call both `this(...)` and `super(...)`?

### Answer

No.

An explicit constructor invocation must be first, so a constructor cannot directly contain both as separate constructor-invocation statements.

If `this(...)` is used, the constructor chain eventually reaches superclass initialization.

---

# 18. Common Interview Traps

## Trap 1

> Constructors return objects.

❌ Imprecise.

Constructors have no return type.

Object creation expressions produce references, but a constructor is not a method returning the object.

---

## Trap 2

> Every class always gets a default constructor.

❌ Incorrect.

Only when no constructor is declared.

---

## Trap 3

> A default constructor is simply any constructor with zero parameters.

❌ Not technically precise.

A manually written zero-parameter constructor is a no-argument constructor.

The default constructor is compiler-provided.

---

## Trap 4

> `void Person()` is a constructor.

❌ Incorrect.

It is a method.

---

## Trap 5

> `name = name` initializes the field.

Usually ❌ when a parameter shadows the field.

Use:

```java
this.name = name;
```

---

## Trap 6

> `this` means the class.

❌ Incorrect.

`this` refers to the current object.

---

## Trap 7

> `this` can be used inside static methods.

❌ Incorrect.

Static methods have no implicit current object.

---

## Trap 8

> Every object has its own copy of a static field.

❌ Incorrect.

Static fields are class-level state.

---

## Trap 9

> Static means constant.

❌ Incorrect.

`static` and `final` solve different problems.

---

## Trap 10

> Static methods cannot interact with objects.

❌ Incorrect.

They can interact with objects through explicit references.

---

## Trap 11

> `this(...)` creates another object.

❌ Incorrect.

Constructor chaining initializes the same object.

---

## Trap 12

> A constructor can put logging before `this(...)`.

❌ Incorrect.

`this(...)` must be the first statement.

---

# 19. Rapid-Fire Revision

**What is a constructor?**

A special class member used during object initialization.

**Does a constructor have a return type?**

No.

**Is `void Person()` a constructor?**

No.

**When does the compiler provide a default constructor?**

When the class declares no constructors.

**Is every no-arg constructor a default constructor?**

No.

**Can constructors be overloaded?**

Yes.

**What does `this(...)` do?**

Invokes another constructor in the same class.

**Where must `this(...)` appear?**

As the first statement in the constructor.

**What does `this` refer to?**

The current object.

**Why write `this.name = name`?**

To distinguish the instance field from a shadowing parameter.

**Can `this` be used in static methods?**

No.

**What does static mean?**

The member is associated with the class rather than an ordinary individual instance.

**Does each object get its own static field?**

No.

**Does each object normally get its own instance field state?**

Yes.

**Can a static method directly access an instance field?**

Not without an explicit object reference.

**Can an instance method access static members?**

Yes.

**Does static mean immutable?**

No.

**What is commonly used for class constants?**

`static final`.

**Why is `main()` static?**

So it can be invoked without first requiring an application-class instance.

---

# 20. Mini Interview Drills

Answer these without reading the notes.

## Drill 1

Explain why this does not compile:

```java
class User {

    User(String name) {
    }
}

User user = new User();
```

---

## Drill 2

Explain the bug:

```java
class User {

    String name;

    User(String name) {
        name = name;
    }
}
```

---

## Drill 3

What is the difference between:

```java
this
```

and:

```java
this(...)
```

?

---

## Drill 4

What is the output?

```java
class Counter {

    static int count;

    Counter() {
        count++;
    }
}

Counter a = new Counter();
Counter b = new Counter();

System.out.println(Counter.count);
```

---

## Drill 5

What changes if:

```java
static int count;
```

becomes:

```java
int count;
```

?

---

## Drill 6

Why is this invalid?

```java
static void print() {
    System.out.println(this);
}
```

---

## Drill 7

Is this valid?

```java
static void print(User user) {
    System.out.println(user.name);
}
```

If yes, explain why.

---

## Drill 8

Explain the execution order:

```java
User() {
    this("Unknown");
    System.out.println("A");
}

User(String name) {
    System.out.println("B");
}
```

for:

```java
new User();
```

---

# 21. My Weak Points to Watch

During revision, pay particular attention to:

1. Constructor vs method.
2. No return type for constructors.
3. Default constructor vs no-argument constructor.
4. When the compiler provides the default constructor.
5. Constructor overloading.
6. Constructor chaining.
7. `this(...)` must be first.
8. Constructor chaining initializes the same object.
9. `this` means current object.
10. `this.field` vs shadowing parameter.
11. `this` cannot be used in static context.
12. Instance fields vs static fields.
13. Instance methods vs static methods.
14. Class-level state vs object-level state.
15. Static methods have no implicit instance.
16. Static methods can still use explicit object references.
17. `static` does not mean constant.
18. `static final` reference does not necessarily mean immutable object.
19. Shared mutable static state can be dangerous.
20. Why `main()` is static.

---

# 22. Interview English Vocabulary

Useful terms:

- constructor
- object initialization
- default constructor
- no-argument constructor
- parameterized constructor
- overloaded constructor
- constructor overloading
- constructor chaining
- current object
- field shadowing
- instance member
- static member
- class-level state
- object-level state
- shared state
- static field
- static method
- static initialization
- initialization block
- invariant
- explicit reference
- implicit instance
- method chaining

Useful answer patterns:

> **A constructor is a special class member used during object initialization.**

> **Constructors have no return type, not even `void`.**

> **The compiler provides a default constructor only when the class declares no constructors.**

> **A no-argument constructor is not necessarily a compiler-provided default constructor.**

> **`this` refers to the current object in an instance context.**

> **`this(...)` invokes another constructor in the same class.**

> **The parameter shadows the field, so `this.field` explicitly accesses the current object's field.**

> **A static member belongs to the class-level context rather than ordinary per-instance state.**

> **A static method has no implicit current object, so it cannot use `this`.**

> **Static does not mean immutable; `static` and `final` have different meanings.**

---

# 23. Strong Interview Answer — Constructor

### Question

What is a constructor, and how is it different from a method?

### Good Answer

> A constructor is a special class member used during object creation to initialize a new object. It has the same name as the class and has no return type. Constructors can be overloaded. A normal method, on the other hand, defines behaviour, has a return type including possibly `void`, and is invoked using normal method invocation.

---

# 24. Strong Interview Answer — Default Constructor

### Question

Does every Java class have a default constructor?

### Good Answer

> Not necessarily. If a class declares no constructors, the compiler provides a default constructor. Once I explicitly declare any constructor, the compiler no longer provides that default constructor. If I still need a no-argument constructor, I must declare one myself.

---

# 25. Strong Interview Answer — `this`

### Question

What does `this` mean in Java?

### Good Answer

> In an instance context, `this` is a reference to the current object. It is commonly used to distinguish instance fields from parameters with the same names, such as `this.name = name`. It can also be passed or returned like another object reference, but it cannot be used from a static context because a static method has no implicit current instance.

---

# 26. Strong Interview Answer — Static

### Question

What is the difference between static and instance members?

### Good Answer

> Instance members are associated with individual objects, so different instances can have different instance state. Static members are associated with the class-level context rather than ordinary individual instances. A static method therefore does not have an implicit current object and cannot directly access instance fields unless it has an explicit reference to an object.

---

# 27. Strong Interview Answer — Constructor Chaining

### Question

What is constructor chaining?

### Good Answer

> Constructor chaining is when one constructor invokes another constructor as part of object initialization. Within the same class I can use `this(...)`, which must be the first statement in the constructor. This is useful for centralizing initialization logic and avoiding duplication. The chained constructors participate in initializing the same object; they do not create separate objects.

---

# 28. Static vs Instance Diagram

Given:

```java
class Student {

    static int count;

    String name;
}
```

and:

```java
Student first = new Student();
Student second = new Student();

first.name = "Alice";
second.name = "Bob";
```

Think:

```text
                   Student class
                   ┌───────────┐
                   │ count = 2 │
                   └───────────┘


first ────────────> Student Object A
                    ┌────────────────┐
                    │ name = "Alice" │
                    └────────────────┘


second ───────────> Student Object B
                    ┌───────────────┐
                    │ name = "Bob"  │
                    └───────────────┘
```

Do not think:

```text
Object A → own count
Object B → own count
```

because `count` is static.

---

# 29. Constructor Chaining Diagram

Given:

```java
Student() {
    this("Unknown");
}

Student(String name) {
    this(name, 0);
}

Student(String name, int age) {
    this.name = name;
    this.age = age;
}
```

Calling:

```java
new Student();
```

conceptually:

```text
Create one Student object
        │
        ▼
Student()
        │
        ▼
Student("Unknown")
        │
        ▼
Student("Unknown", 0)
        │
        ▼
initialize fields
        │
        ▼
same Student object
```

Important:

```text
3 constructor executions
≠
3 objects
```

---

# 30. Final Self-Check

Before considering Day 7 complete, I should be able to explain:

1. what a constructor is;
2. constructor vs method;
3. why constructors have no return type;
4. why `void Person()` is not a constructor;
5. what a default constructor is;
6. default constructor vs no-argument constructor;
7. when the compiler provides a default constructor;
8. parameterized constructors;
9. constructor overloading;
10. constructor signatures;
11. constructor chaining;
12. what `this(...)` does;
13. why `this(...)` must be first;
14. why recursive constructor invocation is invalid;
15. what `this` means;
16. `this.field` and variable shadowing;
17. when `this` is optional;
18. passing `this`;
19. returning `this`;
20. why static methods cannot use `this`;
21. instance fields;
22. static fields;
23. instance methods;
24. static methods;
25. class-level vs object-level state;
26. why static methods cannot directly access instance fields;
27. how static methods can use explicit object references;
28. why static does not mean constant;
29. `static final`;
30. static initialization;
31. constructor validation;
32. why `main()` is static.

Most importantly, I should be able to explain this code:

```java
class Student {

    static int count;

    String name;

    Student() {
        this("Unknown");
    }

    Student(String name) {
        this.name = name;
        count++;
    }
}
```

and:

```java
Student first =
        new Student();

Student second =
        new Student("Alice");
```

After these statements:

```text
first.name  → "Unknown"
second.name → "Alice"
Student.count → 2
```

because:

1. `new Student()` invokes the no-argument constructor;
2. that constructor chains to `Student(String)`;
3. `this.name = name` initializes the current object's instance field;
4. `count++` modifies the shared static field;
5. the second object has its own `name`;
6. both constructor executions increment the same class-level `count`.

If I can explain all of this clearly, I understand the core concepts of Day 7.