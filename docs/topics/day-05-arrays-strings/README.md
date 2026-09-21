# Day 05 — Arrays & Strings

## Learning Objectives

By the end of this topic, I should be able to:

- explain what an array is in Java;
- declare, create, initialise, access, and modify arrays;
- understand array indexing and boundaries;
- explain default values in newly created arrays;
- distinguish `array.length` from `String.length()`;
- iterate through arrays using traditional and enhanced `for` loops;
- understand that arrays are reference types;
- explain array assignment and aliasing;
- understand what happens when arrays are passed to methods;
- copy arrays correctly;
- work with multidimensional and jagged arrays;
- explain what a `String` is in Java;
- explain String immutability;
- understand the String Pool at an interview level;
- distinguish `==` from `equals()` for Strings;
- understand common String methods;
- explain why repeated String concatenation can be inefficient;
- use `StringBuilder` for mutable string construction;
- distinguish `String`, `StringBuilder`, and `StringBuffer` at a high level;
- answer common interview questions about arrays and Strings.

---

# 1. Arrays in Java

An array is an object that stores a fixed number of values of a single component type.

Example:

```java
int[] numbers = {10, 20, 30};
```

Conceptually:

```text
numbers
   │
   ▼
┌────┬────┬────┐
│ 10 │ 20 │ 30 │
└────┴────┴────┘
  0    1    2
```

Important characteristics:

- arrays have a fixed length after creation;
- elements have the same declared component type;
- indexes start at `0`;
- arrays are reference types;
- arrays are objects in Java.

---

# 2. Declaring an Array

Preferred Java style:

```java
int[] numbers;
String[] names;
double[] prices;
```

Java also permits:

```java
int numbers[];
```

but:

```java
int[] numbers;
```

is generally preferred because the type is visually clearer.

At this point:

```java
int[] numbers;
```

only declares a variable.

It does not create an array object.

---

# 3. Creating an Array

Use `new`:

```java
int[] numbers = new int[5];
```

This creates an array with five elements.

Valid indexes:

```text
0
1
2
3
4
```

The length is:

```java
numbers.length
```

which returns:

```text
5
```

---

# 4. Array Initialisation

An array can be initialised directly:

```java
int[] numbers = {
    10,
    20,
    30
};
```

Java determines the length from the number of elements.

Equivalent conceptual result:

```text
index:   0   1   2
value:  10  20  30
```

---

# 5. Accessing Array Elements

Use an index:

```java
int[] numbers = {10, 20, 30};

System.out.println(numbers[0]);
System.out.println(numbers[1]);
System.out.println(numbers[2]);
```

Output:

```text
10
20
30
```

---

# 6. Modifying Array Elements

Arrays are mutable.

```java
int[] numbers = {10, 20, 30};

numbers[1] = 100;
```

Now:

```text
[10, 100, 30]
```

The array object remains the same object; one of its elements has changed.

---

# 7. Array Indexing

Java arrays use zero-based indexing.

For an array of length `n`:

```text
first valid index = 0
last valid index  = n - 1
```

Example:

```java
int[] numbers = new int[5];
```

Valid:

```text
numbers[0]
numbers[1]
numbers[2]
numbers[3]
numbers[4]
```

Invalid:

```text
numbers[5]
```

---

# 8. ArrayIndexOutOfBoundsException

Accessing an invalid index causes:

```text
ArrayIndexOutOfBoundsException
```

Example:

```java
int[] numbers = {10, 20, 30};

System.out.println(numbers[3]);
```

The array length is `3`, so valid indexes are only:

```text
0
1
2
```

This error occurs at runtime.

---

# 9. Array Length

Arrays expose a field:

```java
array.length
```

Example:

```java
int[] numbers = {10, 20, 30};

System.out.println(numbers.length);
```

Output:

```text
3
```

Important:

```java
array.length
```

is not:

```java
array.length()
```

---

# 10. Default Array Values

When an array is created with `new`, its elements receive default values.

Example:

```java
int[] numbers = new int[3];
```

contains:

```text
[0, 0, 0]
```

Common defaults:

| Component type | Default value |
|---|---|
| integer numeric types | `0` |
| floating-point types | `0.0` |
| `char` | `'\u0000'` |
| `boolean` | `false` |
| reference types | `null` |

Example:

```java
String[] names = new String[3];
```

contains three `null` references initially.

This differs from uninitialised local variables, which cannot be read before definite assignment.

---

# 11. Iterating Through Arrays

## Traditional `for`

```java
int[] numbers = {10, 20, 30};

for (int i = 0; i < numbers.length; i++) {
    System.out.println(numbers[i]);
}
```

Use this when the index matters.

---

## Enhanced `for`

```java
for (int number : numbers) {
    System.out.println(number);
}
```

Use this when I simply need each element and do not need explicit index control.

---

# 12. Arrays Are Reference Types

Consider:

```java
int[] first = {10, 20, 30};

int[] second = first;
```

This does not create a second array.

Conceptually:

```text
first ──────┐
            │
            ▼
       [10, 20, 30]
            ▲
            │
second ─────┘
```

Both variables refer to the same array object.

Therefore:

```java
second[0] = 999;
```

also affects what is observed through:

```java
first[0]
```

---

# 13. Array Assignment Does Not Copy Elements

This:

```java
int[] first = {1, 2, 3};

int[] second = first;
```

copies the reference value.

It does not copy the array elements into a new array.

After:

```java
second[0] = 100;
```

both variables observe:

```text
[100, 2, 3]
```

This follows the same reference-value model from Day 4.

---

# 14. Passing Arrays to Methods

Arrays are reference types.

Consider:

```java
static void modify(int[] values) {
    values[0] = 100;
}
```

Caller:

```java
int[] numbers = {1, 2, 3};

modify(numbers);

System.out.println(numbers[0]);
```

Output:

```text
100
```

This does NOT mean Java passes arrays by reference.

Java is still pass-by-value.

The array reference value is copied into the method parameter.

Both references initially refer to the same array object.

---

# 15. Reassigning an Array Parameter

Consider:

```java
static void replace(int[] values) {
    values = new int[] {100, 200};
}
```

Caller:

```java
int[] numbers = {1, 2, 3};

replace(numbers);
```

The caller's variable still refers to:

```text
[1, 2, 3]
```

because only the local parameter was reassigned.

This is exactly the same principle as Day 4 reference parameter passing.

---

# 16. Copying Arrays

If a separate array is required, create an actual copy.

One option:

```java
int[] copy = original.clone();
```

Another:

```java
int[] copy =
        Arrays.copyOf(original, original.length);
```

Example:

```java
int[] original = {1, 2, 3};

int[] copy =
        Arrays.copyOf(original, original.length);

copy[0] = 100;
```

Now the top-level arrays are separate:

```text
original → [1, 2, 3]

copy     → [100, 2, 3]
```

---

# 17. Shallow Copy

For arrays containing references, operations such as:

```java
clone()
```

and:

```java
Arrays.copyOf(...)
```

create a new array object but copy the element values.

If those element values are references, the referenced objects are not automatically deep-copied.

Example:

```java
StringBuilder[] first = {
    new StringBuilder("Java")
};

StringBuilder[] second = first.clone();

second[0].append(" Core");
```

The arrays are different:

```text
first != second
```

but both first elements refer to the same `StringBuilder`.

Conceptually:

```text
first  ──> [ reference ] ──┐
                           ▼
                    StringBuilder
                      "Java Core"
                           ▲
second ──> [ reference ] ──┘
```

This is called a **shallow copy**.

Deep copying requires copying the referenced mutable objects as well.

---

# 18. Useful `Arrays` Utility Methods

Java provides:

```java
java.util.Arrays
```

Useful methods include:

```java
Arrays.toString(array);
Arrays.sort(array);
Arrays.copyOf(array, length);
Arrays.equals(first, second);
Arrays.fill(array, value);
```

Example:

```java
int[] numbers = {30, 10, 20};

Arrays.sort(numbers);

System.out.println(
    Arrays.toString(numbers)
);
```

Output:

```text
[10, 20, 30]
```

---

# 19. Comparing Arrays

For arrays:

```java
first == second
```

checks reference identity.

It does not compare array contents.

Example:

```java
int[] first = {1, 2, 3};
int[] second = {1, 2, 3};

System.out.println(first == second);
```

Output:

```text
false
```

To compare one-dimensional array contents:

```java
Arrays.equals(first, second);
```

which returns:

```text
true
```

For nested arrays, utilities such as:

```java
Arrays.deepEquals(...)
```

may be appropriate.

---

# 20. Multidimensional Arrays

Java supports arrays whose elements are themselves arrays.

Example:

```java
int[][] matrix = {
    {1, 2, 3},
    {4, 5, 6}
};
```

Conceptually:

```text
matrix
  │
  ├──> [1, 2, 3]
  │
  └──> [4, 5, 6]
```

Access:

```java
matrix[0][1]
```

produces:

```text
2
```

---

# 21. Java Multidimensional Arrays Are Arrays of Arrays

A Java two-dimensional array is not required to be rectangular.

Example:

```java
int[][] values = new int[3][];

values[0] = new int[2];
values[1] = new int[5];
values[2] = new int[1];
```

This is valid.

Such structures are often called:

```text
jagged arrays
```

Conceptually:

```text
values
  │
  ├──> [0, 0]
  ├──> [0, 0, 0, 0, 0]
  └──> [0]
```

---

# 22. What Is a String?

`String` is a class in:

```text
java.lang
```

Therefore:

```java
String text = "Java";
```

declares a reference variable.

`String` is NOT a primitive type.

---

# 23. String Literals

A String literal uses double quotes:

```java
String language = "Java";
```

Compare:

```java
char letter = 'J';
String text = "J";
```

`char` is a primitive.

`String` is a reference type.

---

# 24. Strings Are Immutable

One of the most important properties of `String` is:

> **String objects are immutable.**

Once a String object has been created, its contents cannot be changed.

Example:

```java
String text = "Java";

text.concat(" Core");

System.out.println(text);
```

Output:

```text
Java
```

Why?

`concat()` does not modify the original String.

It produces a String result.

To keep it:

```java
text = text.concat(" Core");
```

Now:

```text
Java Core
```

---

# 25. Immutability vs Variable Reassignment

Consider:

```java
String text = "Java";

text = "Python";
```

This does not mutate `"Java"`.

Instead:

```text
Before:

text ─────> "Java"


After:

text ─────> "Python"
```

The variable was reassigned to another String reference.

The original String object itself was not changed.

This distinction is essential.

---

# 26. Why Is String Immutability Useful?

String immutability provides several useful properties.

At a high level:

- String values are safer to share;
- String Pool reuse is practical;
- String objects are naturally thread-safe with respect to their own state;
- hash values can be reused efficiently after computation;
- Strings are suitable for many security-sensitive values because their contents cannot be modified through another reference.

Do not interpret immutability as meaning that a String reference variable cannot be reassigned.

---

# 27. The String Pool

Java maintains a special pool of String literals.

Consider:

```java
String first = "Java";
String second = "Java";
```

The JVM can reuse the same pooled String object.

Conceptually:

```text
first ──────┐
            ▼
          "Java"
            ▲
second ─────┘
```

Therefore:

```java
first == second
```

is typically:

```text
true
```

for these identical literals because they refer to the same interned literal object.

---

# 28. `new String(...)`

Consider:

```java
String first = "Java";

String second =
        new String("Java");
```

`second` refers to a newly created String object rather than simply using the pooled literal object as its resulting reference.

Therefore:

```java
first == second
```

is:

```text
false
```

while:

```java
first.equals(second)
```

is:

```text
true
```

because their textual contents are equal.

---

# 29. Never Use `==` for General String Content Comparison

Avoid:

```java
if (input == "Java") {
}
```

This checks reference identity, not general String content equality.

Use:

```java
if (input.equals("Java")) {
}
```

or, when `input` might be `null`:

```java
if ("Java".equals(input)) {
}
```

Another option is:

```java
Objects.equals(first, second);
```

which is null-safe.

---

# 30. `equals()` vs `equalsIgnoreCase()`

Content equality:

```java
"Java".equals("Java")
```

returns:

```text
true
```

Case-sensitive:

```java
"Java".equals("java")
```

returns:

```text
false
```

Case-insensitive comparison:

```java
"Java".equalsIgnoreCase("java")
```

returns:

```text
true
```

Use case-insensitive comparison only when the application's semantics actually require it.

---

# 31. Common String Methods

## `length()`

```java
String text = "Java";

text.length();
```

returns:

```text
4
```

---

## `charAt()`

```java
text.charAt(0);
```

returns:

```text
'J'
```

Invalid indexes throw:

```text
StringIndexOutOfBoundsException
```

---

## `substring()`

```java
String text = "Java Core";

String result = text.substring(5);
```

Result:

```text
Core
```

Another form:

```java
text.substring(0, 4);
```

Result:

```text
Java
```

The beginning index is inclusive.

The ending index is exclusive.

---

## `contains()`

```java
"Java Core".contains("Core")
```

returns:

```text
true
```

---

## `startsWith()` / `endsWith()`

```java
"Java Core".startsWith("Java");
"Java Core".endsWith("Core");
```

---

## `indexOf()`

```java
"Java Core".indexOf("Core");
```

returns:

```text
5
```

If no match exists, `indexOf()` returns:

```text
-1
```

---

## `toUpperCase()` / `toLowerCase()`

```java
String upper =
        "Java".toUpperCase();
```

These methods return Strings rather than mutating the original String.

---

## `trim()`

```java
"  Java  ".trim()
```

removes leading and trailing characters up to U+0020 according to `trim()` semantics.

Modern Java also provides:

```java
strip()
```

which is Unicode-aware for whitespace.

---

## `isEmpty()`

```java
"".isEmpty()
```

returns:

```text
true
```

---

## `isBlank()`

```java
"   ".isBlank()
```

returns:

```text
true
```

`isBlank()` considers an empty String or one consisting only of whitespace characters.

---

# 32. `length` vs `length()`

Classic interview trap:

For arrays:

```java
array.length
```

For Strings:

```java
string.length()
```

Why?

`length` is an array property exposed by the language.

`length()` is a method of the `String` class.

Remember:

```text
Array
→ length

String
→ length()

Collection
→ size()
```

Collections will be studied later.

---

# 33. String Concatenation

Strings can be concatenated using:

```java
+
```

Example:

```java
String fullName =
        firstName + " " + lastName;
```

For a small number of simple expressions, this is readable and normal Java.

---

# 34. String Concatenation and Immutability

Because Strings are immutable, repeated construction such as:

```java
String result = "";

for (int i = 0; i < 10_000; i++) {
    result += i;
}
```

can require repeated creation of new String results and copying of character data.

This can be inefficient for repeated concatenation.

Modern Java compilers and runtimes can optimise String concatenation in various contexts, so avoid oversimplified claims such as:

> Every `+` always creates exactly one new `StringBuilder`.

The practical rule is:

> For repeated incremental string construction, especially in loops, prefer a mutable builder.

---

# 35. StringBuilder

`StringBuilder` is mutable.

Example:

```java
StringBuilder builder =
        new StringBuilder();

builder.append("Java");
builder.append(" ");
builder.append("Core");

String result =
        builder.toString();
```

Result:

```text
Java Core
```

Unlike `String`:

```java
builder.append(...)
```

modifies the builder's internal character sequence.

---

# 36. Useful StringBuilder Methods

Common methods include:

```java
append(...)
insert(...)
delete(...)
deleteCharAt(...)
replace(...)
reverse()
setCharAt(...)
length()
toString()
```

Example:

```java
StringBuilder builder =
        new StringBuilder("Java");

builder.append(" Core");
builder.reverse();

System.out.println(builder);
```

---

# 37. String vs StringBuilder

## String

```text
immutable
```

Good for ordinary textual values that should not be modified in place.

## StringBuilder

```text
mutable
```

Good for repeated string construction or modification within one thread or local operation.

Mental model:

```text
String

"Java"
   ↓ operation
new String result


StringBuilder

"Java"
   ↓ append()
same builder
"Java Core"
```

---

# 38. StringBuilder vs StringBuffer

Both are mutable string-building classes.

At a high level:

```text
StringBuilder
→ mutable
→ not synchronised
→ normally preferred for ordinary single-threaded/local string building

StringBuffer
→ mutable
→ methods provide synchronisation
→ older thread-safe alternative for relevant use cases
```

Do not automatically use `StringBuffer` merely because multiple threads exist somewhere in the application.

Thread safety depends on how the object is shared and used.

Concurrency will be studied later.

---

# 39. StringBuilder `equals()`

A useful interview trap:

```java
StringBuilder first =
        new StringBuilder("Java");

StringBuilder second =
        new StringBuilder("Java");

System.out.println(first.equals(second));
```

The result is:

```text
false
```

`StringBuilder` does not override `Object.equals()` to provide content-based equality.

Therefore its inherited `equals()` behaves like identity comparison.

For textual comparison, one possible approach is:

```java
first.toString().equals(second.toString())
```

Do not generalise:

> `equals()` always compares content.

Its behaviour depends on the class's implementation.

This will be studied properly on Day 13.

---

# 40. Strings and `null`

A String reference can be:

```java
null
```

Example:

```java
String text = null;
```

Calling:

```java
text.length();
```

throws:

```text
NullPointerException
```

Safer logic may include:

```java
if (text != null && !text.isEmpty()) {
}
```

Short-circuit evaluation from Day 3 prevents `isEmpty()` from being called when `text` is `null`.

---

# 41. Empty vs Blank vs Null

These are different states:

```java
String first = null;
String second = "";
String third = "   ";
```

Conceptually:

```text
null
→ no String object referenced

""
→ String with length 0

"   "
→ String containing whitespace
```

For example:

```java
second.isEmpty(); // true
third.isEmpty();  // false
third.isBlank();  // true
```

---

# 42. Converting Between Strings and Arrays

String to `char[]`:

```java
char[] characters =
        text.toCharArray();
```

Array to String:

```java
char[] characters = {
    'J',
    'a',
    'v',
    'a'
};

String text =
        new String(characters);
```

Splitting text:

```java
String[] parts =
        "Java,Python,C++".split(",");
```

Joining Strings:

```java
String result =
        String.join(
            ", ",
            "Java",
            "Python",
            "C++"
        );
```

---

# 43. String to Primitive Parsing

A String containing a number is still a String.

```java
String text = "123";
```

To convert it to an integer:

```java
int number =
        Integer.parseInt(text);
```

For a double:

```java
double value =
        Double.parseDouble("19.99");
```

This is parsing, not casting.

Invalid numeric text can cause:

```text
NumberFormatException
```

Detailed exception handling comes later.

---

# 44. Primitive to String

Common approaches include:

```java
String.valueOf(123);
```

or:

```java
Integer.toString(123);
```

String concatenation also converts values in context:

```java
String text = "Value: " + 123;
```

---

# 45. Common Array Mistakes

## Mistake 1 — Using `length()`

Wrong:

```java
numbers.length()
```

Correct:

```java
numbers.length
```

---

## Mistake 2 — Off-by-one

Wrong:

```java
for (int i = 0; i <= numbers.length; i++) {
}
```

Usually:

```java
for (int i = 0; i < numbers.length; i++) {
}
```

---

## Mistake 3 — Assuming assignment copies the array

```java
second = first;
```

copies the reference value, not the array contents.

---

## Mistake 4 — Saying arrays are passed by reference

Arrays are reference types, but Java still passes their reference values by value.

---

## Mistake 5 — Confusing shallow and deep copies

Copying an array of object references does not automatically copy the referenced objects.

---

# 46. Common String Mistakes

## Mistake 1 — String is primitive

❌ Incorrect.

`String` is a class and therefore a reference type.

---

## Mistake 2 — Using `==` for String content

```java
first == second
```

checks reference identity.

Use:

```java
first.equals(second)
```

for String content equality.

---

## Mistake 3 — Thinking String methods mutate the String

```java
text.toUpperCase();
```

does not change `text`.

Capture the result:

```java
text = text.toUpperCase();
```

---

## Mistake 4 — Confusing immutability with `final`

String immutability concerns the object.

`final` on a variable concerns reassignment of that variable.

These are different concepts.

---

## Mistake 5 — Repeated `+=` in large loops

Repeated String construction can be inefficient.

Use `StringBuilder` when performing substantial incremental string construction.

---

## Mistake 6 — Assuming `equals()` always means content equality

`String.equals()` compares String content.

But classes decide how `equals()` behaves.

For example, `StringBuilder` inherits identity-based `Object.equals()`.

---

# 47. Mental Model — Arrays

```text
int[] first = {1, 2, 3};
int[] second = first;


first ──────┐
            ▼
         [1,2,3]
            ▲
second ─────┘
```

After:

```java
second[0] = 100;
```

both observe:

```text
[100,2,3]
```

To create a separate top-level array:

```java
int[] second = first.clone();
```

---

# 48. Mental Model — Strings

```java
String text = "Java";

text.concat(" Core");
```

Conceptually:

```text
text ─────> "Java"

             "Java Core"
                 ↑
        returned result
```

If the returned reference is ignored:

```text
text
 ↓
"Java"
```

remains unchanged.

With:

```java
text = text.concat(" Core");
```

the variable is reassigned:

```text
text
 ↓
"Java Core"
```

---

# 49. Mental Model — String Pool

```java
String a = "Java";
String b = "Java";
```

Conceptually:

```text
a ─────┐
       ▼
     "Java"
       ▲
b ─────┘
```

But:

```java
String c =
        new String("Java");
```

conceptually:

```text
a ─────> pooled "Java"
b ─────> pooled "Java"

c ─────> separate String object
```

Therefore:

```java
a == b       // true
a == c       // false
a.equals(c)  // true
```

Do not use `==` as a general String content test.

---

# 50. Day 5 Summary

I should remember:

1. Arrays are objects and reference types.
2. Arrays have fixed lengths after creation.
3. Array indexes begin at zero.
4. The last valid index is `length - 1`.
5. Invalid indexes can cause `ArrayIndexOutOfBoundsException`.
6. Array length uses `array.length`, not `length()`.
7. Newly created array elements receive default values.
8. Array assignment copies the reference value.
9. Passing an array to a method still uses pass-by-value.
10. Mutating a shared array can be visible through other references.
11. Reassigning an array parameter does not reassign the caller's variable.
12. `clone()` and `Arrays.copyOf()` can create separate top-level arrays.
13. Copying arrays of references is normally shallow.
14. Java multidimensional arrays are arrays of arrays.
15. Jagged arrays are valid.
16. `String` is a reference type, not a primitive.
17. Strings are immutable.
18. Reassigning a String variable is not String mutation.
19. String literals can be reused through the String Pool.
20. `==` checks reference identity for Strings.
21. `String.equals()` compares String content.
22. String length uses `length()`.
23. Common String methods return results rather than modifying the original String.
24. `StringBuilder` is mutable.
25. `StringBuilder` is useful for repeated string construction.
26. `StringBuffer` is a synchronised mutable string builder.
27. `null`, empty, and blank Strings are different states.
28. Parsing a String into a number is not casting.