# Day 03 — Operators & Control Flow: Interview Notes

## Purpose

This document contains interview questions related to:

- arithmetic operators;
- relational and logical operators;
- increment and decrement;
- short-circuit evaluation;
- operator precedence;
- conditional statements;
- switch statements and expressions;
- loops;
- `break` and `continue`;
- common Java control-flow traps.

The goal is to understand the behaviour of the code rather than memorise operator tables.

---

# 1. Arithmetic Operators

## Q1. What are the main arithmetic operators in Java?

### Short Answer

The main arithmetic operators are:

```text
+   addition
-   subtraction
*   multiplication
/   division
%   remainder
```

Example:

```java
int a = 10;
int b = 3;

System.out.println(a + b);
System.out.println(a - b);
System.out.println(a * b);
System.out.println(a / b);
System.out.println(a % b);
```

---

## Q2. What is the result of `10 / 3`?

### Short Answer

```text
3
```

because both operands are integers, so Java performs integer division.

The fractional part is discarded.

---

## Q3. What is the result here?

```java
double result = 10 / 4;
```

### Answer

```text
2.0
```

### Explanation

The expression:

```java
10 / 4
```

is evaluated first using integer division:

```text
2
```

The resulting integer is then widened to `double`:

```text
2.0
```

---

## Q4. How can we produce `2.5` instead?

### Short Answer

Make at least one operand floating-point:

```java
double result = 10.0 / 4;
```

or:

```java
double result = (double) 10 / 4;
```

---

## Q5. What does `%` do?

### Short Answer

`%` is the remainder operator.

For example:

```java
10 % 3
```

produces:

```text
1
```

A common use is testing whether an integer is even:

```java
number % 2 == 0
```

---

# 2. Increment and Decrement

## Q6. What is the difference between `++x` and `x++`?

### Short Answer

Both increment `x`.

However:

```java
++x
```

increments first and then produces the new value.

```java
x++
```

produces the old value and then increments `x`.

---

## Q7. What is the output?

```java
int x = 5;
int y = x++;

System.out.println(x);
System.out.println(y);
```

### Answer

```text
6
5
```

`y` receives the previous value of `x`, then `x` becomes `6`.

---

## Q8. What is the output?

```java
int x = 5;
int y = ++x;

System.out.println(x);
System.out.println(y);
```

### Answer

```text
6
6
```

`x` is incremented before its value is produced for assignment.

---

## Q9. Should expressions such as this be used?

```java
int result = x++ + ++x;
```

### Short Answer

Although Java defines evaluation rules for such expressions, they are difficult to read and easy to misunderstand.

Production code should normally favour simpler expressions with obvious side effects.

Interview knowledge should not become unnecessarily clever production code.

---

# 3. Comparison

## Q10. What do relational operators return?

### Short Answer

They produce boolean results.

Examples include:

```text
==
!=
>
<
>=
<=
```

---

## Q11. What does `==` compare for primitive values?

### Short Answer

For primitive values, `==` compares values after any applicable numeric promotion.

Example:

```java
int a = 10;
int b = 10;

System.out.println(a == b);
```

prints:

```text
true
```

---

## Q12. What does `==` compare for references?

### Short Answer

For reference values, `==` checks whether the references refer to the same object, or whether both are `null`.

It does not generally compare object content.

---

## Q13. What is the difference between `==` and `equals()`?

### Short Answer

For references, `==` checks reference identity.

`equals()` is a method that can be implemented by a class to define logical or content equality.

For example:

```java
String first = new String("Java");
String second = new String("Java");

System.out.println(first == second);
System.out.println(first.equals(second));
```

typically produces:

```text
false
true
```

### Important

The full `equals()` contract will be studied later with `Object`, `equals()`, and `hashCode()`.

---

# 4. Logical Operators

## Q14. What are the main logical operators?

### Short Answer

```text
&& → logical AND
|| → logical OR
!  → logical NOT
```

They operate on boolean expressions.

---

## Q15. What is short-circuit evaluation?

### Short Answer

Short-circuit evaluation means Java may skip evaluation of the right-hand side of `&&` or `||` when the final result is already known from the left-hand side.

---

## Q16. How does `&&` short-circuit?

### Short Answer

For:

```java
left && right
```

if `left` is `false`, `right` is not evaluated because the complete expression must already be `false`.

---

## Q17. How does `||` short-circuit?

### Short Answer

For:

```java
left || right
```

if `left` is `true`, `right` is not evaluated because the complete expression must already be `true`.

---

## Q18. Why is short-circuit evaluation useful?

### Short Answer

It can avoid unnecessary computation and can safely guard operations that should only occur when another condition is satisfied.

For example:

```java
user != null && user.isActive()
```

If `user` is `null`, the second expression is not evaluated.

---

## Q19. What is the difference between `&&` and `&` for boolean operands?

### Short Answer

`&&` uses short-circuit evaluation.

`&` evaluates both boolean operands.

For example:

```java
false && method()
```

does not call `method()`.

But:

```java
false & method()
```

does evaluate `method()`.

---

## Q20. What is the difference between `||` and `|` for boolean operands?

### Short Answer

`||` short-circuits when the left operand is `true`.

`|` evaluates both operands.

---

# 5. Operator Precedence

## Q21. What is the result?

```java
int result = 2 + 3 * 4;
```

### Answer

```text
14
```

Multiplication has higher precedence than addition.

---

## Q22. How can we make the result `20`?

### Short Answer

Use parentheses:

```java
int result = (2 + 3) * 4;
```

---

## Q23. Should we memorise the entire Java operator-precedence table?

### Short Answer

It is useful to understand common precedence rules, but readable code should use parentheses when grouping might otherwise be unclear.

Clarity is more important than demonstrating memorisation of every precedence level.

---

# 6. `if` Statements

## Q24. What type must an `if` condition produce in Java?

### Short Answer

A boolean.

For example:

```java
if (age >= 18) {
}
```

is valid.

This is not:

```java
if (1) {
}
```

Java does not implicitly convert integers to booleans.

---

## Q25. Does condition order matter in an `if-else-if` chain?

### Short Answer

Yes.

Conditions are evaluated from top to bottom, and once a matching branch is selected, later branches are skipped.

For example:

```java
if (score >= 50) {
    System.out.println("Pass");
} else if (score >= 85) {
    System.out.println("High Distinction");
}
```

A score of `90` prints:

```text
Pass
```

The more specific higher threshold should be checked first.

---

## Q26. What is the dangling `else` problem?

### Short Answer

Without braces, an `else` is associated with the nearest unmatched `if`.

This can make nested conditional logic difficult to understand.

Using braces makes the intended control flow explicit.

---

# 7. Assignment Trap

## Q27. What's wrong with this?

```java
boolean active = false;

if (active = true) {
    System.out.println("Active");
}
```

### Short Answer

`=` performs assignment rather than comparison.

The expression assigns `true` to `active`, and the assignment expression itself produces `true`, so the branch executes.

For a boolean variable, prefer:

```java
if (active) {
}
```

---

# 8. Ternary Operator

## Q28. What is the ternary operator?

### Short Answer

The conditional operator:

```text
?:
```

selects between two expressions based on a boolean condition.

Syntax:

```java
condition ? valueIfTrue : valueIfFalse
```

Example:

```java
String status =
        active ? "Active" : "Inactive";
```

---

## Q29. When should a ternary operator be avoided?

### Short Answer

It should generally be avoided when nesting or complex logic makes the expression harder to understand.

For complex branching, `if-else` is often clearer.

---

# 9. `switch`

## Q30. What is a `switch` used for?

### Short Answer

A `switch` selects behaviour or a value based on discrete alternatives.

It can often provide a clearer alternative to long equality-based `if-else-if` chains.

---

## Q31. What is fall-through in a traditional switch?

### Short Answer

In a traditional colon-style switch, execution can continue from one matching case into subsequent cases unless control flow exits, commonly using `break`.

Example:

```java
switch (value) {
    case 1:
        System.out.println("One");

    case 2:
        System.out.println("Two");
}
```

If `value` is `1`, both lines are printed.

---

## Q32. Why is accidental fall-through dangerous?

### Short Answer

Because code from unintended cases may execute.

This can create bugs that are difficult to notice if `break` was accidentally omitted.

---

## Q33. What is a modern switch expression?

### Short Answer

A switch expression can produce a value.

Example:

```java
String type = switch (day) {
    case 1, 7 -> "Weekend";
    case 2, 3, 4, 5, 6 -> "Weekday";
    default -> "Invalid";
};
```

---

## Q34. What advantage does arrow-style switch syntax provide?

### Short Answer

Arrow-style cases avoid traditional fall-through behaviour and often make switch logic more concise and explicit.

Example:

```java
case 1 -> "One";
```

does not require a traditional `break`.

---

## Q35. What does `yield` do in a switch expression?

### Short Answer

`yield` supplies the value produced by a block in a switch expression.

Example:

```java
String result = switch (code) {
    case 200 -> "OK";

    case 404 -> {
        logNotFound();
        yield "Not Found";
    }

    default -> "Unknown";
};
```

---

## Q36. When would you choose `if` instead of `switch`?

### Short Answer

`if` is often better for:

- ranges;
- compound boolean expressions;
- unrelated conditions.

For example:

```java
if (age >= 18 && hasLicence) {
}
```

A `switch` is often clearer when selecting among discrete alternatives.

---

# 10. Loops

## Q37. What are the main loop constructs in Java?

### Short Answer

Java provides:

```text
for
enhanced for
while
do-while
```

---

## Q38. What is the difference between `while` and `do-while`?

### Short Answer

A `while` loop checks the condition before executing the body.

Therefore, it may execute zero times.

A `do-while` executes the body before checking the condition.

Therefore, it executes at least once.

---

## Q39. When would you use a traditional `for` loop?

### Short Answer

A traditional `for` loop is useful when iteration has explicit initialization, condition, and update logic, especially when an index is required.

Example:

```java
for (int i = 0; i < array.length; i++) {
}
```

---

## Q40. When would you use an enhanced `for` loop?

### Short Answer

An enhanced `for` loop is useful when I simply need to process each element and do not need explicit index control.

Example:

```java
for (String name : names) {
    System.out.println(name);
}
```

---

# 11. `break` and `continue`

## Q41. What does `break` do?

### Short Answer

`break` exits the nearest applicable enclosing loop or switch.

Example:

```java
for (int i = 0; i < 10; i++) {
    if (i == 5) {
        break;
    }
}
```

---

## Q42. What does `continue` do?

### Short Answer

`continue` skips the remaining statements in the current loop iteration and proceeds with the loop's next iteration step.

---

## Q43. What is the difference between `break` and `continue`?

### Short Answer

```text
break
→ leave the loop

continue
→ skip the rest of the current iteration
→ keep looping
```

---

## Q44. If `break` appears inside a nested loop, which loop does it exit?

### Short Answer

An unlabeled `break` exits the nearest enclosing loop.

It does not automatically exit all nested loops.

---

## Q45. Can Java break out of an outer loop directly?

### Short Answer

Yes, Java supports labeled `break`.

Example:

```java
outer:
for (...) {
    for (...) {
        break outer;
    }
}
```

However, labels should be used carefully because they can make complex control flow harder to understand.

---

# 12. Loop Traps

## Q46. What is an off-by-one error?

### Short Answer

An off-by-one error occurs when a loop boundary is incorrect by one iteration.

For an array:

```java
for (int i = 0; i <= array.length; i++)
```

is usually wrong because the final index accessed would be:

```text
array.length
```

while the last valid index is:

```text
array.length - 1
```

---

## Q47. What's wrong with this loop?

```java
int i = 0;

while (i < 10) {
    System.out.println(i);
}
```

### Short Answer

`i` never changes.

Therefore, `i < 10` remains true and the loop continues indefinitely.

---

## Q48. Can a `for` loop be infinite?

### Short Answer

Yes.

For example:

```java
for (;;) {
}
```

has no termination condition and is an infinite loop unless control exits through another mechanism.

---

# 13. Bonus Interview Questions

## Q49. What is the output?

```java
int x = 5;

System.out.println(x++);
System.out.println(x);
```

### Answer

```text
5
6
```

The post-increment expression first produces the old value, then increments `x`.

---

## Q50. What is the output?

```java
int x = 5;

System.out.println(++x);
System.out.println(x);
```

### Answer

```text
6
6
```

---

## Q51. Will `check()` execute?

```java
boolean result = false && check();
```

### Answer

No.

The left operand is already `false`, so `&&` short-circuits.

---

## Q52. Will `check()` execute?

```java
boolean result = true || check();
```

### Answer

No.

The left operand is already `true`, so `||` short-circuits.

---

## Q53. Will `check()` execute?

```java
boolean result = false & check();
```

### Answer

Yes.

Boolean `&` does not short-circuit.

---

## Q54. Why can this throw a `NullPointerException`?

```java
if (user != null & user.isActive()) {
}
```

### Short Answer

Because `&` evaluates both operands.

Even when:

```java
user != null
```

is false, Java still evaluates:

```java
user.isActive()
```

Use short-circuit `&&` for this type of null guard:

```java
user != null && user.isActive()
```

---

## Q55. What happens here?

```java
if (false);
{
    System.out.println("Hello");
}
```

### Answer

`Hello` is printed.

The semicolon terminates the `if` statement.

The following block is independent of the condition.

---

## Q56. What is the difference between `return`, `break`, and `continue`?

### Short Answer

At a high level:

```text
return
→ exits the current method

break
→ exits the applicable loop or switch

continue
→ skips the remainder of the current loop iteration
```

Methods and `return` will be studied in more depth on Day 4.

---

## Q57. Can `switch` return a value?

### Short Answer

Modern Java switch expressions can produce values.

For example:

```java
String status = switch (code) {
    case 200 -> "OK";
    case 404 -> "Not Found";
    default -> "Unknown";
};
```

---

## Q58. Is `break` required with arrow-style switch cases?

### Short Answer

No.

Arrow-style cases do not use traditional fall-through semantics, so a normal `break` is not required to prevent execution from continuing into the next case.

---

# 14. Common Interview Traps

## Trap 1 — Integer division

```java
double value = 5 / 2;
```

> `value` becomes `2.5`.

❌ Incorrect.

`5 / 2` produces integer `2`, which is then widened to `2.0`.

---

## Trap 2 — Post-increment

```java
int x = 5;
int y = x++;
```

> Both become `6`.

❌ Incorrect.

```text
x = 6
y = 5
```

---

## Trap 3 — Reference equality

> `==` compares object content.

❌ Incorrect in general.

For references, `==` checks reference identity.

---

## Trap 4 — Short-circuit

> `&&` always evaluates both operands.

❌ Incorrect.

The right operand is skipped when the left operand is false.

---

## Trap 5 — `&`

> `&` and `&&` are identical for booleans.

❌ Incorrect.

`&&` short-circuits; boolean `&` evaluates both operands.

---

## Trap 6 — `if`

> Java accepts integers as conditions.

❌ Incorrect.

Java requires a boolean condition.

---

## Trap 7 — Traditional switch

> Only the matching case can execute.

❌ Not necessarily.

Traditional colon-style switch cases can fall through.

---

## Trap 8 — `do-while`

> A `do-while` might execute zero times.

❌ Incorrect.

Its body executes before the condition is checked.

---

## Trap 9 — `break`

> `break` exits every nested loop.

❌ Incorrect.

An unlabeled `break` exits the nearest applicable loop.

---

## Trap 10 — Enhanced `for`

> Enhanced `for` gives direct access to the element index.

❌ Incorrect.

Use a traditional indexed loop when explicit index access is required.

---

# 15. Rapid-Fire Revision

**What does `%` return?**

The remainder.

**`++x` vs `x++`?**

Pre-increment produces the new value; post-increment produces the old value before the increment takes effect.

**What does primitive `==` compare?**

Values.

**What does reference `==` compare?**

Reference identity.

**What does `&&` do?**

Logical AND with short-circuit evaluation.

**What does `||` do?**

Logical OR with short-circuit evaluation.

**Boolean `&` vs `&&`?**

`&` evaluates both operands; `&&` may skip the right operand.

**Can `if (1)` compile?**

No.

**Does `else-if` order matter?**

Yes.

**What does `?:` do?**

Selects between two expressions based on a boolean condition.

**What is switch fall-through?**

Execution continues into subsequent traditional switch cases.

**Can modern switch produce a value?**

Yes.

**What does `yield` do in a switch expression?**

Provides the value from a block-style case.

**`while` vs `do-while`?**

`while` may execute zero times; `do-while` executes at least once.

**When use enhanced `for`?**

When iterating through elements without needing explicit index control.

**What does `break` do?**

Exits the nearest applicable loop or switch.

**What does `continue` do?**

Skips the rest of the current loop iteration.

**What is an off-by-one error?**

A loop-boundary error where iteration is incorrect by one position.

---

# 16. Mini Interview Drills

Try these without looking at the answers.

## Drill 1

What is the output?

```java
int x = 10;

int a = x++;
int b = ++x;

System.out.println(x);
System.out.println(a);
System.out.println(b);
```

---

## Drill 2

Does `validate()` execute?

```java
boolean result =
        false && validate();
```

Why?

---

## Drill 3

What about:

```java
boolean result =
        false & validate();
```

---

## Drill 4

Explain why this is safer:

```java
user != null && user.isActive()
```

than:

```java
user != null & user.isActive()
```

---

## Drill 5

What is printed?

```java
int score = 90;

if (score >= 50) {
    System.out.println("Pass");
} else if (score >= 85) {
    System.out.println("High Distinction");
}
```

Why?

---

## Drill 6

What is the problem?

```java
for (int i = 0; i <= array.length; i++) {
    System.out.println(array[i]);
}
```

---

## Drill 7

What is the difference between:

```java
break;
```

and:

```java
continue;
```

inside a loop?

---

## Drill 8

Rewrite this using a switch expression:

```java
String type;

switch (day) {
    case 1:
    case 7:
        type = "Weekend";
        break;

    default:
        type = "Weekday";
}
```

---

# 17. Interview English Vocabulary

Useful phrases:

- arithmetic operator
- relational operator
- logical operator
- assignment operator
- unary operator
- remainder operator
- pre-increment
- post-increment
- short-circuit evaluation
- operator precedence
- boolean expression
- conditional branch
- control flow
- fall-through
- switch expression
- loop iteration
- termination condition
- infinite loop
- off-by-one error
- nested loop
- reference identity

Useful answer patterns:

> **The expression is evaluated before the assignment occurs.**

> **The right-hand operand is not evaluated because the result is already known.**

> **The important distinction is that `&&` short-circuits whereas `&` does not.**

> **Conditions are evaluated from top to bottom.**

> **Once this branch is selected, the remaining branches are skipped.**

> **The loop body may execute zero times because the condition is checked first.**

> **The loop body executes at least once because the condition is checked afterwards.**

> **An unlabeled `break` exits the nearest enclosing loop.**

> **Although this expression is legal, I would avoid it because it reduces readability.**

---

# 18. Final Self-Check

Before considering Day 3 complete, I should be able to explain without reading:

1. arithmetic operators;
2. integer division;
3. the remainder operator;
4. assignment and compound assignment;
5. pre-increment vs post-increment;
6. relational operators;
7. primitive `==` vs reference `==`;
8. logical AND, OR, and NOT;
9. short-circuit evaluation;
10. `&&` vs boolean `&`;
11. `||` vs boolean `|`;
12. operator precedence;
13. `if`, `else-if`, and `else`;
14. why condition ordering matters;
15. the ternary operator;
16. traditional switch fall-through;
17. modern switch expressions;
18. arrow-style switch cases;
19. `yield`;
20. `while` vs `do-while`;
21. traditional `for`;
22. enhanced `for`;
23. `break`;
24. `continue`;
25. nested loops;
26. labeled `break`;
27. infinite loops;
28. off-by-one errors;
29. common semicolon and assignment mistakes in conditions;
30. why readable control flow is preferable to clever expressions.

If I can explain these concepts and solve the mini drills without relying on the notes, Day 3 is complete.