# Day 04 — Methods & Parameter Passing: Interview Notes

## Purpose

This document contains interview questions related to:

- Java methods;
- parameters and arguments;
- return values;
- scope;
- static and instance methods;
- method signatures;
- method overloading;
- overload resolution;
- varargs;
- Java parameter passing;
- primitive and reference values;
- mutation vs reassignment;
- recursion.

The most important concept in this topic is:

> **Java is always pass-by-value.**

---

# 1. Methods

## Q1. What is a method in Java?

### Short Answer

A method is a named block of code that defines behaviour and can be invoked when needed.

Methods help organise code, reduce duplication, improve readability, and make behaviour reusable.

Example:

```java
static int add(int a, int b) {
    return a + b;
}
```

---

## Q2. What are the main parts of a Java method declaration?

### Short Answer

A method declaration can contain:

- access modifiers;
- other modifiers such as `static`;
- return type;
- method name;
- parameter list;
- method body.

Example:

```java
public static int add(int a, int b) {
    return a + b;
}
```

---

# 2. Parameters and Arguments

## Q3. What is the difference between a parameter and an argument?

### Short Answer

A parameter is a variable declared in a method declaration to receive a value.

An argument is the value or expression supplied when the method is invoked.

Example:

```java
static void print(String message) {
}
```

`message` is a parameter.

```java
print("Hello");
```

`"Hello"` is an argument.

---

# 3. Return Values

## Q4. What does `void` mean?

### Short Answer

`void` means that the method does not return a value through the normal method return mechanism.

Example:

```java
static void printMessage() {
    System.out.println("Hello");
}
```

---

## Q5. What does `return` do?

### Short Answer

`return` immediately exits the current method.

In a value-returning method, it also supplies the return value.

Example:

```java
return result;
```

A `void` method can use:

```java
return;
```

to exit early.

---

## Q6. Why doesn't this compile?

```java
static int calculate(boolean valid) {
    if (valid) {
        return 10;
    }
}
```

### Short Answer

The method declares an `int` return type, but there is a possible execution path where no value is returned.

The compiler requires the method's normal completion paths to satisfy its return requirements.

---

# 4. Scope

## Q7. What is local variable scope?

### Short Answer

A local variable is accessible only within the scope in which it is declared.

For example:

```java
if (condition) {
    int value = 10;
}

// value is not accessible here
```

---

## Q8. Is a loop variable available after the loop?

### Short Answer

Not when it is declared in the loop initialization.

Example:

```java
for (int i = 0; i < 10; i++) {
}
```

`i` is not accessible after the loop.

---

# 5. Static vs Instance Methods

## Q9. What is a static method?

### Short Answer

A static method is associated with the class and does not require a particular object instance for invocation.

Example:

```java
Math.max(10, 20);
```

---

## Q10. What is an instance method?

### Short Answer

An instance method is invoked on an object and can operate on that object's instance state.

Example:

```java
counter.increment();
```

---

## Q11. Why can't a static method directly access an instance field?

### Short Answer

A static method does not execute with an implicit current object instance.

An instance field belongs to a particular object, so the static method needs an object reference to access that object's field.

---

# 6. Method Signature

## Q12. What is a method signature in Java?

### Short Answer

A Java method signature consists of the method name and parameter types.

For example:

```java
process(int, String)
```

and:

```java
process(String, int)
```

have different signatures.

---

## Q13. Is the return type part of the method signature?

### Short Answer

No.

Changing only the return type does not create a different method signature.

Therefore:

```java
int calculate(int value)
```

and:

```java
double calculate(int value)
```

cannot coexist as overloads.

---

## Q14. Are parameter names part of the method signature?

### Short Answer

No.

These have the same signature:

```java
void process(int number)
```

and:

```java
void process(int value)
```

because the parameter type sequence is the same.

---

# 7. Method Overloading

## Q15. What is method overloading?

### Short Answer

Method overloading means defining multiple methods with the same name but different parameter lists.

Example:

```java
static int add(int a, int b) {
    return a + b;
}

static double add(double a, double b) {
    return a + b;
}
```

---

## Q16. How can methods be overloaded?

### Short Answer

Methods can be overloaded by changing:

- the number of parameters;
- parameter types;
- parameter type order.

Changing only the return type or parameter names does not create a valid overload.

---

## Q17. Is method overloading resolved at compile time or runtime?

### Short Answer

Method overloading is resolved at compile time based on the available overloads and the compile-time types of the arguments.

This is why overloading is commonly associated with **compile-time polymorphism**.

Dynamic method overriding will be studied later.

---

## Q18. What happens if more than one overload appears applicable?

### Short Answer

The compiler applies overload-resolution rules to determine the most specific applicable method.

If it cannot determine a unique best match, the invocation is ambiguous and does not compile.

---

## Q19. Why can this be ambiguous?

```java
static void process(String value) {
}

static void process(StringBuilder value) {
}

process(null);
```

### Short Answer

`null` can be passed to either reference type.

Because `String` and `StringBuilder` are unrelated types and neither overload is more specific than the other for this call, the compiler cannot select a unique method.

The invocation is ambiguous.

---

# 8. Varargs

## Q20. What are varargs?

### Short Answer

Varargs allow a method to accept a variable number of arguments of the same declared element type.

Example:

```java
static int sum(int... numbers) {
    // ...
}
```

It can be called as:

```java
sum();
sum(1);
sum(1, 2, 3);
```

---

## Q21. How are varargs represented inside the method?

### Short Answer

A varargs parameter is available as an array inside the method.

For:

```java
int... numbers
```

I can use:

```java
numbers.length
```

and:

```java
numbers[index]
```

---

## Q22. Where must a varargs parameter appear?

### Short Answer

It must be the last parameter.

Valid:

```java
void process(String name, int... values)
```

Invalid:

```java
void process(int... values, String name)
```

---

## Q23. Can a method have multiple varargs parameters?

### Short Answer

No.

Because a varargs parameter must be last, a method can have only one varargs parameter.

---

# 9. Java Parameter Passing

## Q24. Is Java pass-by-value or pass-by-reference?

### Short Answer

Java is always pass-by-value.

When a method is invoked, Java copies the value of each argument into the corresponding parameter.

For primitives, the primitive value is copied.

For references, the reference value is copied.

---

## Q25. What does pass-by-value mean?

### Short Answer

Pass-by-value means the method receives its own copy of the argument's value.

Reassigning the parameter therefore does not directly reassign the caller's variable.

---

# 10. Primitive Arguments

## Q26. What is printed?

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

### Answer

```text
10
```

### Explanation

The primitive value `10` is copied into the parameter `number`.

Changing the local parameter does not change the caller's variable.

---

# 11. Reference Arguments

## Q27. What is printed?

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

### Answer

```text
Java Core
```

### Explanation

The reference value stored in `text` is copied into `builder`.

Both reference variables therefore refer to the same `StringBuilder` object.

The method mutates that shared object, so the caller can observe the changed state.

---

## Q28. Doesn't that prove Java is pass-by-reference?

### Short Answer

No.

The method receives a copy of the reference value, not the caller's reference variable itself.

Both references can point to the same object, which explains why object mutation is visible.

But reassigning the parameter does not change the caller's variable.

---

# 12. The Critical Reassignment Test

## Q29. What is printed?

```java
static void replace(StringBuilder builder) {
    builder = new StringBuilder("Python");
}

public static void main(String[] args) {
    StringBuilder text =
            new StringBuilder("Java");

    replace(text);

    System.out.println(text);
}
```

### Answer

```text
Java
```

### Explanation

`builder` receives a copy of the reference value stored in `text`.

Reassigning:

```java
builder = new StringBuilder("Python");
```

changes only the local parameter.

The caller's variable `text` still refers to the original `"Java"` object.

This is strong evidence of Java's pass-by-value semantics.

---

# 13. Mutation vs Reassignment

## Q30. What is the difference between mutating an object and reassigning a reference parameter?

### Short Answer

Mutation changes the state of the object.

Example:

```java
builder.append(" Core");
```

If both caller and parameter refer to that object, the caller can observe the mutation.

Reassignment changes only the local parameter:

```java
builder = new StringBuilder();
```

The caller's reference variable remains unchanged.

---

## Q31. Why can a method modify an object if Java is pass-by-value?

### Short Answer

Because the copied reference value can still refer to the same object as the caller's reference.

Pass-by-value controls how the argument is transferred into the parameter.

It does not imply that the referenced object is copied.

---

## Q32. Does passing an object to a method create a copy of the object?

### Short Answer

No, not automatically.

Java copies the reference value.

The method and caller may therefore refer to the same object.

Creating a separate object copy requires explicit copying logic.

---

# 14. Strings and Parameter Passing

## Q33. What is printed?

```java
static void change(String value) {
    value = value + " Core";
}

public static void main(String[] args) {
    String language = "Java";

    change(language);

    System.out.println(language);
}
```

### Answer

```text
Java
```

### Explanation

The reference value is copied into the parameter.

`String` is immutable, so:

```java
value + " Core"
```

creates a new string value, and the local parameter is reassigned to refer to it.

The caller's `language` variable remains unchanged.

---

# 15. Strong Interview Explanation

## Q34. Explain Java parameter passing in an interview.

### Model Answer

> Java is always pass-by-value. When a method is called, Java copies the value of each argument into the corresponding parameter. For a primitive, the primitive value itself is copied. For an object reference, the reference value is copied, so both the caller and the method parameter may refer to the same object. This means the method can mutate that shared object, but reassigning the parameter to another object does not change the caller's reference.

---

# 16. Recursion

## Q35. What is recursion?

### Short Answer

Recursion occurs when a method calls itself directly or indirectly to solve a problem in smaller steps.

Example:

```java
static int factorial(int n) {
    if (n <= 1) {
        return 1;
    }

    return n * factorial(n - 1);
}
```

---

## Q36. What is a base case?

### Short Answer

A base case is a termination condition that stops further recursive calls.

Without an appropriate base case, recursion may continue until stack space is exhausted.

---

## Q37. What can happen if recursion never terminates?

### Short Answer

Repeated method calls consume stack space.

Eventually the thread may run out of stack space and Java can throw:

```text
StackOverflowError
```

---

## Q38. Is recursion always better than iteration?

### Short Answer

No.

Recursion can make naturally recursive problems easier to express, but it introduces method-call overhead and consumes stack space.

Iteration may be more appropriate for some problems.

The choice depends on the problem and readability/performance requirements.

---

# 17. Bonus Interview Questions

## Q39. Can a method return multiple values?

### Short Answer

A Java method directly returns one value.

However, that value can be an object, record, array, collection, or another structure containing multiple pieces of information.

For example:

```java
return new Result(value, status);
```

---

## Q40. Can a method modify a primitive argument in the caller?

### Short Answer

Not by assigning to its parameter.

The primitive value is copied, so changes to the parameter affect only that local copy.

The method can instead return a new value for the caller to assign.

---

## Q41. Can Java methods have default parameter values?

### Short Answer

Java does not support default parameter values in method declarations in the same way as languages such as C++ or Python.

Common alternatives include:

- method overloading;
- builder patterns;
- configuration objects.

For example:

```java
void connect(String host) {
    connect(host, 8080);
}

void connect(String host, int port) {
    // ...
}
```

---

## Q42. Can a method be overloaded with varargs?

### Short Answer

Yes, but overload combinations involving varargs should be designed carefully because they can create confusing or ambiguous calls.

Fixed-arity applicable methods are generally considered before varargs invocation.

---

## Q43. What is the difference between overloading and overriding?

### Short Answer

Overloading means:

```text
same method name
+
different parameter lists
```

and is resolved at compile time.

Overriding means a subclass provides a new implementation of an inherited instance method with an appropriate matching signature.

Overriding and runtime polymorphism will be studied later.

---

## Q44. Is method overloading compile-time or runtime polymorphism?

### Short Answer

Method overloading is commonly described as compile-time polymorphism because the compiler determines which overload is selected based on the invocation and compile-time type information.

---

## Q45. Does Java pass references by reference?

### Short Answer

No.

Java passes reference values **by value**.

That wording is important.

---

# 18. Common Interview Traps

## Trap 1 — Pass-by-reference

> Java primitives are pass-by-value, but objects are pass-by-reference.

❌ Incorrect.

Java is always pass-by-value.

For objects, the value being copied is a reference value.

---

## Trap 2 — Object copying

> Passing an object to a method creates another copy of the object.

❌ Incorrect.

The reference value is copied, not the object itself.

---

## Trap 3 — Mutation

> If a method mutates an object, Java must be pass-by-reference.

❌ Incorrect.

Two copied references can refer to the same object.

---

## Trap 4 — Reassignment

> Reassigning a reference parameter changes the caller's reference.

❌ Incorrect.

It changes only the method's local copy of the reference value.

---

## Trap 5 — Method signature

> Return type is part of the Java method signature.

❌ Incorrect.

The method signature consists of the method name and parameter types.

---

## Trap 6 — Parameter names

> Changing parameter names creates an overload.

❌ Incorrect.

Parameter names are not part of the signature.

---

## Trap 7 — Varargs

> A varargs parameter can appear anywhere in the parameter list.

❌ Incorrect.

It must be last.

---

## Trap 8 — `void`

> A `void` method cannot contain `return`.

❌ Incorrect.

It can use:

```java
return;
```

to exit early.

---

## Trap 9 — Static method

> A static method always has an implicit `this`.

❌ Incorrect.

A static method does not execute in the context of a particular object instance and therefore has no `this` reference.

---

## Trap 10 — Recursion

> Recursion automatically stops when Java detects too many calls.

❌ Incorrect.

Without a terminating path, calls may continue until resources such as stack space are exhausted.

---

# 19. Rapid-Fire Revision

**Parameter vs argument?**

A parameter is declared by the method; an argument is supplied during invocation.

**What does `void` mean?**

The method does not return a value.

**What does `return` do?**

Exits the current method and optionally provides a return value.

**What is a method signature?**

Method name plus parameter types.

**Is return type part of the signature?**

No.

**What is overloading?**

Same method name with different parameter lists.

**When is overloading resolved?**

At compile time.

**What are varargs?**

A mechanism for accepting a variable number of arguments.

**Where must varargs appear?**

As the final parameter.

**Is Java pass-by-value?**

Always.

**What is copied for a primitive?**

The primitive value.

**What is copied for an object argument?**

The reference value.

**Is the object itself automatically copied?**

No.

**Why can a method mutate the caller-visible object?**

Because the copied reference can refer to the same object.

**Does parameter reassignment change the caller's reference?**

No.

**What is recursion?**

A method calling itself directly or indirectly.

**What is a base case?**

A termination condition for recursion.

**What can uncontrolled recursion cause?**

`StackOverflowError`.

---

# 20. Mini Interview Drills

Try answering these without looking at the answers.

## Drill 1

What is printed?

```java
static void change(int x) {
    x = 20;
}

int x = 10;

change(x);

System.out.println(x);
```

Explain why.

---

## Drill 2

What is printed?

```java
static void change(StringBuilder value) {
    value.append(" Core");
}

StringBuilder text =
        new StringBuilder("Java");

change(text);

System.out.println(text);
```

Explain why this does not mean Java is pass-by-reference.

---

## Drill 3

What is printed?

```java
static void change(StringBuilder value) {
    value = new StringBuilder("Python");
}

StringBuilder text =
        new StringBuilder("Java");

change(text);

System.out.println(text);
```

Draw the references before and after reassignment.

---

## Drill 4

Can these methods coexist?

```java
int calculate(int value)
double calculate(int value)
```

Why?

---

## Drill 5

Which overload is selected?

```java
static void process(int value) {
    System.out.println("int");
}

static void process(double value) {
    System.out.println("double");
}

process(10);
```

Why?

---

## Drill 6

Why is this invalid?

```java
void process(int... numbers, String name) {
}
```

---

## Drill 7

What happens here?

```java
static void recursive() {
    recursive();
}
```

Why?

---

## Drill 8

Explain in your own words:

> Java passes object references by value.

Do not use the phrase:

> objects are passed by reference.

---

# 21. My Weak Points to Watch

During revision, pay particular attention to:

1. Always say **Java is pass-by-value**.
2. For objects, say **the reference value is copied**.
3. Do not say the object itself is copied.
4. Distinguish **object mutation** from **parameter reassignment**.
5. Remember that return type is not part of the method signature.
6. Distinguish parameters from arguments.
7. Remember that overloading is resolved at compile time.
8. Remember that varargs are represented as an array inside the method.
9. Do not confuse overloading with overriding.
10. Explain concepts using simple reference diagrams rather than vague phrases such as "Java sends the object."

---

# 22. Interview English Vocabulary

Useful phrases:

- method declaration
- method invocation
- parameter
- argument
- return type
- return value
- execution path
- local variable scope
- block scope
- static method
- instance method
- method signature
- method overloading
- overload resolution
- compile-time polymorphism
- variable-length arguments
- pass-by-value
- primitive value
- reference value
- copy of the reference
- object mutation
- reference reassignment
- caller
- method parameter
- recursive call
- base case
- stack overflow

Useful answer patterns:

> **Java is always pass-by-value.**

> **The important question is what value is being copied.**

> **For a primitive argument, the primitive value is copied.**

> **For a reference argument, the reference value is copied.**

> **Both references therefore point to the same object.**

> **The method can mutate the shared object, but it cannot reassign the caller's variable by reassigning its parameter.**

> **Changing only the return type does not create a valid overload.**

> **The compiler resolves overloaded method calls at compile time.**

> **This invocation is ambiguous because the compiler cannot determine a unique most-specific applicable overload.**

> **The base case prevents the recursion from continuing indefinitely.**

---

# 23. The One Diagram I Must Remember

```text
StringBuilder text = new StringBuilder("Java");

modify(text);
```

Before method call:

```text
text
 │
 └──────────────> StringBuilder("Java")
```

After Java copies the reference value:

```text
text ────────────┐
                 │
                 ▼
          StringBuilder("Java")
                 ▲
                 │
builder ─────────┘
```

Mutation:

```java
builder.append(" Core");
```

produces:

```text
text ────────────┐
                 │
                 ▼
        StringBuilder("Java Core")
                 ▲
                 │
builder ─────────┘
```

But reassignment:

```java
builder = new StringBuilder("Python");
```

produces:

```text
text ─────────────> StringBuilder("Java")

builder ──────────> StringBuilder("Python")
```

Therefore:

> **The reference value was copied. The caller's variable was not passed by reference.**

---

# 24. Final Self-Check

Before considering Day 4 complete, I should be able to explain without reading:

1. what a method is;
2. method declaration vs invocation;
3. parameter vs argument;
4. return types;
5. `void`;
6. `return`;
7. local and block scope;
8. static vs instance methods;
9. Java method signatures;
10. why return type is not part of the signature;
11. method overloading;
12. overload resolution;
13. ambiguous overloads;
14. varargs;
15. why varargs must be last;
16. what pass-by-value means;
17. primitive parameter passing;
18. reference parameter passing;
19. why object mutation can be visible to the caller;
20. why reference reassignment is not visible to the caller;
21. why Java is not pass-by-reference;
22. how `String` behaves when passed to a method;
23. recursion;
24. base cases;
25. `StackOverflowError`;
26. overloading vs overriding at a high level.

Most importantly, I should be able to answer this confidently:

> **Is Java pass-by-value or pass-by-reference?**

with:

> **Java is always pass-by-value. For object arguments, the value being copied is the reference value.**