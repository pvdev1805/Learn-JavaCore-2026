# Day 02 — Variables, Types & Type Conversion: Interview Notes

## Purpose

This document contains interview questions related to:

- Java variables;
- primitive types;
- reference types;
- type conversion;
- numeric promotion;
- overflow;
- floating-point precision;
- `final`;
- `var`.

The goal is to understand the reasoning behind each answer rather than memorising exact wording.

---

# 1. Java Type System

## Q1. Is Java statically typed or dynamically typed?

### Short Answer

Java is statically typed.

The type of a variable is known and checked at compile time.

For example:

```java
int age = 27;
```

The variable `age` cannot later be assigned a `String`:

```java
age = "twenty-seven";
```

because this violates Java's type rules.

---

## Q2. What does it mean for Java to be strongly typed?

### Short Answer

Java enforces rules about which values can be used with which types and does not generally allow arbitrary incompatible conversions.

For example, a `String` cannot simply be assigned to an `int`, and an `int` cannot be used directly as a boolean condition.

### Interview Note

The term **strongly typed** does not have one universally precise definition across all programming-language theory.

For interviews, it is safer to explain the behaviour rather than rely only on the label.

---

# 2. Primitive Types

## Q3. What are the eight primitive types in Java?

### Short Answer

Java has eight primitive types:

```text
byte
short
int
long
float
double
char
boolean
```

They can be grouped as:

```text
Integer:
byte, short, int, long

Floating-point:
float, double

Character:
char

Logical:
boolean
```

---

## Q4. What is the difference between `int` and `long`?

### Short Answer

Both are signed integer primitive types.

`int` is 32 bits, while `long` is 64 bits and can represent a much larger numeric range.

A `long` literal may require an `L` suffix:

```java
long value = 8_000_000_000L;
```

---

## Q5. Why do we write `L` for some `long` literals?

### Short Answer

Integer literals are normally treated as `int` when possible.

If a literal is intended to be a `long`, particularly when it exceeds the `int` range, the `L` suffix identifies it as a `long` literal.

Uppercase `L` is preferred because lowercase `l` can look similar to the digit `1`.

---

## Q6. What is the default type of a decimal floating-point literal?

### Short Answer

A floating-point literal such as:

```java
3.14
```

is a `double` by default.

Therefore, a `float` literal normally requires the `F` suffix:

```java
float value = 3.14F;
```

---

# 3. `char`

## Q7. What is a `char` in Java?

### Short Answer

A Java `char` is a 16-bit primitive type representing a UTF-16 code unit.

For example:

```java
char letter = 'A';
```

`char` is also an integral type.

---

## Q8. Is a Java `char` always one Unicode character?

### Short Answer

No.

A Java `char` represents one UTF-16 code unit.

Some Unicode characters require two UTF-16 code units, known as a surrogate pair.

Therefore, one human-readable Unicode character is not always equivalent to one Java `char`.

---

## Q9. What's the difference between `'A'` and `"A"`?

### Short Answer

```java
'A'
```

is a `char` literal.

```java
"A"
```

is a `String`.

They are different types.

---

# 4. Primitive vs Reference Types

## Q10. What is the difference between a primitive type and a reference type?

### Short Answer

A primitive variable directly holds a primitive value.

A reference variable holds a reference value associated with an object.

For example:

```java
int age = 27;
String name = "Alice";
```

`age` contains an `int` value.

`name` contains a reference associated with a `String` object.

---

## Q11. Is `String` a primitive type?

### Short Answer

No.

`String` is a reference type represented by the `String` class.

It may sometimes appear primitive-like because Java provides special syntax for string literals:

```java
String name = "Alice";
```

but `String` is still a class.

---

## Q12. Can a primitive variable contain `null`?

### Short Answer

No.

`null` is a reference value and can be assigned to reference variables.

For example:

```java
String name = null;
```

but this is invalid:

```java
int number = null;
```

---

# 5. Variables and Default Values

## Q13. What is the difference between declaration, initialization, and assignment?

### Short Answer

Declaration introduces a variable:

```java
int age;
```

Initialization provides its first value:

```java
int age = 27;
```

Assignment gives the variable a value:

```java
age = 28;
```

Initialization is therefore the first assignment.

---

## Q14. Do local variables receive default values?

### Short Answer

No usable default value is automatically provided for an uninitialized local variable.

A local variable must be definitely assigned before it is read.

This does not compile:

```java
int number;

System.out.println(number);
```

---

## Q15. Do fields receive default values?

### Short Answer

Yes.

Instance fields and static fields receive default values if they are not explicitly initialized.

Examples include:

```text
integer primitives → 0
floating point     → 0.0
boolean            → false
char               → '\u0000'
references         → null
```

---

## Q16. Why does Java require local variables to be initialized before use?

### Short Answer

Java performs definite assignment analysis at compile time.

The compiler requires a local variable to have a known assigned value before it can be read.

This helps prevent the use of uninitialized local data.

---

# 6. Widening and Narrowing

## Q17. What is widening primitive conversion?

### Short Answer

A widening primitive conversion converts a value to another primitive type through a conversion Java allows without an explicit cast.

For example:

```java
int value = 100;
long result = value;
```

The compiler performs this conversion implicitly.

---

## Q18. What is narrowing primitive conversion?

### Short Answer

A narrowing primitive conversion converts a value into a type with a more restricted representation and normally requires an explicit cast.

For example:

```java
int value = 100;
byte result = (byte) value;
```

---

## Q19. Why does narrowing normally require an explicit cast?

### Short Answer

Because narrowing may lose information or change the value.

The explicit cast communicates that the programmer intentionally accepts that risk.

---

## Q20. Does an explicit cast guarantee that the numeric value is preserved?

### Short Answer

No.

A cast allows the conversion, but the result may lose information.

For example:

```java
int number = 130;
byte result = (byte) number;
```

produces:

```text
-126
```

because `130` is outside the range of `byte`.

---

## Q21. What happens when a `double` is cast to an `int`?

### Short Answer

The fractional part is discarded.

For example:

```java
int value = (int) 9.8;
```

produces:

```text
9
```

It is truncation toward zero, not normal mathematical rounding.

---

# 7. Widening and Precision

## Q22. Does widening conversion always preserve exact precision?

### Short Answer

No.

A widening primitive conversion does not necessarily guarantee exact numeric precision.

For example:

```java
int number = 16_777_217;
float value = number;
```

is an allowed widening conversion, but `float` may not represent the integer exactly.

### Important Interview Point

"Widening" describes the allowed conversion relationship, not a guarantee that every value will remain bit-for-bit or numerically exact.

---

# 8. Numeric Promotion

## Q23. Why doesn't this compile?

```java
byte a = 10;
byte b = 20;

byte result = a + b;
```

### Short Answer

Because Java performs binary numeric promotion.

`byte`, `short`, and `char` operands are generally promoted to `int` when used in arithmetic expressions.

Therefore:

```java
a + b
```

produces an `int`, not a `byte`.

This works:

```java
int result = a + b;
```

---

## Q24. Can I fix it using a cast?

### Short Answer

Yes:

```java
byte result = (byte) (a + b);
```

but the cast may cause information loss if the result is outside the `byte` range.

---

# 9. Compound Assignment

## Q25. Why does this compile?

```java
byte value = 10;

value += 5;
```

but this does not?

```java
value = value + 5;
```

### Short Answer

`value + 5` undergoes numeric promotion and produces an `int`.

Therefore:

```java
value = value + 5;
```

attempts to assign an `int` to a `byte`.

However, compound assignment performs an implicit conversion back to the type of the left-hand variable.

Conceptually:

```java
value += 5;
```

behaves approximately like:

```java
value = (byte) (value + 5);
```

---

# 10. Integer Division

## Q26. What is the result of this code?

```java
double result = 5 / 2;
```

### Answer

```text
2.0
```

### Explanation

Both operands are integers.

Therefore:

```java
5 / 2
```

uses integer division and produces:

```text
2
```

That value is then widened to:

```text
2.0
```

for assignment to the `double`.

---

## Q27. How can we make the result `2.5`?

### Short Answer

At least one operand must participate as a floating-point value.

For example:

```java
double result = 5.0 / 2;
```

or:

```java
double result = (double) 5 / 2;
```

---

# 11. Integer Overflow

## Q28. What happens when an `int` exceeds `Integer.MAX_VALUE`?

### Short Answer

Ordinary integer arithmetic can overflow and wrap around.

For example:

```java
int value = Integer.MAX_VALUE;

System.out.println(value + 1);
```

produces:

```text
-2147483648
```

Java does not automatically throw an exception for ordinary `int` overflow.

---

## Q29. How can Java detect integer overflow?

### Short Answer

Java provides exact arithmetic helper methods such as:

```java
Math.addExact()
Math.subtractExact()
Math.multiplyExact()
```

These methods throw an `ArithmeticException` when overflow occurs.

---

# 12. Floating-Point Precision

## Q30. Why can `0.1 + 0.2` produce a value such as `0.30000000000000004`?

### Short Answer

Because binary floating-point representation cannot exactly represent every decimal fraction.

`double` stores an approximation for many decimal values, and arithmetic on those approximations may expose small rounding errors.

---

## Q31. Should `double` be used for money?

### Short Answer

It is usually not appropriate when exact decimal arithmetic is required.

For financial calculations where decimal precision matters, `BigDecimal` is commonly used.

---

## Q32. Is `BigDecimal` a primitive type?

### Short Answer

No.

`BigDecimal` is a class and therefore a reference type.

---

# 13. `final`

## Q33. What does `final` mean for a variable?

### Short Answer

A `final` variable can be assigned only once.

For example:

```java
final int maxUsers = 100;
```

It cannot later be reassigned.

---

## Q34. Does `final` make an object immutable?

### Short Answer

No.

For a reference variable, `final` prevents reassignment of the reference variable.

It does not necessarily prevent mutation of the referenced object.

For example:

```java
final StringBuilder builder =
        new StringBuilder("Java");

builder.append(" Core");
```

is valid.

But:

```java
builder = new StringBuilder();
```

is not.

---

## Q35. What is the difference between a final reference and an immutable object?

### Short Answer

A final reference cannot be reassigned.

An immutable object cannot have its observable state changed after creation.

These are separate concepts.

A final variable can refer to a mutable object.

---

# 14. `var`

## Q36. What is `var` in Java?

### Short Answer

`var` enables local variable type inference.

For example:

```java
var name = "Alice";
```

The compiler infers that `name` is a `String`.

---

## Q37. Does `var` make Java dynamically typed?

### Short Answer

No.

The type is inferred at compile time and remains fixed.

For example:

```java
var age = 27;
```

infers `int`.

This does not compile:

```java
age = "twenty-seven";
```

---

## Q38. Why can't this compile?

```java
var value;
```

### Short Answer

Because the compiler needs an initializer to infer the variable's type.

Without an initializer, there is no type information for local variable type inference.

---

## Q39. Can `var` be used for class fields?

### Short Answer

No.

Java's `var` feature is for local variable type inference and cannot be used as a normal field type declaration.

---

## Q40. When should `var` be used?

### Short Answer

`var` can be useful when the inferred type is obvious and it improves readability.

For example:

```java
var users = new ArrayList<User>();
```

However, it should not be used merely to hide useful type information.

Readability should guide the decision.

---

# 15. Primitive and Reference Assignment

## Q41. What happens when one primitive variable is assigned to another?

### Short Answer

The primitive value is copied.

For example:

```java
int a = 10;
int b = a;

b = 20;
```

Changing `b` does not change `a`.

---

## Q42. What happens when one reference variable is assigned to another?

### Short Answer

The reference value is copied.

Both variables may therefore refer to the same object.

For example:

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second = first;
```

Both references point to the same `StringBuilder` object.

---

## Q43. Does Java store objects directly inside reference variables?

### Short Answer

At the Java language level, a reference variable stores a reference value rather than the object itself.

The exact low-level representation of references is a JVM implementation detail.

---

# 16. `==`

## Q44. What does `==` do with primitive values?

### Short Answer

For primitive values, `==` compares values after any required numeric promotion.

For example:

```java
int a = 10;
int b = 10;

a == b
```

is `true`.

---

## Q45. What does `==` do with reference types?

### Short Answer

For reference values, `==` checks whether the references refer to the same object, or whether both are `null`.

It does not generally compare object content.

Object content equality is commonly implemented using:

```java
equals()
```

which will be studied later.

---

# 17. Bonus Interview Questions

## Q46. Is `boolean` represented as one bit in Java?

### Short Answer

The Java language defines the logical values `true` and `false`, but programmers should not assume a specific one-bit physical representation.

The JVM and implementation may represent boolean values differently internally.

---

## Q47. Can Java automatically convert an `int` to a `boolean`?

### Short Answer

No.

Java does not treat numeric values as boolean values.

This is invalid:

```java
if (1) {
}
```

A Java condition must produce a boolean.

---

## Q48. Why does this fail?

```java
float value = 10.5;
```

### Short Answer

Because `10.5` is a `double` literal by default.

A `double` cannot be implicitly narrowed to `float`.

Use:

```java
float value = 10.5F;
```

or an explicit cast if appropriate.

---

## Q49. Why does this fail?

```java
long value = 3_000_000_000;
```

### Short Answer

The literal is interpreted as an integer literal, and without the `L` suffix its value is not a valid `int` literal.

Use:

```java
long value = 3_000_000_000L;
```

---

## Q50. Is casting the same as parsing?

### Short Answer

No.

Casting converts between compatible types according to Java's type-conversion rules.

Parsing interprets text and produces a value.

For example:

```java
int value = Integer.parseInt("123");
```

parses a `String` into an `int`.

This is not equivalent to:

```java
(int) "123"
```

which is invalid.

---

## Q51. Can we cast a `String` directly to an `int`?

### Short Answer

No.

A `String` is a reference type and `int` is a primitive type.

To interpret numeric text as an integer, use parsing:

```java
int number = Integer.parseInt("123");
```

---

## Q52. What is the difference between implicit and explicit conversion?

### Short Answer

An implicit conversion is performed automatically by the compiler when the conversion is permitted without an explicit cast.

For example:

```java
int number = 10;
long result = number;
```

An explicit conversion uses a cast:

```java
long number = 10;
int result = (int) number;
```

---

# 18. Common Interview Traps

## Trap 1 — Primitive count

> Java has seven primitive types.

❌ Incorrect.

Java has eight.

---

## Trap 2 — String

> `String` is a primitive because Java gives it special syntax.

❌ Incorrect.

`String` is a class and therefore a reference type.

---

## Trap 3 — Local defaults

> An uninitialized local `int` automatically starts at zero.

❌ Incorrect.

Local variables must be definitely assigned before use.

---

## Trap 4 — Casting

> A cast safely converts the value.

❌ Misleading.

A cast permits the conversion but may lose information.

---

## Trap 5 — Widening

> Widening always means no precision can ever be lost.

❌ Incorrect.

For example, some `int` values cannot be represented exactly as `float`.

---

## Trap 6 — Byte arithmetic

> `byte + byte` produces a `byte`.

❌ Incorrect.

The operands are generally promoted to `int`.

---

## Trap 7 — Integer division

```java
double result = 5 / 2;
```

> produces `2.5`.

❌ Incorrect.

It produces `2.0`.

---

## Trap 8 — Overflow

> Java throws an exception automatically whenever an `int` overflows.

❌ Incorrect.

Ordinary integer arithmetic can silently wrap around.

---

## Trap 9 — `final`

> A final reference makes the object immutable.

❌ Incorrect.

It prevents reference reassignment.

---

## Trap 10 — `var`

> `var` makes Java dynamically typed.

❌ Incorrect.

The compiler infers a static type.

---

## Trap 11 — `char`

> One `char` always equals one Unicode character.

❌ Incorrect.

One `char` is one UTF-16 code unit.

---

## Trap 12 — Boolean representation

> A Java boolean is guaranteed to occupy exactly one bit.

❌ Not a valid Java language-level assumption.

---

# 19. Rapid-Fire Revision

**How many primitive types does Java have?**

Eight.

---

**Is `String` primitive?**

No. It is a reference type.

---

**Default integer literal type?**

Normally `int`.

---

**Default floating-point literal type?**

`double`.

---

**Why use `L`?**

To identify a `long` literal.

---

**Why use `F`?**

To identify a `float` literal.

---

**Can primitives contain `null`?**

No.

---

**Do local variables get usable default values automatically?**

No.

---

**Do fields get default values?**

Yes.

---

**What is widening conversion?**

A primitive conversion normally allowed without an explicit cast.

---

**What is narrowing conversion?**

A conversion with greater risk of information loss that normally requires an explicit cast.

---

**Does casting guarantee safety?**

No.

---

**What is `(int) 9.8`?**

`9`.

---

**What is `5 / 2`?**

`2`.

---

**What is assigned by `double result = 5 / 2`?**

`2.0`.

---

**What type is `byte + byte` generally promoted to?**

`int`.

---

**Does ordinary integer overflow throw automatically?**

No.

---

**What does `final` prevent?**

Reassignment of the variable.

---

**Does final reference mean immutable object?**

No.

---

**Does `var` mean dynamic typing?**

No.

---

**What does primitive assignment copy?**

The primitive value.

---

**What does reference assignment copy?**

The reference value.

---

# 20. Interview English Vocabulary

Useful phrases:

- statically typed language
- primitive type
- reference type
- compile-time type checking
- variable declaration
- variable initialization
- variable assignment
- definite assignment
- default value
- widening primitive conversion
- narrowing primitive conversion
- implicit conversion
- explicit cast
- information loss
- numeric promotion
- integer overflow
- floating-point precision
- binary floating-point representation
- local variable type inference
- reference reassignment
- mutable object
- immutable object

Useful answer patterns:

> **Java performs this check at compile time.**

> **The compiler can perform this conversion implicitly because...**

> **An explicit cast is required because the conversion may lose information.**

> **The important distinction is between...**

> **Although the conversion is allowed, precision may still be lost.**

> **The expression is evaluated before the assignment takes place.**

> **`final` applies to the variable, not automatically to the mutability of the object.**

> **`var` only removes the need to write the type explicitly; the type is still determined at compile time.**

---

# 21. Mini Interview Drills

Try answering these without reading the model answers.

## Drill 1

Why does this fail?

```java
byte x = 10;
byte y = 20;
byte z = x + y;
```

---

## Drill 2

What is printed?

```java
int value = Integer.MAX_VALUE;

System.out.println(value + 1);
```

---

## Drill 3

What is the result?

```java
double result = 5 / 2;
```

Explain why.

---

## Drill 4

What's the difference between:

```java
final StringBuilder builder =
        new StringBuilder();
```

and an immutable object?

---

## Drill 5

Does this make Java dynamically typed?

```java
var value = 10;
```

Explain why or why not.

---

## Drill 6

Why can this lose precision even though no cast is required?

```java
int value = 16_777_217;
float result = value;
```

---

## Drill 7

What is the difference between:

```java
int number = Integer.parseInt("123");
```

and casting?

---

## Drill 8

What is copied here?

```java
StringBuilder a =
        new StringBuilder("Java");

StringBuilder b = a;
```

Does Java create a second `StringBuilder` object?

---

# 22. Final Self-Check

Before considering Day 2 complete, I should be able to explain without reading:

1. what static typing means;
2. all eight Java primitive types;
3. primitive vs reference types;
4. why `String` is not primitive;
5. declaration vs initialization vs assignment;
6. local variables vs fields;
7. definite assignment;
8. default field values;
9. widening vs narrowing conversions;
10. implicit vs explicit conversion;
11. why casts can lose information;
12. numeric promotion;
13. why `byte + byte` produces an `int`;
14. compound assignment behaviour;
15. integer division;
16. integer overflow;
17. floating-point precision;
18. why `double` is problematic for exact monetary arithmetic;
19. `char` and UTF-16;
20. what `final` actually guarantees;
21. why a final reference does not imply immutability;
22. what `var` does;
23. why `var` does not make Java dynamically typed;
24. primitive assignment vs reference assignment;
25. the initial difference between primitive `==` and reference `==`.

If I can explain these naturally and answer the drills, Day 2 is complete.