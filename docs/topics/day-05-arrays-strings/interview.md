# Day 05 — Arrays & Strings: Interview Notes

## Purpose

This document contains interview questions related to:

- arrays;
- array indexing;
- array references;
- array copying;
- multidimensional arrays;
- Strings;
- String immutability;
- the String Pool;
- `==` vs `equals()`;
- common String methods;
- `StringBuilder`;
- `StringBuffer`;
- common Java array and String traps.

The most important mental models are:

> **Array assignment copies a reference value, not the array contents.**

and:

> **String objects are immutable. Reassigning a String variable is not the same as mutating a String object.**

---

# 1. Arrays

## Q1. What is an array in Java?

### Short Answer

An array is an object that stores a fixed number of values of a single component type.

Example:

```java
int[] numbers = {1, 2, 3};
```

Arrays are reference types.

---

## Q2. Are arrays primitive types?

### Short Answer

No.

Arrays are reference types and array instances are objects in Java, even when their elements are primitive values.

For example:

```java
int[]
```

is an array reference type.

---

## Q3. Can the length of an array change after creation?

### Short Answer

No.

An array has a fixed length after it is created.

If dynamically sized behaviour is required, a collection such as `ArrayList` may be more appropriate.

Collections will be studied later.

---

# 2. Array Indexing

## Q4. What is the first index of a Java array?

### Answer

```text
0
```

---

## Q5. What is the last valid index?

### Answer

For an array with length `n`:

```text
n - 1
```

---

## Q6. What happens if an invalid array index is accessed?

### Short Answer

Java throws:

```text
ArrayIndexOutOfBoundsException
```

at runtime.

---

## Q7. What is wrong with this loop?

```java
for (int i = 0; i <= values.length; i++) {
    System.out.println(values[i]);
}
```

### Answer

The condition should normally be:

```java
i < values.length
```

Using:

```java
i <= values.length
```

eventually attempts to access:

```java
values[values.length]
```

which is outside the valid index range.

---

# 3. Array Length

## Q8. How do you get the length of an array?

### Answer

```java
array.length
```

`length` is not a method for arrays.

---

## Q9. What is the difference between array length and String length?

### Answer

For arrays:

```java
array.length
```

For Strings:

```java
string.length()
```

---

# 4. Default Array Values

## Q10. What values are stored in a newly created `int[]`?

Example:

```java
int[] values = new int[3];
```

### Answer

```text
[0, 0, 0]
```

Array elements receive default values.

---

## Q11. What are the default values of reference elements?

### Answer

`null`.

Example:

```java
String[] names = new String[3];
```

initially contains three `null` reference values.

---

## Q12. How is this different from an uninitialised local variable?

### Short Answer

Array elements receive default values when the array is created.

A local variable cannot be read until the compiler can prove it has been definitely assigned.

---

# 5. Array References

## Q13. What happens here?

```java
int[] first = {1, 2, 3};
int[] second = first;

second[0] = 100;

System.out.println(first[0]);
```

### Answer

```text
100
```

### Explanation

`second = first` copies the reference value.

Both variables refer to the same array object.

---

## Q14. Does assigning one array variable to another copy the array?

### Short Answer

No.

It copies the reference value.

Both variables then refer to the same array object.

---

# 6. Arrays and Parameter Passing

## Q15. Are arrays passed by reference in Java?

### Short Answer

No.

Java is always pass-by-value.

For an array argument, Java copies the array reference value into the method parameter.

---

## Q16. Why can a method modify an array belonging to the caller?

### Short Answer

Because the copied reference value can refer to the same array object as the caller's reference.

Changing:

```java
values[0]
```

mutates that shared array object.

---

## Q17. Does reassigning an array parameter replace the caller's array?

### Short Answer

No.

Example:

```java
static void replace(int[] values) {
    values = new int[] {10, 20};
}
```

Only the local parameter is reassigned.

The caller's reference remains unchanged.

---

# 7. Copying Arrays

## Q18. How can you create a separate copy of an array?

### Short Answer

Examples include:

```java
original.clone();
```

and:

```java
Arrays.copyOf(
    original,
    original.length
);
```

---

## Q19. What is a shallow copy?

### Short Answer

A shallow copy creates a new containing object but copies its element values as they are.

For an array of references, the reference values are copied, so the new array may still refer to the same underlying element objects.

---

## Q20. Does `clone()` deep-copy an array of objects?

### Short Answer

No.

For an array of object references, array cloning creates a new array but copies the references.

The referenced objects are not automatically cloned.

---

# 8. Comparing Arrays

## Q21. What does `==` compare for arrays?

### Short Answer

Reference identity.

It checks whether both references refer to the same array object.

---

## Q22. How can you compare the contents of one-dimensional arrays?

### Short Answer

Use:

```java
Arrays.equals(first, second);
```

for compatible one-dimensional arrays.

For nested arrays, `Arrays.deepEquals()` may be appropriate.

---

# 9. Multidimensional Arrays

## Q23. What is a two-dimensional array in Java?

### Short Answer

It is an array whose elements are themselves arrays.

Example:

```java
int[][] matrix = {
    {1, 2},
    {3, 4}
};
```

---

## Q24. Must a Java 2D array be rectangular?

### Answer

No.

Java supports arrays of arrays with different inner lengths.

Example:

```java
int[][] values = {
    {1},
    {2, 3},
    {4, 5, 6}
};
```

This is often called a jagged array.

---

# 10. Strings

## Q25. Is `String` a primitive type?

### Answer

No.

`String` is a class in `java.lang` and therefore a reference type.

---

## Q26. What does it mean that Strings are immutable?

### Short Answer

Once a String object has been created, its character content cannot be changed.

Operations that appear to modify a String instead produce or return String results without modifying the original String object.

---

## Q27. What is printed?

```java
String text = "Java";

text.concat(" Core");

System.out.println(text);
```

### Answer

```text
Java
```

### Explanation

`String` is immutable.

`concat()` returns a String result but does not mutate the original String.

The returned reference was ignored.

---

## Q28. How would you keep the concatenated result?

### Answer

```java
text = text.concat(" Core");
```

Now `text` refers to the resulting `"Java Core"` String.

---

# 11. String Immutability

## Q29. If Strings are immutable, why is this legal?

```java
String text = "Java";

text = "Python";
```

### Short Answer

Immutability applies to the String object, not to whether the reference variable can be reassigned.

The variable `text` is changed to refer to a different String object.

The `"Java"` String itself is not modified.

---

## Q30. Is String immutability the same as declaring a variable `final`?

### Answer

No.

Immutability concerns whether an object's state can change.

`final` on a variable prevents that variable from being reassigned after assignment.

For example:

```java
final String text = "Java";
```

cannot be reassigned, while Strings themselves are immutable regardless of whether the variable is `final`.

---

# 12. Why Strings Are Immutable

## Q31. Why is String immutability useful?

### Short Answer

It provides useful properties such as:

- safe sharing;
- practical String Pool reuse;
- inherent safety from mutation of String state;
- stable value behaviour;
- useful properties for hashing and security-sensitive values.

The exact JVM optimisations are implementation details, but immutability is fundamental to String semantics.

---

# 13. String Pool

## Q32. What is the String Pool?

### Short Answer

The String Pool is a JVM-managed pool of interned Strings that allows equivalent String literals to reuse String objects.

Example:

```java
String first = "Java";
String second = "Java";
```

typically makes both references refer to the same pooled String object.

---

## Q33. What is printed?

```java
String first = "Java";
String second = "Java";

System.out.println(first == second);
```

### Answer

```text
true
```

The identical String literals refer to the same interned String object.

However, this should not be used as a general technique for String content comparison.

---

## Q34. What is printed?

```java
String first = "Java";

String second =
        new String("Java");

System.out.println(first == second);
System.out.println(first.equals(second));
```

### Answer

```text
false
true
```

`first` and `second` refer to different String objects.

Their textual contents are equal.

---

# 14. `==` vs `equals()`

## Q35. What is the difference between `==` and `equals()` for Strings?

### Short Answer

For String references:

```java
==
```

checks reference identity.

`String.equals()` compares the character content of the Strings.

For content comparison, normally use:

```java
equals()
```

---

## Q36. Why is this dangerous?

```java
if (input == "Java") {
}
```

### Short Answer

It compares reference identity.

It may appear to work with some interned literals and fail with equivalent Strings created differently.

Use:

```java
"Java".equals(input)
```

for content comparison.

---

## Q37. Why can `"Java".equals(input)` be useful?

### Short Answer

If `input` is `null`, calling:

```java
input.equals("Java")
```

would throw `NullPointerException`.

Calling:

```java
"Java".equals(input)
```

safely returns `false`.

---

# 15. String Methods

## Q38. Does `toUpperCase()` modify the original String?

### Answer

No.

Example:

```java
String text = "Java";

text.toUpperCase();

System.out.println(text);
```

still prints:

```text
Java
```

Capture the result:

```java
text = text.toUpperCase();
```

---

## Q39. What does `substring(0, 4)` mean?

### Short Answer

The start index is inclusive and the end index is exclusive.

For:

```java
"Java Core".substring(0, 4)
```

the result is:

```text
Java
```

---

## Q40. What does `indexOf()` return if no match exists?

### Answer

```text
-1
```

---

# 16. Null, Empty, and Blank Strings

## Q41. What is the difference between `null` and `""`?

### Short Answer

`null` means the reference currently refers to no String object.

`""` is an actual String object whose length is zero.

---

## Q42. What is the difference between `isEmpty()` and `isBlank()`?

### Short Answer

`isEmpty()` checks whether the String length is zero.

`isBlank()` returns true when the String is empty or consists only of whitespace characters.

Example:

```java
"   ".isEmpty(); // false
"   ".isBlank(); // true
```

---

# 17. String Concatenation

## Q43. Is using `+` with Strings always bad?

### Answer

No.

For small and simple concatenations, `+` is readable and appropriate.

The concern arises mainly with repeated incremental construction, especially inside loops.

---

## Q44. Why can repeated String concatenation in a loop be inefficient?

### Short Answer

Strings are immutable.

Repeatedly constructing larger Strings can require new String results and repeated copying of character data.

For substantial incremental construction, `StringBuilder` is generally more appropriate.

---

# 18. StringBuilder

## Q45. What is `StringBuilder`?

### Short Answer

`StringBuilder` is a mutable class used to construct and modify character sequences efficiently.

Example:

```java
StringBuilder builder =
        new StringBuilder();

builder.append("Java");
builder.append(" Core");
```

---

## Q46. Is StringBuilder mutable?

### Answer

Yes.

Methods such as:

```java
append()
insert()
delete()
setCharAt()
```

can modify the builder.

---

## Q47. When would you use StringBuilder instead of String?

### Short Answer

I would typically use `StringBuilder` when performing repeated incremental string construction or modification, especially inside loops.

For ordinary immutable textual values, `String` is usually appropriate.

---

# 19. StringBuilder vs StringBuffer

## Q48. What is the difference between `StringBuilder` and `StringBuffer`?

### Short Answer

Both are mutable character-sequence builders.

`StringBuilder` is not synchronised and is normally preferred for ordinary local or single-threaded construction.

`StringBuffer` provides synchronised methods and is an older thread-safe alternative for appropriate shared-use scenarios.

---

## Q49. Is StringBuffer always better in multithreaded applications?

### Answer

No.

Whether synchronisation is required depends on whether the particular mutable object is shared between threads and how it is used.

A local `StringBuilder` can still be completely appropriate inside a multithreaded application.

---

# 20. `equals()` Trap

## Q50. What is printed?

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second =
        new StringBuilder("Java");

System.out.println(first.equals(second));
```

### Answer

```text
false
```

### Explanation

`StringBuilder` does not override `Object.equals()` with String-like content equality.

Therefore two different builders are not considered equal merely because their current character sequences look the same.

---

## Q51. Does `equals()` always compare object content?

### Answer

No.

The behaviour of `equals()` depends on the implementation provided by the class.

`String` overrides it for content-based equality.

Other classes may behave differently.

The `equals()` contract will be studied properly later.

---

# 21. Parsing

## Q52. Can you cast a String directly to an `int`?

### Answer

No.

This is invalid:

```java
int value = (int) "123";
```

Use parsing:

```java
int value =
        Integer.parseInt("123");
```

Casting and parsing are different operations.

---

## Q53. What happens with this?

```java
Integer.parseInt("Java");
```

### Answer

It throws:

```text
NumberFormatException
```

because the text cannot be parsed as an integer.

---

# 22. Bonus Interview Questions

## Q54. Are arrays covariant in Java?

### Short Answer

Yes, reference-type arrays are covariant.

For example:

```java
String[] strings = {"Java"};

Object[] objects = strings;
```

This compiles because `String[]` is a subtype of `Object[]`.

However, this can lead to a runtime problem:

```java
objects[0] = Integer.valueOf(10);
```

The actual array object is still a `String[]`, so Java throws:

```text
ArrayStoreException
```

This is an important difference from Java generics, which are generally invariant.

Generics will be studied later.

---

## Q55. Why does Java check array stores at runtime?

### Short Answer

Because reference arrays are covariant.

A variable of type `Object[]` may actually refer to a more specific array such as `String[]`.

Java must preserve the actual array's component type at runtime.

---

## Q56. Can an array store primitives?

### Answer

Yes.

Examples:

```java
int[]
double[]
boolean[]
char[]
```

Arrays can also store references:

```java
String[]
Object[]
```

---

## Q57. Can an array contain both `String` and `Integer` values?

### Short Answer

It depends on the declared component type.

For example:

```java
Object[] values = {
    "Java",
    Integer.valueOf(10)
};
```

is valid because both are objects assignable to `Object`.

But:

```java
String[]
```

can only contain `String` references or `null`.

---

## Q58. Is a `String` the same as `char[]`?

### Answer

No.

They are different types.

A `String` is an immutable object representing text.

A `char[]` is a mutable array of UTF-16 code units.

Conversion is possible:

```java
char[] chars = text.toCharArray();

String text =
        new String(chars);
```

---

# 23. Common Interview Traps

## Trap 1

> Arrays are primitive types.

❌ Incorrect.

Arrays are reference types.

---

## Trap 2

> `second = first` copies an array.

❌ Incorrect.

It copies the reference value.

---

## Trap 3

> Arrays are passed by reference.

❌ Incorrect.

Java passes the array reference value by value.

---

## Trap 4

> `array.length()` gives array length.

❌ Incorrect.

Use:

```java
array.length
```

---

## Trap 5

> The last array index is `array.length`.

❌ Incorrect.

It is:

```java
array.length - 1
```

---

## Trap 6

> `String` is a primitive because it has special syntax.

❌ Incorrect.

`String` is a class.

---

## Trap 7

> `String` methods modify the original String.

❌ Incorrect.

Strings are immutable.

---

## Trap 8

> `==` compares String content.

❌ Incorrect.

It checks reference identity.

---

## Trap 9

> String Pool means `==` is safe for String comparison.

❌ Incorrect.

Always use the intended content comparison mechanism when content equality is required.

---

## Trap 10

> StringBuilder is immutable.

❌ Incorrect.

It is mutable.

---

## Trap 11

> `equals()` always means content equality.

❌ Incorrect.

Classes define their own equality semantics by overriding `equals()`.

---

## Trap 12

> Array cloning automatically deep-copies all contained objects.

❌ Incorrect.

Reference elements are copied as reference values.

---

# 24. Rapid-Fire Revision

**Are arrays objects?**

Yes.

**Are arrays reference types?**

Yes.

**Can array length change?**

No.

**First array index?**

`0`.

**Last index?**

`length - 1`.

**Array length syntax?**

`array.length`.

**String length syntax?**

`string.length()`.

**Default `int[]` element?**

`0`.

**Default reference-array element?**

`null`.

**Does array assignment copy elements?**

No, it copies the reference value.

**Are arrays passed by reference?**

No. Java is pass-by-value.

**What is a shallow copy?**

A new container with element values copied; referenced objects may remain shared.

**Is String primitive?**

No.

**Is String mutable?**

No.

**Does `concat()` modify a String?**

No.

**What does String `==` compare?**

Reference identity.

**What does String `equals()` compare?**

String content.

**What is the String Pool?**

A pool of interned Strings that allows reuse of equivalent String values, especially literals.

**StringBuilder mutable?**

Yes.

**When use StringBuilder?**

Repeated incremental string construction or modification.

**StringBuilder vs StringBuffer?**

StringBuffer provides synchronised methods; StringBuilder does not.

**`null` vs empty?**

`null` means no referenced String; empty is a String with length zero.

**Parsing vs casting?**

Different operations.

---

# 25. Mini Interview Drills

Try these without reading the answers.

## Drill 1

What is printed?

```java
int[] first = {1, 2, 3};
int[] second = first;

second[1] = 100;

System.out.println(first[1]);
```

Explain using reference semantics.

---

## Drill 2

What is printed?

```java
static void modify(int[] values) {
    values[0] = 999;
}

int[] numbers = {1, 2, 3};

modify(numbers);

System.out.println(numbers[0]);
```

Why does this not make Java pass-by-reference?

---

## Drill 3

What is printed?

```java
static void replace(int[] values) {
    values = new int[] {100};
}

int[] numbers = {1, 2, 3};

replace(numbers);

System.out.println(numbers[0]);
```

---

## Drill 4

What is printed?

```java
String first = "Java";
String second = "Java";

System.out.println(first == second);
System.out.println(first.equals(second));
```

Explain the String Pool.

---

## Drill 5

What changes if:

```java
String second =
        new String("Java");
```

is used instead?

---

## Drill 6

What is printed?

```java
String text = "Java";

text.toUpperCase();

System.out.println(text);
```

Why?

---

## Drill 7

What is printed?

```java
StringBuilder builder =
        new StringBuilder("Java");

builder.append(" Core");

System.out.println(builder);
```

How is this different from String?

---

## Drill 8

What is printed?

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second =
        new StringBuilder("Java");

System.out.println(first == second);
System.out.println(first.equals(second));
```

Why?

---

## Drill 9

Explain the difference:

```java
array.length
string.length()
```

---

## Drill 10

What happens?

```java
String[] strings = {"Java"};

Object[] objects = strings;

objects[0] = Integer.valueOf(10);
```

Explain why the assignment compiles but fails at runtime.

---

# 26. My Weak Points to Watch

During revision, pay particular attention to:

1. Arrays are reference types.
2. Array assignment does not copy array contents.
3. Arrays are still passed by value.
4. Array elements receive default values.
5. `array.length` has no parentheses.
6. Distinguish shallow copy from deep copy.
7. `String` is not a primitive.
8. String immutability applies to objects, not variable reassignment.
9. Do not use `==` for general String content comparison.
10. Do not rely on String Pool behaviour to justify `==`.
11. String methods normally return results rather than mutate the original String.
12. `StringBuilder` is mutable.
13. `StringBuilder.equals()` is not String-style content equality.
14. Distinguish `null`, empty, and blank.
15. Parsing is not casting.
16. Understand array covariance only at interview level for now.

---

# 27. Interview English Vocabulary

Useful terms:

- array declaration
- array initialisation
- zero-based indexing
- fixed length
- array element
- component type
- index boundary
- out-of-bounds access
- reference type
- reference assignment
- shallow copy
- deep copy
- multidimensional array
- jagged array
- immutable
- mutable
- String literal
- String Pool
- interned String
- reference identity
- content equality
- concatenation
- incremental construction
- character sequence
- parsing
- array covariance

Useful answer patterns:

> **Arrays are objects and therefore reference types in Java.**

> **The assignment copies the reference value rather than copying the array itself.**

> **Java is still pass-by-value; the value being copied is the array reference.**

> **The two variables therefore refer to the same array object.**

> **String is immutable, so this operation does not modify the existing String object.**

> **The returned String must be captured if I want to keep the result.**

> **`==` checks reference identity, whereas `String.equals()` compares String content.**

> **I would not rely on String interning when performing content comparison.**

> **For repeated incremental string construction, I would normally use `StringBuilder`.**

> **This is a shallow copy because the referenced element objects are still shared.**

---

# 28. The Two Diagrams I Must Remember

## Array Reference

```java
int[] first = {1, 2, 3};
int[] second = first;
```

```text
first ──────┐
            ▼
         [1,2,3]
            ▲
second ─────┘
```

Therefore:

```java
second[0] = 100;
```

means both references observe:

```text
[100,2,3]
```

---

## String Immutability

```java
String text = "Java";

text.concat(" Core");
```

```text
text ────────> "Java"

                "Java Core"
                    ↑
              returned result
              but not captured
```

Therefore:

```text
text == "Java" content-wise
```

remains true.

To keep the result:

```java
text = text.concat(" Core");
```

---

# 29. Final Self-Check

Before considering Day 5 complete, I should be able to explain without reading:

1. what an array is;
2. why arrays are reference types;
3. fixed array length;
4. zero-based indexing;
5. `ArrayIndexOutOfBoundsException`;
6. default array element values;
7. `array.length`;
8. traditional vs enhanced `for`;
9. array reference assignment;
10. array parameter passing;
11. array mutation vs parameter reassignment;
12. array copying;
13. shallow vs deep copying;
14. `Arrays.equals()`;
15. multidimensional arrays;
16. jagged arrays;
17. what `String` is;
18. String immutability;
19. object immutability vs reference reassignment;
20. the String Pool;
21. `new String(...)`;
22. String `==` vs `equals()`;
23. common String methods;
24. `length` vs `length()`;
25. `null` vs empty vs blank;
26. repeated String concatenation;
27. StringBuilder;
28. StringBuilder vs StringBuffer;
29. StringBuilder equality behaviour;
30. parsing vs casting;
31. basic array covariance.

Most importantly, I should be able to explain:

> **Why does modifying an array through another reference affect the original array?**

and:

> **Why does `String text = "Java"; text.concat(" Core");` leave `text` unchanged?**

without memorising the answers.