# Day 07 — Constructors, `this` & `static`

## Learning Objectives

By the end of this topic, I should be able to:

- explain what a constructor is;
- understand when constructors execute;
- distinguish constructors from methods;
- understand the default constructor provided by the compiler;
- define parameterized constructors;
- overload constructors;
- understand constructor chaining;
- use `this(...)` to invoke another constructor;
- explain why `this(...)` must be the first statement in a constructor;
- understand what the `this` reference represents;
- use `this` to resolve field shadowing;
- use `this` to invoke instance methods;
- understand when `this` cannot be used;
- distinguish instance members from static members;
- explain static fields;
- explain static methods;
- access static members correctly;
- understand why static methods cannot directly access instance members;
- understand class-level state versus object-level state;
- understand static initialization at a basic level;
- explain common constructor and static interview traps.

---

# 1. From Day 6 to Day 7

On Day 6, an object was often initialized like this:

```java
Student student = new Student();

student.name = "Alice";
student.age = 21;
```

This works, but it allows the object to temporarily exist with default state:

```text
name = null
age  = 0
```

Constructors provide a way to initialize an object when it is created.

For example:

```java
Student student =
        new Student("Alice", 21);
```

This makes object creation and initialization part of the same operation.

---

# 2. What Is a Constructor?

A constructor is a special class member used during object creation to initialize a new object.

Example:

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

Usage:

```java
Student student =
        new Student("Alice", 21);
```

The constructor executes as part of creating and initializing the `Student` object.

---

# 3. Constructor Syntax

A constructor:

- has the same name as the class;
- has no return type;
- can have parameters;
- can be overloaded.

Example:

```java
class Person {

    String name;

    Person(String name) {
        this.name = name;
    }
}
```

Notice that there is no:

```java
void
```

or any other return type before:

```java
Person(...)
```

---

# 4. Constructor vs Method

A constructor is not an ordinary method.

Compare:

```java
class Person {

    Person() {
    }

    void printDetails() {
    }
}
```

Key differences:

| Constructor | Method |
|---|---|
| initializes a newly created object | performs behaviour |
| same name as class | can have any valid method name |
| has no return type | has a return type, including `void` |
| invoked as part of object creation | invoked explicitly through normal method invocation |
| cannot be inherited like an ordinary method | methods may be inherited depending on access and inheritance rules |

---

# 5. Constructors Have No Return Type

This is a constructor:

```java
Person() {
}
```

This is NOT a constructor:

```java
void Person() {
}
```

The second declaration is a method named:

```text
Person
```

with return type:

```text
void
```

This is a common interview trap.

---

# 6. The Compiler-Provided Default Constructor

Consider:

```java
class Person {
}
```

If the class declares no constructors, the compiler provides a default constructor.

Conceptually:

```java
Person() {
    super();
}
```

This allows:

```java
Person person = new Person();
```

Important:

> The compiler provides a default constructor only when the class declares no constructor.

---

# 7. What Happens When I Declare a Constructor?

Consider:

```java
class Person {

    Person(String name) {
    }
}
```

Now this will not compile:

```java
Person person = new Person();
```

Why?

Because once a constructor is explicitly declared, the compiler does not automatically add the default no-argument constructor.

If both are needed:

```java
class Person {

    Person() {
    }

    Person(String name) {
    }
}
```

---

# 8. Default Constructor vs No-Argument Constructor

These terms are often casually mixed together, but they are not exactly identical.

A:

```text
no-argument constructor
```

is any constructor with zero parameters.

Example:

```java
Person() {
}
```

A:

```text
default constructor
```

specifically refers to the constructor automatically provided by the compiler when the class declares no constructors.

Therefore:

```java
Person() {
}
```

written manually is a no-argument constructor, but it is not the compiler-provided default constructor.

This distinction is useful in interviews.

---

# 9. Parameterized Constructors

Constructors can accept parameters.

Example:

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

Usage:

```java
Student student =
        new Student("Alice", 21);
```

The arguments:

```text
"Alice"
21
```

are passed to the constructor parameters.

---

# 10. Constructor Overloading

A class can have multiple constructors with different parameter lists.

Example:

```java
class Student {

    String name;
    int age;

    Student() {
    }

    Student(String name) {
        this.name = name;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

This is constructor overloading.

The compiler determines which constructor matches the supplied arguments.

---

# 11. Constructor Signatures

Like overloaded methods, constructors must differ by their parameter lists.

Valid:

```java
Student() {
}

Student(String name) {
}

Student(String name, int age) {
}

Student(int age, String name) {
}
```

Invalid:

```java
Student(String name) {
}

Student(String studentName) {
}
```

Changing only parameter names does not create a different signature.

---

# 12. Constructor Chaining

Constructor chaining means one constructor invokes another constructor as part of initialization.

Within the same class, this can be done using:

```java
this(...)
```

Example:

```java
class Student {

    String name;
    int age;

    Student() {
        this("Unknown", 0);
    }

    Student(String name) {
        this(name, 0);
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

Now:

```java
new Student();
```

eventually reaches:

```java
Student(String name, int age)
```

---

# 13. Why Use Constructor Chaining?

Without chaining:

```java
Student() {
    name = "Unknown";
    age = 0;
}

Student(String name) {
    this.name = name;
    age = 0;
}

Student(String name, int age) {
    this.name = name;
    this.age = age;
}
```

There is duplicated initialization logic.

With chaining:

```java
Student() {
    this("Unknown", 0);
}

Student(String name) {
    this(name, 0);
}

Student(String name, int age) {
    this.name = name;
    this.age = age;
}
```

the main initialization logic is centralized.

---

# 14. `this(...)` Must Be First

A constructor invocation using:

```java
this(...)
```

must be the first statement in the constructor.

This is invalid:

```java
Student() {
    System.out.println("Creating student");

    this("Unknown", 0);
}
```

This is valid:

```java
Student() {
    this("Unknown", 0);

    System.out.println("Student created");
}
```

---

# 15. Recursive Constructor Invocation Is Invalid

Constructors cannot form an endless constructor invocation cycle.

Invalid concept:

```java
Student() {
    this("Unknown");
}

Student(String name) {
    this();
}
```

This creates recursive constructor invocation and fails to compile.

Constructor chaining must eventually reach a constructor that does not invoke another constructor in the same class.

---

# 16. What Is `this`?

Inside an instance context:

```java
this
```

refers to the current object.

Example:

```java
class Person {

    String name;

    void printName() {
        System.out.println(this.name);
    }
}
```

If:

```java
Person first = new Person();
first.name = "Alice";

first.printName();
```

then during that method call:

```text
this
```

refers to the object referenced by:

```text
first
```

---

# 17. `this` and Field Shadowing

Consider:

```java
class Person {

    String name;

    Person(String name) {
        name = name;
    }
}
```

This does not initialize the field as intended.

Inside the constructor, the parameter:

```java
name
```

shadows the field.

Therefore:

```java
name = name;
```

assigns the parameter to itself.

Use:

```java
this.name = name;
```

Here:

```text
this.name
→ instance field

name
→ constructor parameter
```

---

# 18. Why `this.name = name` Is So Common

Example:

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}
```

Using the same names for fields and parameters is common because:

```text
field: name
parameter: name
```

represent the same conceptual property.

`this` removes the ambiguity.

---

# 19. `this` Is Not Always Required

Consider:

```java
class Counter {

    int value;

    void increment() {
        value++;
    }
}
```

This is equivalent in meaning to:

```java
void increment() {
    this.value++;
}
```

when there is no local variable or parameter shadowing `value`.

Therefore `this` is often optional when there is no ambiguity.

---

# 20. Calling Instance Methods with `this`

Inside an instance method:

```java
this.someMethod();
```

can explicitly invoke another instance method on the current object.

Example:

```java
class Account {

    void printOwner() {
        System.out.println("Alice");
    }

    void printDetails() {
        this.printOwner();
    }
}
```

Usually:

```java
printOwner();
```

is sufficient.

The explicit `this.` can sometimes improve clarity.

---

# 21. Passing `this`

Because `this` is a reference to the current object, it can be passed as an argument.

Example:

```java
class User {

    void register(UserService service) {
        service.register(this);
    }
}
```

The receiving method gets a copy of the reference value, following Java's normal pass-by-value semantics.

---

# 22. Returning `this`

An instance method can return:

```java
this
```

Example:

```java
class Counter {

    int value;

    Counter increment() {
        value++;
        return this;
    }
}
```

This can support method chaining:

```java
counter
        .increment()
        .increment()
        .increment();
```

This pattern will appear in many Java APIs.

---

# 23. `this` Cannot Be Used in a Static Context

This is invalid:

```java
class Person {

    String name;

    static void printName() {
        System.out.println(this.name);
    }
}
```

Why?

A static method is associated with the class rather than being invoked on one specific instance.

Therefore there is no current instance represented by:

```java
this
```

inside the static method.

---

# 24. Instance Members

Instance members belong to individual objects.

Example:

```java
class Student {

    String name;

    void printName() {
        System.out.println(name);
    }
}
```

If:

```java
Student first = new Student();
Student second = new Student();
```

each object has its own:

```text
name
```

instance field.

---

# 25. Static Members

A member declared with:

```java
static
```

belongs to the class rather than to each individual instance.

Example:

```java
class Student {

    static String schoolName =
            "Example University";

    String name;
}
```

There is one class-level:

```text
schoolName
```

associated with `Student`, rather than a separate ordinary instance field for every `Student` object.

---

# 26. Static Fields

Example:

```java
class Student {

    static int studentCount;
    String name;
}
```

Every time a student is created, the constructor might update:

```java
studentCount++;
```

Example:

```java
Student() {
    studentCount++;
}
```

Then:

```java
new Student();
new Student();
new Student();
```

can result in:

```text
Student.studentCount = 3
```

The static field represents class-level shared state.

---

# 27. Class-Level vs Object-Level State

Consider:

```java
class Student {

    static String university =
            "Example University";

    String name;
}
```

Conceptually:

```text
Student class
└── university = "Example University"


Student Object A
└── name = "Alice"

Student Object B
└── name = "Bob"
```

`university` is associated with the class.

`name` is associated with each object.

---

# 28. Accessing Static Fields

Static fields should normally be accessed using the class name:

```java
Student.studentCount
```

rather than:

```java
student.studentCount
```

Java may allow access through an instance expression in some situations, but it is misleading because the member belongs to the class.

Prefer:

```java
Student.studentCount
```

---

# 29. Static Methods

A static method belongs to the class.

Example:

```java
class MathHelper {

    static int square(int number) {
        return number * number;
    }
}
```

Usage:

```java
int result =
        MathHelper.square(5);
```

No `MathHelper` object is required.

---

# 30. When Are Static Methods Useful?

Static methods are useful when behaviour does not require the state of a particular instance.

Examples from Java:

```java
Math.max(...)
Integer.parseInt(...)
Arrays.sort(...)
Objects.equals(...)
```

The operation can be performed without a specific utility object.

---

# 31. Static Methods and Instance Fields

Consider:

```java
class Person {

    String name;

    static void printName() {
        System.out.println(name);
    }
}
```

This does not compile.

Why?

`name` belongs to a particular `Person` object.

But:

```java
printName()
```

is static and does not have an implicit current `Person` instance.

The compiler cannot determine:

```text
Which Person object's name?
```

---

# 32. Static Methods Can Access Static Members

This is valid:

```java
class Counter {

    static int count;

    static void printCount() {
        System.out.println(count);
    }
}
```

Both:

```text
count
printCount()
```

belong to the class-level context.

---

# 33. Instance Methods Can Access Static Members

An instance method can access both:

- instance members of its current object;
- static members of its class.

Example:

```java
class Student {

    static String university =
            "Example University";

    String name;

    void printDetails() {
        System.out.println(name);
        System.out.println(university);
    }
}
```

However, explicitly using the class name for static members can improve clarity:

```java
System.out.println(Student.university);
```

---

# 34. Static Methods Can Work with Objects Explicitly

A static method cannot directly access an instance field without an object.

But it can receive an object reference.

Example:

```java
class Person {

    String name;

    static void printPerson(Person person) {
        System.out.println(person.name);
    }
}
```

This is valid.

The static method accesses:

```java
person.name
```

through an explicit object reference.

---

# 35. Static Does Not Mean Constant

This is a common misconception.

```java
static
```

means the member is associated with the class.

It does NOT mean:

```text
cannot change
```

Example:

```java
static int count = 0;

count++;
```

is valid.

For constants, Java commonly combines:

```java
static final
```

Example:

```java
static final int MAX_USERS = 100;
```

---

# 36. `static final` Constants

A class-level constant is commonly declared:

```java
class Configuration {

    static final int MAX_RETRIES = 3;
}
```

Usage:

```java
Configuration.MAX_RETRIES
```

Naming convention for constants commonly uses:

```text
UPPER_SNAKE_CASE
```

Examples:

```text
MAX_RETRIES
DEFAULT_TIMEOUT
MAX_CONNECTIONS
```

The deeper meaning of `final` and immutability should still be distinguished.

A `final` reference cannot be reassigned, but the referenced object may still be mutable.

---

# 37. Static Field Shared State

Static mutable state must be used carefully.

Example:

```java
class Counter {

    static int count;
}
```

Any code that modifies:

```java
Counter.count
```

changes the same class-level state.

This can create:

- hidden dependencies;
- difficult testing;
- concurrency problems;
- global-state-like behaviour.

Static fields are useful, but shared mutable state should not be introduced casually.

---

# 38. Static Utility Classes

Some classes primarily expose static utility methods.

Example:

```java
class NumberUtils {

    static boolean isEven(int number) {
        return number % 2 == 0;
    }
}
```

Usage:

```java
NumberUtils.isEven(10);
```

In real code, utility classes are often designed so that creating instances is unnecessary.

We will not go deeply into utility-class design today.

---

# 39. Static Initialization

Static fields can be initialized directly:

```java
class Configuration {

    static String environment = "development";
}
```

Java also supports static initialization blocks:

```java
class Configuration {

    static String environment;

    static {
        environment = "development";
    }
}
```

A static initialization block executes as part of class initialization.

For Day 7, understand the basic purpose:

> It allows class-level initialization logic.

Detailed JVM class loading and initialization rules are beyond today's scope.

---

# 40. Instance Initialization Preview

Java also supports instance initializer blocks:

```java
class Example {

    {
        System.out.println(
                "Instance initializer"
        );
    }
}
```

These execute during object initialization.

However, they are much less common in everyday application code than constructors.

For interview preparation, know that they exist, but constructors are the main focus.

---

# 41. Basic Initialization Order

At a simplified level, when creating an object:

```java
new Student(...)
```

Java performs object initialization through a defined sequence involving superclass initialization, instance field initializers, instance initializer blocks, and the constructor body.

For today's scope, remember:

```text
object creation
→ superclass construction
→ instance initialization
→ constructor body
```

Do not over-memorize detailed ordering yet.

Inheritance and `super` will be covered on Day 9.

---

# 42. `this(...)` vs `this`

These are related but different.

```java
this
```

means:

```text
reference to the current object
```

Example:

```java
this.name
```

Whereas:

```java
this(...)
```

means:

```text
invoke another constructor in the same class
```

Example:

```java
Student() {
    this("Unknown", 0);
}
```

Do not confuse them.

---

# 43. `this(...)` vs `super(...)` Preview

Inside a constructor:

```java
this(...)
```

invokes another constructor in the same class.

```java
super(...)
```

invokes a constructor of the superclass.

Both constructor invocations have special placement rules.

Inheritance and `super` will be studied properly on Day 9.

---

# 44. Can `this(...)` and `super(...)` Both Appear Directly?

A constructor cannot directly begin with both:

```java
this(...)
```

and:

```java
super(...)
```

because an explicit constructor invocation must be first.

If a constructor uses:

```java
this(...)
```

the chained constructor will eventually reach superclass construction.

This becomes clearer when inheritance is studied.

---

# 45. Constructor Validation

Constructors can validate arguments.

Example:

```java
class Student {

    String name;
    int age;

    Student(String name, int age) {

        if (age < 0) {
            throw new IllegalArgumentException(
                    "Age cannot be negative"
            );
        }

        this.name = name;
        this.age = age;
    }
}
```

This helps prevent an object from being initialized with invalid state.

Exceptions will be studied in depth on Day 20.

---

# 46. Constructors Should Establish Valid State

A useful design principle is:

> After successful construction, an object should ideally satisfy its required invariants.

For example, if a bank account requires:

```text
account number
owner
non-negative initial balance
```

the constructor can help ensure those requirements are satisfied.

This idea becomes especially important when we study encapsulation.

---

# 47. Constructor Overloading vs Method Overloading

Both use the same general compile-time overloading idea.

Constructor:

```java
Student()
Student(String name)
Student(String name, int age)
```

Method:

```java
print()
print(String text)
print(String text, int times)
```

In both cases, the declarations differ by parameter lists.

The major difference is that constructors participate in object initialization and have no return type.

---

# 48. Static Method vs Instance Method

Consider:

```java
class Calculator {

    int previousResult;

    static int add(int a, int b) {
        return a + b;
    }

    void saveResult(int result) {
        previousResult = result;
    }
}
```

`add()`:

```text
does not require a Calculator instance
```

`saveResult()`:

```text
operates on a particular Calculator object's state
```

A useful question when designing a method is:

> Does this behaviour logically require the state or identity of a particular object?

If yes, it is often instance behaviour.

If no, static behaviour may sometimes be appropriate.

---

# 49. The `main()` Method Revisited

From Day 1:

```java
public static void main(String[] args)
```

Now we can better understand:

```java
static
```

The Java launcher can invoke `main()` without first requiring an instance of the application class.

Example:

```java
public class Application {

    public static void main(String[] args) {
        System.out.println("Starting...");
    }
}
```

No:

```java
new Application()
```

is required before invoking the entry point.

---

# 50. Common Mistakes

## Mistake 1 — Giving a constructor a return type

Wrong:

```java
void Person() {
}
```

This declares a method.

Correct:

```java
Person() {
}
```

---

## Mistake 2 — Assuming the compiler always provides a no-argument constructor

Wrong.

The compiler-provided default constructor exists only when no constructor is declared.

---

## Mistake 3 — Confusing default constructor with any no-argument constructor

A manually declared:

```java
Person() {
}
```

is a no-argument constructor, but not the compiler-generated default constructor.

---

## Mistake 4 — Writing `name = name`

Example:

```java
Person(String name) {
    name = name;
}
```

This assigns the parameter to itself.

Use:

```java
this.name = name;
```

---

## Mistake 5 — Putting statements before `this(...)`

Wrong:

```java
Person() {
    System.out.println("Creating");
    this("Unknown");
}
```

`this(...)` must be first.

---

## Mistake 6 — Using `this` in static context

Wrong:

```java
static void test() {
    System.out.println(this);
}
```

There is no current object associated with a static method invocation.

---

## Mistake 7 — Assuming static means immutable

Wrong:

```java
static int count;
```

can change.

`static` and `final` have different meanings.

---

## Mistake 8 — Accessing static fields through instances

Avoid:

```java
student.studentCount
```

Prefer:

```java
Student.studentCount
```

---

## Mistake 9 — Saying every object gets its own static field

Wrong.

A static field is class-level state, not ordinary per-instance state.

---

## Mistake 10 — Saying a static method can never access instance data

Too broad.

It cannot directly access instance data without an instance context.

But it can use an explicit reference:

```java
static void print(Person person) {
    System.out.println(person.name);
}
```

---

# 51. Mental Model — Constructor

Given:

```java
Student student =
        new Student("Alice", 21);
```

Think:

```text
new Student(...)
      │
      ▼
create/initialize Student object
      │
      ▼
Student constructor
      │
      ├── name = "Alice"
      └── age  = 21
      │
      ▼
reference assigned to student
```

---

# 52. Mental Model — `this`

Inside:

```java
student.printDetails();
```

conceptually:

```text
student
   │
   ▼
Student object
   ▲
   │
 this
```

Inside the instance method:

```text
this
```

refers to that current object.

---

# 53. Mental Model — Static vs Instance

Given:

```java
class Student {

    static int count;

    String name;
}
```

Think:

```text
              Student class
              └── count


studentA ──> Student Object A
             └── name = "Alice"


studentB ──> Student Object B
             └── name = "Bob"
```

There is class-level:

```text
count
```

and per-object:

```text
name
```

---

# 54. Mental Model — Constructor Chaining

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

conceptually follows:

```text
Student()
    ↓
Student("Unknown")
    ↓
Student("Unknown", 0)
    ↓
initialize fields
```

The constructors are not creating three Student objects.

They are participating in initialization of the same object.

---

# 55. Day 7 Summary

I should remember:

1. Constructors initialize newly created objects.
2. A constructor has the same name as its class.
3. Constructors have no return type.
4. `void Person()` is a method, not a constructor.
5. The compiler provides a default constructor only if no constructor is declared.
6. Default constructor and no-argument constructor are not exactly synonymous.
7. Constructors can be overloaded.
8. Constructor overloading depends on parameter lists.
9. `this(...)` invokes another constructor in the same class.
10. `this(...)` must be the first statement in a constructor.
11. Constructor invocation cycles are invalid.
12. `this` refers to the current object in instance context.
13. `this.field` can distinguish a field from a shadowing parameter.
14. `this` can be passed or returned like another reference.
15. `this` cannot be used from static context.
16. Instance fields belong to individual objects.
17. Static fields belong to the class-level context.
18. Static methods do not require an instance.
19. Static methods cannot directly access instance members without an object.
20. Instance methods can access both instance and static members.
21. Static members should normally be accessed through the class name.
22. `static` does not mean constant.
23. `static final` is commonly used for class constants.
24. Shared mutable static state should be used carefully.
25. Static initialization blocks support class-level initialization logic.
26. Constructors can validate arguments.
27. A successfully constructed object should ideally begin in valid state.
28. `main()` is static because it does not require an application-class instance before invocation.

The three key mental models are:

```text
Constructor
→ initializes a newly created object

this
→ current object

static
→ class-level member rather than ordinary per-instance member
```