# Day 04 — Methods & Parameter Passing

## Learning Objectives

By the end of this topic, I should be able to:

- explain what a method is and why methods are useful;
- identify the components of a Java method declaration;
- distinguish parameters from arguments;
- understand return types and the `return` statement;
- explain method scope and local variable scope;
- distinguish static methods from instance methods at a basic level;
- explain method overloading;
- understand how Java selects overloaded methods;
- use variable-length arguments (`varargs`);
- understand recursion at a basic level;
- explain Java's parameter-passing mechanism;
- explain why Java is always pass-by-value;
- explain what happens when primitives and object references are passed to methods;
- distinguish object mutation from reference reassignment;
- avoid the common claim that Java passes objects by reference;
- answer common Java method interview questions.

---

# 1. What Is a Method?

A method is a named block of code that performs a particular operation and can be invoked when needed.

Example:

```java
static int add(int a, int b) {
    return a + b;
}
```

The method can be called:

```java
int result = add(10, 20);
```

Methods help:

- organise code;
- reduce duplication;
- improve readability;
- separate responsibilities;
- make behaviour reusable;
- make code easier to test and maintain.

---

# 2. Anatomy of a Method

Consider:

```java
public static int add(int a, int b) {
    return a + b;
}
```

A simplified breakdown is:

```text
public static int add(int a, int b)
│      │     │   │    │
│      │     │   │    └── parameters
│      │     │   └─────── method name
│      │     └─────────── return type
│      └───────────────── static modifier
└──────────────────────── access modifier
```

The method body is:

```java
{
    return a + b;
}
```

---

# 3. Method Declaration vs Method Invocation

A method declaration defines the method.

```java
static int multiply(int a, int b) {
    return a * b;
}
```

A method invocation calls the method.

```java
int result = multiply(4, 5);
```

Conceptually:

```text
Method Declaration
        ↓
defines behaviour

Method Invocation
        ↓
executes behaviour
```

---

# 4. Parameters vs Arguments

These terms are related but different.

Consider:

```java
static int add(int a, int b) {
    return a + b;
}
```

`a` and `b` are **parameters**.

When calling:

```java
add(10, 20);
```

`10` and `20` are **arguments**.

Mental model:

```text
Method declaration
add(int a, int b)
        ↑      ↑
     parameters


Method invocation
add(10, 20)
     ↑   ↑
  arguments
```

A useful interview definition is:

> Parameters are variables declared by a method to receive values. Arguments are the values or expressions supplied when the method is invoked.

---

# 5. Return Types

A method can return a value.

```java
static int square(int number) {
    return number * number;
}
```

The declared return type is:

```text
int
```

Therefore the method must return a value compatible with `int` on every normal execution path that reaches the end requirement.

Example:

```java
int result = square(5);
```

---

# 6. `void`

A method that does not return a value uses:

```java
void
```

Example:

```java
static void printMessage(String message) {
    System.out.println(message);
}
```

Invocation:

```java
printMessage("Hello");
```

---

# 7. `return`

`return` exits the current method.

For a value-returning method:

```java
static int doubleValue(int value) {
    return value * 2;
}
```

For a `void` method, `return` can still be used to exit early:

```java
static void printPositive(int value) {
    if (value <= 0) {
        return;
    }

    System.out.println(value);
}
```

Mental model:

```text
return
   ↓
exit current method
   ↓
optionally provide a value
```

---

# 8. All Required Paths Must Return a Value

Consider:

```java
static int getValue(boolean positive) {
    if (positive) {
        return 1;
    }
}
```

This does not compile because the method declares:

```java
int
```

but there is a possible execution path where no value is returned.

A valid version:

```java
static int getValue(boolean positive) {
    if (positive) {
        return 1;
    }

    return -1;
}
```

---

# 9. Local Variable Scope

Variables declared inside a method are local to that method.

```java
static void firstMethod() {
    int number = 10;

    System.out.println(number);
}

static void secondMethod() {
    // number is not available here
}
```

A local variable exists only within its applicable scope.

---

# 10. Block Scope

Variables declared inside a block are accessible only within that block and its nested scopes where allowed.

```java
if (condition) {
    int value = 10;

    System.out.println(value);
}

// value is not accessible here
```

The same principle applies to loops:

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}

// i is not accessible here
```

---

# 11. Variable Shadowing

A local variable or parameter can sometimes have the same name as a field.

Example:

```java
class User {

    private String name;

    void setName(String name) {
        this.name = name;
    }
}
```

Here:

```text
name
```

refers to the method parameter.

```text
this.name
```

refers to the object's field.

`this` and object-oriented behaviour will be studied more deeply later.

---

# 12. Static Methods

A static method belongs to the class rather than requiring a particular instance for invocation.

Example:

```java
class Calculator {

    static int add(int a, int b) {
        return a + b;
    }
}
```

It can be invoked as:

```java
int result = Calculator.add(10, 20);
```

No `Calculator` object needs to be created first.

---

# 13. Instance Methods

An instance method is invoked on an object.

Example:

```java
class Counter {

    private int value;

    void increment() {
        value++;
    }
}
```

Usage:

```java
Counter counter = new Counter();

counter.increment();
```

Instance methods can work with the state of a particular object.

Classes and objects will be studied properly on Day 6.

---

# 14. Static vs Instance Methods

At a high level:

```text
Static method
     ↓
associated with class-level behaviour
     ↓
does not require an instance for invocation


Instance method
     ↓
invoked on an object
     ↓
can operate on that object's instance state
```

A static method cannot directly use instance fields or instance methods without an object reference because there is no implicit current object instance.

---

# 15. Method Signature

In Java, a method signature consists of:

```text
method name + parameter types
```

For example:

```java
void process(int value)
```

has a different signature from:

```java
void process(String value)
```

and:

```java
void process(int value, String name)
```

Parameter names are not part of the method signature.

---

# 16. Return Type Is Not Part of the Method Signature

These methods cannot coexist:

```java
int calculate(int value) {
    return value;
}

double calculate(int value) {
    return value;
}
```

They have the same method name and parameter types.

Changing only the return type does not create a valid overload.

The compiler must be able to determine the method from the invocation without relying on the expected return type.

---

# 17. Method Overloading

Method overloading means defining multiple methods with the same name but different parameter lists.

Example:

```java
static int add(int a, int b) {
    return a + b;
}

static int add(int a, int b, int c) {
    return a + b + c;
}

static double add(double a, double b) {
    return a + b;
}
```

These methods have the same name:

```text
add
```

but different signatures.

---

# 18. Ways to Overload a Method

A method can be overloaded by changing:

### Number of parameters

```java
print(String text)

print(String text, int count)
```

### Parameter types

```java
print(int value)

print(double value)
```

### Parameter order

```java
process(int id, String name)

process(String name, int id)
```

provided the resulting parameter type sequences are different.

---

# 19. What Does NOT Create an Overload?

Changing only the return type:

```java
int getValue(int x)

double getValue(int x)
```

❌ Invalid.

Changing only parameter names:

```java
void process(int number)

void process(int value)
```

❌ Invalid.

Both have the same signature.

---

# 20. Overload Resolution

When an overloaded method is called, the compiler determines which applicable method best matches the arguments.

Example:

```java
static void print(int value) {
    System.out.println("int");
}

static void print(double value) {
    System.out.println("double");
}
```

Calling:

```java
print(10);
```

selects:

```java
print(int)
```

because `10` is an `int` literal and this is an exact match.

Calling:

```java
print(10.5);
```

selects:

```java
print(double)
```

---

# 21. Widening During Overload Resolution

Consider:

```java
static void process(long value) {
    System.out.println("long");
}

static void process(double value) {
    System.out.println("double");
}
```

Calling:

```java
process(10);
```

can use widening conversion.

`int` can widen to `long`, so `process(long)` is a better applicable match than widening further to `double`.

---

# 22. Ambiguous Overloading

Some overload combinations can create ambiguous calls.

Example:

```java
static void process(String value) {
}

static void process(StringBuilder value) {
}
```

Calling:

```java
process(null);
```

is ambiguous because `null` is compatible with both unrelated reference types and neither overload is more specific than the other.

The compiler cannot determine which method should be selected.

---

# 23. Varargs

Java supports variable-length argument lists using:

```java
...
```

Example:

```java
static int sum(int... numbers) {
    int total = 0;

    for (int number : numbers) {
        total += number;
    }

    return total;
}
```

It can be called with different numbers of arguments:

```java
sum();
sum(1);
sum(1, 2);
sum(1, 2, 3, 4);
```

---

# 24. Varargs Are Treated as an Array

Inside the method:

```java
int... numbers
```

behaves as an array parameter.

Therefore:

```java
numbers.length
```

is valid.

And:

```java
for (int number : numbers) {
}
```

is valid.

Conceptually:

```text
sum(1, 2, 3)
      ↓
int... numbers
      ↓
int[] representation inside method
```

---

# 25. Varargs Must Be Last

This is valid:

```java
static void print(
        String prefix,
        int... values
) {
}
```

This is invalid:

```java
static void print(
        int... values,
        String prefix
) {
}
```

A varargs parameter must be the last parameter.

A method can therefore have only one varargs parameter.

---

# 26. Overloading and Varargs

Consider:

```java
static void print(int value) {
    System.out.println("int");
}

static void print(int... values) {
    System.out.println("varargs");
}
```

Calling:

```java
print(10);
```

selects the fixed-arity method:

```java
print(int)
```

rather than the varargs version.

At a high level, Java prefers applicable fixed-arity matches before relying on varargs.

---

# 27. Java Parameter Passing

This is one of the most important concepts of Day 4.

> **Java is always pass-by-value.**

When a method is invoked, Java copies the value of each argument into the corresponding parameter.

The important question is:

> What value is being copied?

There are two important cases:

```text
Primitive argument
      ↓
primitive value is copied


Reference argument
      ↓
reference value is copied
```

---

# 28. Passing Primitive Values

Consider:

```java
static void change(int number) {
    number = 100;
}

public static void main(String[] args) {
    int value = 10;

    change(value);

    System.out.println(value);
}
```

Output:

```text
10
```

Why?

Conceptually:

```text
Caller:

value
  ↓
 10


change(value)

copy 10
   ↓

Parameter:

number
  ↓
 10
```

Then:

```java
number = 100;
```

changes only the local parameter:

```text
Caller:

value
  ↓
 10


Method:

number
  ↓
100
```

The caller's variable is unchanged.

---

# 29. Passing Reference Values

Consider:

```java
static void modify(StringBuilder builder) {
    builder.append(" Core");
}

public static void main(String[] args) {
    StringBuilder text =
            new StringBuilder("Java");

    modify(text);

    System.out.println(text);
}
```

Output:

```text
Java Core
```

At first glance, this can look like pass-by-reference.

It is not.

Java copies the **reference value**.

Conceptually:

```text
Caller:

text ─────────────┐
                  │
                  ▼
           StringBuilder
              "Java"


modify(text)

reference value copied


Caller:             Method:

text ────────┐      builder ──────┐
             │                    │
             └────────┬───────────┘
                      ▼
                StringBuilder
                   "Java"
```

Both variables refer to the same object.

Therefore:

```java
builder.append(" Core");
```

mutates the shared object.

---

# 30. Reassigning a Reference Parameter

Now consider:

```java
static void replace(StringBuilder builder) {
    builder = new StringBuilder("Python");
}
```

Caller:

```java
StringBuilder text =
        new StringBuilder("Java");

replace(text);

System.out.println(text);
```

Output:

```text
Java
```

Why?

Because the parameter contains a copy of the reference value.

Before reassignment:

```text
text ─────────┐
              ▼
           "Java"
              ▲
builder ──────┘
```

Inside the method:

```java
builder = new StringBuilder("Python");
```

changes only the local parameter:

```text
text ─────────────> "Java"

builder ──────────> "Python"
```

The caller's variable:

```text
text
```

still refers to the original object.

---

# 31. Mutation vs Reassignment

This distinction is essential.

### Mutation

```java
builder.append(" Core");
```

changes the object.

If the caller and method parameter refer to the same object, the caller can observe that mutation.

### Reassignment

```java
builder = new StringBuilder("Python");
```

changes only what the local parameter refers to.

It does not change the caller's reference variable.

Mental model:

```text
Mutation
========

caller ──┐
         ├──> same object <── mutate
method ──┘

Caller observes changed object.


Reassignment
============

caller ──────> original object

method ──────> new object

Caller reference unchanged.
```

---

# 32. Why Java Is NOT Pass-by-Reference

If Java were pass-by-reference, a method could directly replace the caller's variable itself.

For example, if this were pass-by-reference:

```java
static void replace(StringBuilder builder) {
    builder = new StringBuilder("Python");
}
```

then the caller's variable would also be redirected.

But Java does not behave that way.

Therefore:

> Java passes a copy of the reference value, not the caller's reference variable itself.

This is why Java is pass-by-value.

---

# 33. A Strong Interview Explanation

A good interview answer is:

> Java is always pass-by-value. For primitive types, the primitive value is copied into the method parameter. For reference types, the reference value is copied. This means the caller and the parameter can refer to the same object, so mutations to that object may be visible to the caller. However, reassigning the parameter to a different object does not change the caller's reference.

This explanation is much better than simply saying:

> Objects are passed by reference.

---

# 34. Passing Immutable Objects

Consider:

```java
static void change(String text) {
    text = text + " Core";
}
```

Caller:

```java
String language = "Java";

change(language);

System.out.println(language);
```

Output:

```text
Java
```

The parameter receives a copy of the reference value.

Also, `String` is immutable.

The expression:

```java
text + " Core"
```

produces a new `String`, and the local parameter is reassigned to that new object.

The caller's reference remains unchanged.

---

# 35. Returning a New Value

If a method needs to produce a replacement value, return it.

```java
static String addSuffix(String text) {
    return text + " Core";
}
```

Then:

```java
String language = "Java";

language = addSuffix(language);
```

Now:

```text
language = "Java Core"
```

The caller explicitly assigns the returned reference.

---

# 36. Method Calls and the Call Stack

At a conceptual level, each method invocation has its own execution context.

Example:

```java
main()
  ↓
calculate()
  ↓
square()
```

Conceptually:

```text
Call Stack

┌─────────────┐
│ square()    │
├─────────────┤
│ calculate() │
├─────────────┤
│ main()      │
└─────────────┘
```

When `square()` returns:

```text
┌─────────────┐
│ calculate() │
├─────────────┤
│ main()      │
└─────────────┘
```

Each invocation has its own local execution state.

Detailed JVM stack frames and memory behaviour will be studied later.

---

# 37. Recursion

Recursion occurs when a method calls itself directly or indirectly.

Example:

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }

    return n * factorial(n - 1);
}
```

For:

```java
factorial(4)
```

conceptually:

```text
factorial(4)
    ↓
4 * factorial(3)
        ↓
    3 * factorial(2)
            ↓
        2 * factorial(1)
                ↓
                1
```

Result:

```text
24
```

---

# 38. Base Case

A recursive method normally needs a termination condition known as a base case.

Example:

```java
if (n <= 1) {
    return 1;
}
```

Without an appropriate base case, recursion may continue until the thread runs out of stack space.

This can result in:

```text
StackOverflowError
```

---

# 39. Recursion vs Iteration

Many recursive problems can also be solved iteratively.

Recursive code can be elegant for naturally recursive structures such as:

- trees;
- divide-and-conquer algorithms;
- recursive definitions.

However, recursion introduces method-call overhead and consumes stack space.

The best approach depends on the problem.

Recursion will also appear later during DSA study.

---

# 40. Common Mistakes

## Mistake 1 — Saying Java passes objects by reference

Avoid:

> Java passes objects by reference.

Prefer:

> Java passes the reference value by value.

---

## Mistake 2 — Confusing mutation with reassignment

```java
object.setValue(...)
```

can mutate an object visible to the caller.

But:

```java
object = new Object();
```

only reassigns the local parameter.

---

## Mistake 3 — Thinking return type creates an overload

```java
int calculate(int x)
double calculate(int x)
```

does not create valid overloading.

---

## Mistake 4 — Confusing parameters with arguments

```java
void process(int value)
```

`value` is a parameter.

```java
process(10);
```

`10` is an argument.

---

## Mistake 5 — Forgetting all required return paths

```java
static int calculate(boolean valid) {
    if (valid) {
        return 10;
    }
}
```

does not compile.

---

## Mistake 6 — Assuming `return` only works in value-returning methods

A `void` method can use:

```java
return;
```

to exit early.

---

## Mistake 7 — Putting varargs before another parameter

```java
void process(int... values, String name)
```

is invalid.

Varargs must be last.

---

## Mistake 8 — Thinking static methods require an object

A static method can be invoked using the class:

```java
Math.max(10, 20);
```

---

# 41. Day 4 Mental Model

The most important mental model is:

```text
METHOD CALL
    │
    └── Java copies argument VALUES
                │
                ├── primitive
                │      ↓
                │   copy primitive value
                │
                └── reference
                       ↓
                    copy reference value
                       ↓
              both references may point
                 to the same object
```

Therefore:

```text
Mutate shared object
        ↓
caller may observe change


Reassign parameter
        ↓
caller variable unchanged
```

And:

```text
Java
  ↓
ALWAYS
  ↓
Pass-by-value
```

---

# 42. Day 4 Summary

I should remember:

1. Methods encapsulate reusable behaviour.
2. Parameters belong to method declarations.
3. Arguments are supplied during method invocation.
4. `void` means the method does not return a value.
5. `return` exits the current method.
6. Value-returning methods must satisfy their required return paths.
7. Local variables have limited scope.
8. Static methods do not require an instance for invocation.
9. Instance methods operate in the context of an object.
10. A Java method signature consists of its name and parameter types.
11. Return type is not part of the method signature.
12. Methods can be overloaded using different parameter lists.
13. Overload resolution happens at compile time.
14. Varargs provide variable-length argument lists.
15. A varargs parameter must be last.
16. Java is always pass-by-value.
17. Primitive arguments cause primitive values to be copied.
18. Reference arguments cause reference values to be copied.
19. Two copied references can refer to the same object.
20. Mutating that object may be visible to the caller.
21. Reassigning a parameter does not reassign the caller's variable.
22. "Java passes objects by reference" is incorrect terminology.
23. Recursion requires an appropriate termination condition.
24. Unbounded recursion can result in `StackOverflowError`.