# Week 1 - Day 2: Java Fundamentals

## 1. Java Syntax

Java is an object-oriented, platform-independent programming language.

**Basic Java Program:**

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

**Important points:**

- Java is case-sensitive.
- Every statement generally ends with a semicolon (`;`).
- Code is written inside classes.
- The `main()` method is the entry point of a Java application.
- Curly braces `{}` define blocks of code.
- Comments:
  - Single-line: `//`
  - Multi-line: `/* */`

## 2. Data Types

Data types define the type of value a variable can store.

### Primitive Data Types

| Data Type | Description      | Example             |
| --------- | ---------------- | ------------------- |
| byte      | 8-bit integer    | `byte a = 10;`      |
| short     | 16-bit integer   | `short b = 100;`    |
| int       | 32-bit integer   | `int c = 1000;`     |
| long      | 64-bit integer   | `long d = 10000L;`  |
| float     | 32-bit decimal   | `float e = 10.5f;`  |
| double    | 64-bit decimal   | `double f = 20.55;` |
| char      | Single character | `char g = 'A';`     |
| boolean   | True or false    | `boolean h = true;` |

### Non-Primitive Data Types

- String
- Arrays
- Classes
- Interfaces
- Objects

**Example:**

```java
int age = 25;
double salary = 50000.50;
char grade = 'A';
boolean isActive = true;
String name = "Nagendra";
```

## 3. Operators

Operators perform operations on variables and values.

| Operator Type | Operators         | Purpose                 |
| ------------- | ----------------- | ----------------------- | -------------------- | ------------------ |
| Arithmetic    | `+ - * / %`       | Mathematical operations |
| Relational    | `== != > < >= <=` | Compare values          |
| Logical       | `&&               |                         | !`                   | Combine conditions |
| Assignment    | `= += -= *= /=`   | Assign values           |
| Unary         | `++ --`           | Increment or decrement  |
| Ternary       | `? :`             | Conditional expression  |
| Bitwise       | `&                | ^ ~ << >>`              | Bit-level operations |

**Example:**

```java
int a = 10, b = 5;

System.out.println(a + b);  // 15
System.out.println(a > b);  // true
System.out.println(a == b); // false

boolean result = (a > 5 && b < 10);
System.out.println(result); // true
```

## 4. Conditional Statements

Conditional statements execute code based on specified conditions.

### if Statement

```java
int age = 20;

if (age >= 18) {
    System.out.println("Eligible to vote");
}
```

### if-else Statement

```java
int number = 10;

if (number % 2 == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

### else-if Ladder

```java
int marks = 85;

if (marks >= 90) {
    System.out.println("Grade A");
} else if (marks >= 75) {
    System.out.println("Grade B");
} else {
    System.out.println("Grade C");
}
```

### switch Statement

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
        System.out.println("Invalid day");
}
```

## 5. Loops

Loops execute a block of code repeatedly until a condition becomes false.

### for Loop

Used when the number of iterations is known.

```java
for (int i = 1; i <= 5; i++) {
    System.out.println(i);
}
```

### while Loop

Checks the condition before executing the loop body.

```java
int i = 1;

while (i <= 5) {
    System.out.println(i);
    i++;
}
```

### do-while Loop

Executes the loop body at least once before checking the condition.

```java
int i = 1;

do {
    System.out.println(i);
    i++;
} while (i <= 5);
```

### Enhanced for Loop (For-each)

Used to iterate through arrays and collections.

```java
int[] arr = {10, 20, 30, 40};

for (int num : arr) {
    System.out.println(num);
}
```

## 6. Important Loop Control Statements

| Statement | Purpose                     |
| --------- | --------------------------- |
| break     | Terminates the loop         |
| continue  | Skips the current iteration |
| return    | Exits the current method    |

**Example:**

```java
for (int i = 1; i <= 5; i++) {
    if (i == 3) {
        continue;
    }
    System.out.println(i);
}
```

Output:

```text
1
2
4
5
```

## 7. Quick Revision

- Java is case-sensitive and object-oriented.
- Primitive data types include `int`, `char`, `double`, and `boolean`.
- Operators perform arithmetic, comparison, and logical operations.
- Conditional statements control program execution.
- Loops reduce repetitive code.
- `break` terminates a loop, while `continue` skips an iteration.
- The `for-each` loop is useful for arrays and collections.

## 8. Practice Problems

1. Write a Java program to find the largest of three numbers.
2. Check whether a number is even or odd.
3. Check whether a year is a leap year.
4. Print numbers from 1 to 100 using a for loop.
5. Find the sum of the first N natural numbers.
6. Print the multiplication table of a given number.
7. Find the factorial of a number.
8. Reverse a given number.
9. Check whether a number is prime.
10. Print the Fibonacci series.

---

**Learning Goal:** Understand Java fundamentals and develop the ability to write basic programs using variables, operators, conditions, and loops.
