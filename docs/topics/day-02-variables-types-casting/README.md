# Day 02 — Variables, Primitive Types, Reference Types & Type Conversion

## Learning Objectives

By the end of this topic, I should be able to:

- explain what variables are in Java;
- distinguish declaration, initialization, and assignment;
- identify Java's eight primitive types;
- distinguish primitive types from reference types;
- explain the difference between local variables and fields;
- understand default values and definite assignment;
- explain widening and narrowing primitive conversions;
- use explicit casts when required;
- explain numeric promotion in Java expressions;
- recognise integer overflow and floating-point precision issues;
- explain the purpose of `final`;
- explain local variable type inference with `var`;
- answer common interview questions about Java variables and types.

---

# 1. Variables in Java

A variable is a named storage location associated with a type.

For example:

```java
int age = 27;
```

This statement contains three important concepts:

```text
int age = 27;
│   │     │
│   │     └── initial value
│   └──────── variable name
└──────────── variable type
```

---

## 1.1 Declaration

A variable is declared by specifying its type and name.

```java
int age;
```

At this point, a local variable has been declared but has not necessarily been assigned a value.

---

## 1.2 Initialization

Initialization is the first assignment of a value to a variable.

```java
int age = 27;
```

or:

```java
int age;
age = 27;
```

---

## 1.3 Assignment

After a variable has been initialized, another value can be assigned to it.

```java
int age = 27;

age = 28;
```

Unless the variable is restricted by `final`, its value can normally be changed.

---

# 2. Java Is Statically Typed

Java is a **statically typed language**.

This means the type of a variable is known at compile time and Java performs type checking before the program runs.

For example:

```java
int age = 27;
```

The following does not compile:

```java
age = "twenty-seven";
```

because a `String` value cannot be assigned to a variable of type `int`.

---

# 3. Primitive Types

Java defines eight primitive types.

| Type | Category | Typical Size | Example |
|---|---|---:|---|
| `byte` | integer | 8 bits | `byte value = 10;` |
| `short` | integer | 16 bits | `short value = 1000;` |
| `int` | integer | 32 bits | `int value = 100000;` |
| `long` | integer | 64 bits | `long value = 10L;` |
| `float` | floating-point | 32 bits | `float value = 3.14F;` |
| `double` | floating-point | 64 bits | `double value = 3.14;` |
| `char` | character / integral | 16 bits | `char value = 'A';` |
| `boolean` | logical | JVM-dependent representation | `boolean value = true;` |

> The table describes Java language-level primitive types. The physical runtime representation of values may involve JVM implementation details.

---

# 4. Integer Primitive Types

Java provides four signed integer primitive types:

```text
byte
short
int
long
```

Their ranges are:

| Type | Minimum | Maximum |
|---|---:|---:|
| `byte` | -128 | 127 |
| `short` | -32,768 | 32,767 |
| `int` | -2³¹ | 2³¹ - 1 |
| `long` | -2⁶³ | 2⁶³ - 1 |

Java integer types use signed two's-complement representation.

---

## 4.1 `int`

`int` is the most commonly used integer type.

```java
int users = 250;
```

Integer literals such as:

```java
10
500
100000
```

are normally treated as `int` literals when they fit within the `int` range.

---

## 4.2 `long`

A `long` literal may require the `L` suffix.

```java
long population = 8_000_000_000L;
```

Using uppercase `L` is preferred because lowercase `l` can look similar to the digit `1`.

---

## 4.3 Numeric Separators

Underscores can improve readability in numeric literals.

```java
int oneMillion = 1_000_000;
long population = 8_000_000_000L;
```

The underscores do not affect the numeric value.

---

# 5. Floating-Point Types

Java provides:

```text
float
double
```

---

## 5.1 `double`

`double` is the default floating-point type for decimal literals.

```java
double price = 19.99;
```

---

## 5.2 `float`

A `float` literal normally requires the `F` or `f` suffix.

```java
float temperature = 23.5F;
```

This does not compile:

```java
float temperature = 23.5;
```

because `23.5` is a `double` literal by default.

---

# 6. Floating-Point Precision

Floating-point values should not be assumed to represent every decimal value exactly.

For example:

```java
double result = 0.1 + 0.2;

System.out.println(result);
```

The result may be:

```text
0.30000000000000004
```

This happens because many decimal fractions cannot be represented exactly using binary floating-point representation.

---

## Financial Calculations

Using `double` for monetary values can be problematic when exact decimal arithmetic is required.

For such situations, Java commonly uses:

```java
BigDecimal
```

For example:

```java
import java.math.BigDecimal;

BigDecimal price =
        new BigDecimal("0.1")
                .add(new BigDecimal("0.2"));
```

`BigDecimal` will be studied in more depth later when appropriate.

---

# 7. `char`

A Java `char` represents a single UTF-16 code unit.

```java
char letter = 'A';
```

A character literal uses single quotes:

```java
'A'
```

A string uses double quotes:

```java
"A"
```

Therefore:

```java
char letter = 'A';
String text = "A";
```

are not the same type.

---

## 7.1 `char` Is an Integral Type

`char` is also an integral primitive type.

For example:

```java
char letter = 'A';

System.out.println((int) letter);
```

prints:

```text
65
```

because the numeric value of the UTF-16 code unit for `A` is 65.

---

## Unicode Note

Although `char` occupies 16 bits, not every Unicode character can be represented by a single Java `char`.

Some Unicode characters require a pair of UTF-16 code units known as a **surrogate pair**.

Therefore:

> A Java `char` should not always be interpreted as one complete human-readable Unicode character.

This is an important modern Java distinction.

---

# 8. `boolean`

A `boolean` represents one of two logical values:

```java
true
false
```

Example:

```java
boolean loggedIn = true;
```

Unlike some languages, Java does not treat integers as booleans.

This is invalid:

```java
if (1) {
    // does not compile
}
```

A Java condition must evaluate to a boolean value.

---

# 9. Primitive Types vs Reference Types

Java values can broadly be discussed as:

```text
Primitive values
Reference values
```

Primitive types include:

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

Examples of reference types include:

```text
String
arrays
classes
interfaces
enums
records
```

---

## 9.1 Primitive Example

```java
int age = 27;
```

`age` contains an `int` value.

---

## 9.2 Reference Example

```java
String name = "Alice";
```

`String` is not a primitive type.

The variable `name` contains a reference value associated with a `String` object.

At this stage, the useful conceptual distinction is:

```text
Primitive variable
      ↓
primitive value


Reference variable
      ↓
reference
      ↓
object
```

The exact JVM memory implementation will be studied later.

---

# 10. `null`

Reference variables can hold the special value:

```java
null
```

For example:

```java
String name = null;
```

`null` means the reference currently refers to no object.

Primitive variables cannot hold `null`.

This does not compile:

```java
int number = null;
```

---

# 11. Local Variables and Fields

Variables behave differently depending on where they are declared.

---

## 11.1 Local Variables

A variable declared inside a method, constructor, or block is a local variable.

```java
public static void main(String[] args) {
    int number;
}
```

Local variables do not automatically receive default values that can be used before assignment.

For example:

```java
public static void main(String[] args) {
    int number;

    System.out.println(number);
}
```

does not compile.

The compiler requires the local variable to be definitely assigned before it is read.

---

## 11.2 Fields

Fields are variables declared as members of a class.

```java
public class User {

    int age;
    boolean active;
    String name;
}
```

Fields receive default values.

Examples:

| Type | Default Value |
|---|---|
| integer primitives | `0` |
| floating-point primitives | `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| reference types | `null` |

---

# 12. Definite Assignment

Java performs **definite assignment analysis** for local variables.

The compiler must be able to determine that a local variable has been assigned a value before it is read.

Example:

```java
int number;

number = 10;

System.out.println(number);
```

This is valid.

However:

```java
int number;

if (someCondition) {
    number = 10;
}

System.out.println(number);
```

may fail to compile because the compiler cannot guarantee that `number` will be assigned when `someCondition` is false.

---

# 13. Type Conversion

A value of one primitive numeric type can sometimes be converted to another type.

Two important categories are:

```text
Widening conversion
Narrowing conversion
```

---

# 14. Widening Primitive Conversion

A widening conversion converts a value to a type that can represent a broader range of values in the relevant conversion relationship.

For example:

```java
int number = 100;

long largerNumber = number;
```

No explicit cast is required.

A simplified common widening path is:

```text
byte
  ↓
short
  ↓
int
  ↓
long
  ↓
float
  ↓
double
```

`char` can widen to:

```text
int
long
float
double
```

---

## Important Precision Note

"Widening" does not mean that the numeric value is always represented with perfect precision.

For example:

```java
int number = 16_777_217;

float value = number;

System.out.println(value);
```

The conversion is allowed implicitly, but `float` may not represent the exact integer value.

Therefore:

> Widening conversion means the conversion is permitted without an explicit cast; it does not guarantee that all numeric precision is preserved.

---

# 15. Narrowing Primitive Conversion

A narrowing conversion converts a value to a type with a more restricted representation.

For example:

```java
int number = 100;

byte smaller = (byte) number;
```

An explicit cast is normally required.

```text
int
 ↓
(byte)
 ↓
byte
```

---

## 15.1 Narrowing Can Lose Information

Example:

```java
int number = 130;

byte result = (byte) number;

System.out.println(result);
```

The result is:

```text
-126
```

because `130` cannot be represented within the range of a `byte`.

An explicit cast tells the compiler:

> I understand that this conversion may lose information.

It does not guarantee that the resulting value will remain numerically identical.

---

# 16. Casting Syntax

An explicit cast uses the target type in parentheses.

```java
double value = 9.8;

int result = (int) value;
```

`result` becomes:

```text
9
```

The fractional part is discarded.

It is not rounded.

---

# 17. Numeric Promotion in Expressions

Java performs numeric promotion when evaluating arithmetic expressions.

A very important rule is that:

```text
byte
short
char
```

are generally promoted to:

```text
int
```

during arithmetic operations.

For example:

```java
byte a = 10;
byte b = 20;

byte result = a + b;
```

does not compile.

Why?

Because:

```java
a + b
```

is evaluated as an `int`.

Therefore:

```java
int result = a + b;
```

is valid.

---

## 17.1 Explicit Cast

This can compile:

```java
byte result = (byte) (a + b);
```

but the programmer must accept the possibility of narrowing and overflow.

---

# 18. Compound Assignment

Compound assignment operators contain an implicit narrowing conversion.

For example:

```java
byte value = 10;

value += 5;
```

is valid.

Conceptually, it behaves approximately like:

```java
value = (byte) (value + 5);
```

This is different from:

```java
value = value + 5;
```

which does not compile because `value + 5` is promoted to `int`.

This is a common Java interview question.

---

# 19. Integer Overflow

Java integer primitives have fixed ranges.

Consider:

```java
int number = Integer.MAX_VALUE;

System.out.println(number);
System.out.println(number + 1);
```

The output is:

```text
2147483647
-2147483648
```

The value wraps around because of integer overflow.

Java does not automatically throw an exception for ordinary integer overflow.

---

## Detecting Overflow

Java provides methods such as:

```java
Math.addExact()
Math.subtractExact()
Math.multiplyExact()
```

For example:

```java
int result =
        Math.addExact(Integer.MAX_VALUE, 1);
```

throws:

```text
ArithmeticException
```

instead of silently overflowing.

---

# 20. Integer Division

When both operands are integer types, Java performs integer division.

```java
int result = 5 / 2;

System.out.println(result);
```

Output:

```text
2
```

The fractional part is discarded.

To perform floating-point division:

```java
double result = 5.0 / 2;
```

Result:

```text
2.5
```

or:

```java
double result = (double) 5 / 2;
```

---

# 21. Literal Types

The type of a literal can affect an expression.

Examples:

```java
10      // int
10L     // long

3.14    // double
3.14F   // float

'A'     // char
"Java"  // String

true    // boolean
```

Understanding literal types is important because Java performs type checking before assignment and during expressions.

---

# 22. `final` Variables

A variable declared with `final` can be assigned only once.

```java
final int maxUsers = 100;
```

This is invalid:

```java
maxUsers = 200;
```

---

## 22.1 `final` References

An important distinction is that a `final` reference cannot be reassigned, but the referenced object may still be mutable.

For example:

```java
final StringBuilder builder =
        new StringBuilder("Java");

builder.append(" Core");
```

This is allowed.

But:

```java
builder = new StringBuilder();
```

is not allowed.

Therefore:

> `final` prevents reassignment of the variable. It does not automatically make the referenced object immutable.

This distinction will become important later when studying immutability.

---

# 23. Constants

Java commonly uses:

```java
static final
```

for class-level constants.

Example:

```java
public static final int MAX_RETRIES = 3;
```

By convention, constant names are commonly written using uppercase letters with underscores.

---

# 24. Local Variable Type Inference with `var`

Modern Java allows local variable type inference using:

```java
var
```

Example:

```java
var name = "Alice";
var age = 27;
```

The compiler infers:

```text
name → String
age  → int
```

---

## 24.1 `var` Does Not Make Java Dynamically Typed

Java remains statically typed.

For example:

```java
var age = 27;
```

is effectively inferred as an `int`.

This does not work:

```java
age = "twenty-seven";
```

because `age` remains an `int`.

---

## 24.2 `var` Requires an Initializer

This is invalid:

```java
var value;
```

because the compiler has no value from which to infer a type.

---

## 24.3 `var` Is for Local Variables

`var` is intended for local variable type inference.

It cannot simply replace explicit types everywhere in Java.

For example, it cannot be used as a normal field declaration:

```java
class User {
    var name = "Alice"; // invalid
}
```

---

## 24.4 Readability

`var` should be used when the inferred type remains clear.

For example:

```java
var users = new ArrayList<User>();
```

can be readable.

However, code such as:

```java
var result = process();
```

may be less clear if the return type of `process()` is not obvious.

Type inference should improve readability rather than hide useful information.

---

# 25. Primitive Assignment Copies the Value

Consider:

```java
int a = 10;
int b = a;

b = 20;
```

The result is:

```text
a = 10
b = 20
```

Assigning a primitive variable copies its primitive value.

Conceptually:

```text
a → 10

b = a

a → 10
b → 10

b = 20

a → 10
b → 20
```

---

# 26. Reference Assignment Copies the Reference Value

Consider:

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second = first;

second.append(" Core");
```

Both variables refer to the same object.

Conceptually:

```text
first ──┐
        ├──> StringBuilder("Java")
second ─┘
```

After:

```java
second.append(" Core");
```

both references still refer to the same modified object.

This distinction becomes very important when studying:

- methods;
- parameter passing;
- objects;
- mutability.

---

# 27. `==` — Initial Preview

For primitive values, `==` compares values.

```java
int a = 10;
int b = 10;

System.out.println(a == b);
```

prints:

```text
true
```

For reference types, `==` compares reference identity rather than object content.

```java
StringBuilder a =
        new StringBuilder("Java");

StringBuilder b =
        new StringBuilder("Java");

System.out.println(a == b);
```

prints:

```text
false
```

even though the objects contain similar text.

Object equality will be covered properly later when studying:

```text
equals()
hashCode()
```

---

# 28. Common Mistakes

## Mistake 1 — Assuming local variables have default values

```java
int number;

System.out.println(number);
```

This does not compile.

Local variables must be definitely assigned before use.

---

## Mistake 2 — Assuming all numeric conversions preserve the value exactly

```java
int value = 16_777_217;
float converted = value;
```

The conversion is allowed, but precision may be lost.

---

## Mistake 3 — Believing a cast makes a value safe

```java
int number = 130;
byte result = (byte) number;
```

The cast allows the conversion but does not prevent information loss.

---

## Mistake 4 — Forgetting numeric promotion

```java
byte a = 10;
byte b = 20;

byte c = a + b;
```

does not compile because `a + b` is promoted to `int`.

---

## Mistake 5 — Expecting integer division to produce a decimal result

```java
double result = 5 / 2;
```

`5 / 2` is evaluated first using integer division, producing `2`.

The result then becomes:

```text
2.0
```

To get `2.5`:

```java
double result = 5.0 / 2;
```

---

## Mistake 6 — Assuming `final` makes an object immutable

`final` prevents the variable from being reassigned.

It does not necessarily prevent mutation of the referenced object.

---

## Mistake 7 — Thinking `var` means dynamic typing

`var` performs compile-time local variable type inference.

The inferred type remains fixed.

---

# 29. Day 2 Mental Model

The central ideas from this topic are:

```text
Variable
│
├── has a type
├── has a name
└── holds a value
      │
      ├── primitive value
      │
      └── reference value
```

For numeric types:

```text
Conversion
│
├── Widening
│     └── normally implicit
│
└── Narrowing
      └── normally requires explicit cast
```

And for expressions:

```text
byte / short / char
        ↓
     arithmetic
        ↓
      promoted
        ↓
        int
```

---

# 30. Day 2 Summary

I should remember:

1. Java is statically typed.
2. Java has eight primitive types.
3. Primitive values and reference values are different concepts.
4. Local variables must be definitely assigned before use.
5. Fields receive default values.
6. Widening conversions are commonly implicit.
7. Narrowing conversions generally require explicit casts.
8. Casting can lose information.
9. `byte`, `short`, and `char` are generally promoted to `int` in arithmetic expressions.
10. Integer overflow normally does not throw an exception automatically.
11. Integer division discards the fractional part.
12. Floating-point arithmetic can have precision limitations.
13. `final` prevents reassignment but does not automatically make an object immutable.
14. `var` performs compile-time type inference and does not make Java dynamically typed.
15. Primitive assignment copies the primitive value.
16. Reference assignment copies the reference value.