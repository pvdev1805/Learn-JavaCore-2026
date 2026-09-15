# Day 03 — Operators & Control Flow

## Learning Objectives

By the end of this topic, I should be able to:

- explain the main categories of Java operators;
- understand arithmetic, relational, logical, assignment, and unary operators;
- explain integer division and the remainder operator;
- distinguish pre-increment from post-increment;
- explain short-circuit evaluation with `&&` and `||`;
- understand operator precedence and use parentheses appropriately;
- write conditional logic using `if`, `else if`, and `else`;
- use the conditional (`?:`) operator appropriately;
- explain traditional `switch` statements and modern `switch` expressions;
- use `for`, enhanced `for`, `while`, and `do-while` loops;
- explain `break` and `continue`;
- recognise common control-flow mistakes;
- answer common interview questions about Java operators and control flow.

---

# 1. Operators in Java

Operators perform operations on values and variables.

For example:

```java
int total = price + tax;
```

In this expression:

```text
price + tax
      ↑
   operator
```

`+` is an arithmetic operator.

Common categories include:

```text
Operators
├── Arithmetic
├── Assignment
├── Relational
├── Logical
├── Unary
├── Bitwise
├── Shift
└── Conditional
```

This topic focuses primarily on operators commonly encountered in everyday Java programming and interviews.

---

# 2. Arithmetic Operators

Java provides the following basic arithmetic operators:

| Operator | Meaning |
|---|---|
| `+` | addition |
| `-` | subtraction |
| `*` | multiplication |
| `/` | division |
| `%` | remainder |

Example:

```java
int a = 10;
int b = 3;

System.out.println(a + b); // 13
System.out.println(a - b); // 7
System.out.println(a * b); // 30
System.out.println(a / b); // 3
System.out.println(a % b); // 1
```

---

# 3. Integer Division

When both operands are integer types, Java performs integer division.

```java
int result = 10 / 3;
```

Result:

```text
3
```

The fractional part is discarded.

Even this:

```java
double result = 10 / 3;
```

produces:

```text
3.0
```

because the division happens before assignment.

To perform floating-point division:

```java
double result = 10.0 / 3;
```

or:

```java
double result = (double) 10 / 3;
```

---

# 4. Remainder Operator `%`

The remainder operator returns the remainder after division.

```java
int remainder = 10 % 3;
```

Result:

```text
1
```

A common use is checking whether a number is even:

```java
if (number % 2 == 0) {
    System.out.println("Even");
}
```

or odd:

```java
if (number % 2 != 0) {
    System.out.println("Odd");
}
```

---

# 5. Assignment Operators

The basic assignment operator is:

```java
=
```

Example:

```java
int number = 10;
```

Java also provides compound assignment operators:

```text
+=
-=
*=
/=
%=
```

Example:

```java
int score = 10;

score += 5;
```

is conceptually similar to:

```java
score = score + 5;
```

However, as seen in Day 2, compound assignment can include an implicit conversion back to the type of the left-hand variable.

For example:

```java
byte value = 10;

value += 5;
```

compiles, whereas:

```java
value = value + 5;
```

does not compile because `value + 5` is promoted to `int`.

---

# 6. Unary Operators

Unary operators operate on a single operand.

Common examples include:

| Operator | Meaning |
|---|---|
| `+` | unary plus |
| `-` | unary minus |
| `++` | increment |
| `--` | decrement |
| `!` | logical NOT |
| `~` | bitwise complement |

Example:

```java
int number = 10;

number++;
number--;

boolean active = true;

System.out.println(!active);
```

---

# 7. Pre-Increment vs Post-Increment

Java provides both:

```java
++x
```

and:

```java
x++
```

Both increment `x`, but the value produced by the expression differs.

---

## 7.1 Pre-Increment

```java
int x = 5;

int y = ++x;
```

Conceptually:

```text
increment x
    ↓
x becomes 6
    ↓
expression produces 6
    ↓
y becomes 6
```

Result:

```text
x = 6
y = 6
```

---

## 7.2 Post-Increment

```java
int x = 5;

int y = x++;
```

Conceptually:

```text
expression produces old value 5
    ↓
y becomes 5
    ↓
x is incremented to 6
```

Result:

```text
x = 6
y = 5
```

---

## 7.3 Avoid Overly Clever Expressions

Code such as:

```java
int result = x++ + ++x;
```

may be legal but is unnecessarily difficult to read.

Prefer simple code where side effects are obvious.

Readable code is generally more valuable than demonstrating knowledge of operator tricks.

---

# 8. Relational Operators

Relational operators compare values.

| Operator | Meaning |
|---|---|
| `==` | equal |
| `!=` | not equal |
| `>` | greater than |
| `<` | less than |
| `>=` | greater than or equal |
| `<=` | less than or equal |

Example:

```java
int age = 27;

System.out.println(age >= 18);
```

Result:

```text
true
```

Relational expressions produce boolean results.

---

# 9. `==` with Primitive Values

For primitive values, `==` compares values after any required numeric promotion.

```java
int a = 10;
int b = 10;

System.out.println(a == b);
```

Result:

```text
true
```

---

# 10. `==` with Reference Values

For reference values, `==` checks reference identity.

Example:

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second =
        new StringBuilder("Java");

System.out.println(first == second);
```

Result:

```text
false
```

because these are two different objects.

Object content equality is commonly checked using `equals()` when the class provides an appropriate implementation.

```java
String first = new String("Java");
String second = new String("Java");

System.out.println(first == second);      // false
System.out.println(first.equals(second)); // true
```

> `equals()` and `hashCode()` will be studied properly later. At this stage, remember that `==` on references is about identity rather than general object-content equality.

---

# 11. Logical Operators

Important logical operators include:

| Operator | Meaning |
|---|---|
| `&&` | logical AND |
| `||` | logical OR |
| `!` | logical NOT |

Example:

```java
int age = 27;
boolean hasLicence = true;

if (age >= 18 && hasLicence) {
    System.out.println("Condition satisfied");
}
```

---

# 12. Logical AND `&&`

For:

```java
conditionA && conditionB
```

the result is `true` only when both conditions are `true`.

Truth table:

| A | B | A && B |
|---|---|---|
| false | false | false |
| false | true | false |
| true | false | false |
| true | true | true |

---

# 13. Logical OR `||`

For:

```java
conditionA || conditionB
```

the result is `true` when at least one condition is `true`.

| A | B | A \|\| B |
|---|---|---|
| false | false | false |
| false | true | true |
| true | false | true |
| true | true | true |

---

# 14. Logical NOT `!`

`!` reverses a boolean value.

```java
boolean active = true;

System.out.println(!active);
```

Result:

```text
false
```

---

# 15. Short-Circuit Evaluation

`&&` and `||` perform **short-circuit evaluation**.

This means Java may skip evaluation of the right-hand operand when the result is already known.

---

## 15.1 `&&`

Consider:

```java
if (user != null && user.isActive()) {
    // ...
}
```

If:

```java
user != null
```

is `false`, Java does not evaluate:

```java
user.isActive()
```

because the whole `&&` expression must already be `false`.

This can prevent a `NullPointerException`.

---

## 15.2 `||`

Consider:

```java
if (isAdmin || hasPermission()) {
    // ...
}
```

If:

```java
isAdmin
```

is already `true`, Java does not need to evaluate:

```java
hasPermission()
```

because the entire `||` expression is already `true`.

---

# 16. `&&` vs `&` and `||` vs `|`

When used with boolean operands:

```java
&&
||
```

perform short-circuit evaluation.

By contrast:

```java
&
|
```

can also operate on boolean operands, but both operands are evaluated.

Example:

```java
boolean result =
        false && expensiveOperation();
```

`expensiveOperation()` is not called.

But:

```java
boolean result =
        false & expensiveOperation();
```

`expensiveOperation()` is evaluated.

`&` and `|` also have bitwise meanings when used with integral types.

---

# 17. Operator Precedence

Operators have precedence rules.

For example:

```java
int result = 2 + 3 * 4;
```

produces:

```text
14
```

because multiplication has higher precedence than addition.

Equivalent:

```java
int result = 2 + (3 * 4);
```

To change the order:

```java
int result = (2 + 3) * 4;
```

Result:

```text
20
```

---

## Readability Rule

Even when precedence rules make an expression technically unambiguous, parentheses can improve readability.

Prefer:

```java
boolean eligible =
        (age >= 18) && (hasLicence || hasPermit);
```

when the grouping helps communicate intent.

Do not rely on memorising every precedence level when readable parentheses can make the logic obvious.

---

# 18. `if` Statement

The `if` statement executes code conditionally.

```java
if (temperature > 30) {
    System.out.println("Hot");
}
```

The condition must evaluate to `boolean`.

Unlike some languages, this is invalid:

```java
if (1) {
    // invalid Java
}
```

---

# 19. `if-else`

```java
if (age >= 18) {
    System.out.println("Adult");
} else {
    System.out.println("Minor");
}
```

Exactly one branch is executed.

---

# 20. `else if`

Multiple conditions can be evaluated using:

```java
if (score >= 85) {
    System.out.println("High Distinction");
} else if (score >= 75) {
    System.out.println("Distinction");
} else if (score >= 65) {
    System.out.println("Credit");
} else if (score >= 50) {
    System.out.println("Pass");
} else {
    System.out.println("Fail");
}
```

Conditions are checked from top to bottom.

Once a matching branch is found, the remaining branches are skipped.

Therefore, condition order matters.

---

# 21. The Dangling `else` Problem

Without braces:

```java
if (conditionA)
    if (conditionB)
        doSomething();
    else
        doSomethingElse();
```

the `else` is associated with the nearest unmatched `if`.

This can be confusing.

Prefer braces:

```java
if (conditionA) {
    if (conditionB) {
        doSomething();
    } else {
        doSomethingElse();
    }
}
```

Braces make control flow explicit and reduce maintenance mistakes.

---

# 22. Conditional Operator `?:`

Java provides the conditional operator, often called the **ternary operator**.

Syntax:

```java
condition ? valueIfTrue : valueIfFalse
```

Example:

```java
int age = 27;

String category =
        age >= 18 ? "Adult" : "Minor";
```

This can replace a simple value-selection `if-else`.

---

## When to Avoid Ternary Expressions

Simple:

```java
String status =
        active ? "Active" : "Inactive";
```

is readable.

Deeply nested ternary expressions such as:

```java
String result =
        a ? x : b ? y : c ? z : w;
```

can become difficult to understand.

Use `if-else` when the logic becomes complex.

---

# 23. Traditional `switch`

A `switch` can select behaviour based on a value.

Example:

```java
int day = 2;

switch (day) {
    case 1:
        System.out.println("Monday");
        break;

    case 2:
        System.out.println("Tuesday");
        break;

    default:
        System.out.println("Unknown");
}
```

---

# 24. `break` in Traditional `switch`

Without `break`, execution may continue into subsequent case labels.

Example:

```java
int value = 1;

switch (value) {
    case 1:
        System.out.println("One");

    case 2:
        System.out.println("Two");
}
```

Output:

```text
One
Two
```

This behaviour is called:

**fall-through**

Sometimes fall-through is intentional, but accidental fall-through is a common source of bugs.

---

# 25. Multiple Case Labels

Traditional syntax can intentionally group cases:

```java
switch (day) {
    case 1:
    case 7:
        System.out.println("Weekend");
        break;

    default:
        System.out.println("Weekday");
}
```

Modern switch syntax can express this more clearly:

```java
switch (day) {
    case 1, 7 -> System.out.println("Weekend");
    default -> System.out.println("Weekday");
}
```

---

# 26. Modern `switch` Expressions

Modern Java supports `switch` expressions.

Example:

```java
String dayType = switch (day) {
    case 1, 7 -> "Weekend";
    case 2, 3, 4, 5, 6 -> "Weekday";
    default -> "Invalid";
};
```

Unlike a traditional `switch` statement, this `switch` produces a value.

---

## 26.1 Arrow Syntax

Arrow labels:

```java
case 1 -> ...
```

do not use traditional fall-through semantics.

This reduces the need for repetitive `break` statements.

---

## 26.2 `yield`

When a switch-expression case needs a block, `yield` can provide the resulting value.

```java
String result = switch (statusCode) {
    case 200 -> "OK";

    case 404 -> {
        System.out.println("Resource not found");
        yield "Not Found";
    }

    default -> "Unknown";
};
```

`yield` supplies the value of that switch-expression branch.

---

# 27. When to Use `if` vs `switch`

Use `if` when logic is naturally expressed as boolean conditions or ranges.

Example:

```java
if (age < 18) {
    // ...
} else if (age < 65) {
    // ...
}
```

Use `switch` when selecting behaviour or values based on discrete alternatives.

Example:

```java
switch (role) {
    case "ADMIN" -> ...
    case "USER" -> ...
    default -> ...
}
```

The goal is readability, not forcing every conditional into one construct.

---

# 28. `while` Loop

A `while` loop checks its condition before each iteration.

```java
int count = 0;

while (count < 5) {
    System.out.println(count);
    count++;
}
```

A `while` loop may execute zero times.

---

# 29. `do-while` Loop

A `do-while` loop executes its body before checking the condition.

```java
int count = 0;

do {
    System.out.println(count);
    count++;
} while (count < 5);
```

Therefore, a `do-while` loop executes at least once.

---

# 30. `for` Loop

A traditional `for` loop commonly contains:

```text
initialization
condition
update
```

Example:

```java
for (int i = 0; i < 5; i++) {
    System.out.println(i);
}
```

Conceptually:

```text
initialization
      ↓
   condition ──false──> exit
      │
     true
      ↓
     body
      ↓
    update
      │
      └──────────────> condition
```

---

# 31. Enhanced `for` Loop

The enhanced `for` loop can iterate through arrays and iterable collections.

Example:

```java
String[] languages = {
        "Java",
        "Python",
        "JavaScript"
};

for (String language : languages) {
    System.out.println(language);
}
```

This is often called a:

```text
for-each loop
```

---

# 32. Traditional `for` vs Enhanced `for`

Use traditional `for` when you need explicit index control:

```java
for (int i = 0; i < values.length; i++) {
    System.out.println(i + ": " + values[i]);
}
```

Use enhanced `for` when you simply need each element:

```java
for (int value : values) {
    System.out.println(value);
}
```

The enhanced loop is often simpler when the index itself is unnecessary.

---

# 33. `break`

`break` exits the nearest enclosing loop or switch construct that it applies to.

Example:

```java
for (int i = 0; i < 10; i++) {

    if (i == 5) {
        break;
    }

    System.out.println(i);
}
```

Output:

```text
0
1
2
3
4
```

---

# 34. `continue`

`continue` skips the remainder of the current loop iteration and proceeds with the next iteration according to the loop's control flow.

Example:

```java
for (int i = 0; i < 5; i++) {

    if (i == 2) {
        continue;
    }

    System.out.println(i);
}
```

Output:

```text
0
1
3
4
```

---

# 35. `break` vs `continue`

```text
break
  ↓
exit the loop


continue
  ↓
skip the rest of this iteration
  ↓
continue looping
```

---

# 36. Nested Loops

Loops can be nested.

```java
for (int row = 0; row < 3; row++) {

    for (int column = 0; column < 3; column++) {
        System.out.println(
                row + ", " + column
        );
    }
}
```

A normal `break` inside the inner loop exits only that inner loop.

---

# 37. Labeled `break` and `continue`

Java supports labeled statements.

Example:

```java
outer:
for (int row = 0; row < 3; row++) {

    for (int column = 0; column < 3; column++) {

        if (row == 1 && column == 1) {
            break outer;
        }

        System.out.println(
                row + ", " + column
        );
    }
}
```

`break outer` exits the labeled outer loop.

Labeled control flow exists, but should generally be used carefully because excessive use can make logic harder to follow.

---

# 38. Infinite Loops

Examples:

```java
while (true) {
    // ...
}
```

and:

```java
for (;;) {
    // ...
}
```

Both can represent intentional infinite loops.

An exit mechanism such as `break`, an exception, a return, or external termination may eventually stop execution depending on the application.

---

# 39. Common Control-Flow Mistakes

## Mistake 1 — Assignment instead of comparison

For booleans, this can compile:

```java
boolean active = false;

if (active = true) {
    System.out.println("Active");
}
```

This assigns `true` to `active`.

It does not compare the previous value.

Prefer:

```java
if (active) {
    // ...
}
```

---

## Mistake 2 — Incorrect semicolon

```java
if (age >= 18);
{
    System.out.println("Adult");
}
```

The semicolon terminates the `if` statement.

The following block is separate and executes regardless of the condition.

---

## Mistake 3 — Missing `break` in traditional `switch`

This can cause unintended fall-through.

---

## Mistake 4 — Wrong condition ordering

```java
if (score >= 50) {
    System.out.println("Pass");
} else if (score >= 85) {
    System.out.println("High Distinction");
}
```

A score of `90` matches the first branch, so the second branch is never reached.

---

## Mistake 5 — Infinite loop

```java
int i = 0;

while (i < 10) {
    System.out.println(i);
}
```

`i` never changes.

---

## Mistake 6 — Off-by-one error

```java
for (int i = 0; i <= array.length; i++) {
    System.out.println(array[i]);
}
```

The final iteration attempts:

```java
array[array.length]
```

which is outside the valid index range.

Usually:

```java
i < array.length
```

is required.

---

## Mistake 7 — Confusing `&&` with `&`

```java
user != null & user.isActive()
```

evaluates both sides and can still call `user.isActive()` when `user` is `null`.

For null guarding:

```java
user != null && user.isActive()
```

is normally intended.

---

# 40. Bitwise Operators — Basic Awareness

Java also provides bitwise operators for integral types:

```text
&
|
^
~
```

and shift operators:

```text
<<
>>
>>>
```

Example:

```java
int a = 5;  // 0101
int b = 3;  // 0011

System.out.println(a & b); // 1
System.out.println(a | b); // 7
System.out.println(a ^ b); // 6
```

Detailed bit manipulation is better studied alongside DSA and low-level problems.

For Java Core Day 3, understand that:

- `&` and `|` can be bitwise operators for integral types;
- `&` and `|` can also operate on booleans without short-circuiting;
- `&&` and `||` are short-circuit boolean operators.

---

# 41. Control-Flow Mental Model

```text
Control Flow
│
├── Selection
│   ├── if
│   ├── else if
│   ├── else
│   ├── ?:
│   └── switch
│
├── Iteration
│   ├── for
│   ├── enhanced for
│   ├── while
│   └── do-while
│
└── Branching
    ├── break
    └── continue
```

And:

```text
Boolean expression
       ↓
   true / false
       ↓
Control-flow decision
```

---

# 42. Day 3 Summary

I should remember:

1. Java provides arithmetic, relational, logical, assignment, unary, bitwise, shift, and conditional operators.
2. Integer division discards the fractional part.
3. `%` returns the remainder.
4. `++x` increments before producing the expression value.
5. `x++` produces the old value before the increment takes effect.
6. `==` compares primitive values but reference identity for references.
7. `&&` and `||` use short-circuit evaluation.
8. `&` and `|` do not short-circuit when used with booleans.
9. Operator precedence affects expression evaluation.
10. Parentheses can improve clarity.
11. `if` conditions must evaluate to boolean.
12. `else-if` condition ordering matters.
13. Ternary expressions are useful for simple value selection.
14. Traditional `switch` can fall through.
15. Modern switch expressions can return values.
16. Arrow-style switch cases avoid traditional fall-through.
17. `while` may execute zero times.
18. `do-while` executes at least once.
19. Traditional `for` is useful when index/control is required.
20. Enhanced `for` is useful when simply iterating through elements.
21. `break` exits a loop.
22. `continue` skips the rest of the current iteration.
23. Off-by-one errors are common in loops.
24. Readability is more important than writing clever operator expressions.