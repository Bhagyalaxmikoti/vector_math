# Vector Math Using Java

A small Java program for 2-D and 3-D vector operations, written to practise object-oriented programming (OOP).

**Author:** Bhagyalaxmi Koti  
**Course:** Computer Science and Engineering, 3rd Semester  
**Section / Batch:** A / A2

---

## Table of Contents

1. Introduction
2. Objectives
3. Features
4. Mathematical Background
5. Requirements
6. How to Compile and Run
7. Program Design
8. Method Reference
9. OOP Concepts Used
10. Usage Examples
11. Sample Output
12. Testing
13. Error Handling
14. Complexity Analysis
15. Limitations
16. Future Enhancements
17. Conclusion
18. Appendix: Source Code

---

## 1. Introduction

A **vector** is a quantity that has both magnitude and direction. It is written as an ordered list of coordinates, such as (x, y) in a plane or (x, y, z) in space. Vectors are used in physics for force and velocity, in computer graphics for positions and movement, in game development, in robotics and in machine learning.

This project provides a single class, `Vector`, that stores a 2-D or 3-D vector and performs common operations on it. Every operation that produces a vector returns a **new** object, so the original vectors are never modified. This property is called **immutability**, and it is the central design idea of the program.

## 2. Objectives

- Represent 2-D and 3-D vectors using one class.
- Implement addition, subtraction, scalar multiplication and dot product.
- Apply OOP concepts such as encapsulation and constructor overloading.
- Keep objects immutable so that results are predictable.
- Reject invalid operations with a clear error message.
- Avoid repeated code by sharing logic in private helper methods.

## 3. Features

| Feature | Description |
|---|---|
| 2-D and 3-D support | Separate public constructors for two and three values |
| Addition | Adds matching coordinates |
| Subtraction | Subtracts matching coordinates |
| Scaling | Multiplies every coordinate by a number |
| Dot product | Returns a single number |
| Coordinate access | Reads one coordinate by index |
| Dimension query | Reports whether the vector is 2-D or 3-D |
| Readable printing | Displays vectors as `[x, y]` or `[x, y, z]` |
| Validation | Refuses to mix 2-D and 3-D vectors |
| Immutability | No method changes an existing vector |

## 4. Mathematical Background

Let **a** = (a1, a2, a3) and **b** = (b1, b2, b3). For 2-D vectors, the third coordinate is simply left out.

### 4.1 Addition

a + b = (a1 + b1, a2 + b2, a3 + b3)

Example: (1, 2, 3) + (4, 5, 6) = (5, 7, 9)

Geometrically, placing the tail of **b** at the head of **a** gives the sum as the arrow from the start of **a** to the end of **b**.

### 4.2 Subtraction

a − b = (a1 − b1, a2 − b2, a3 − b3)

Example: (1, 2, 3) − (4, 5, 6) = (−3, −3, −3)

The result points from the head of **b** to the head of **a** when both start at the same point.

### 4.3 Scalar Multiplication

s · a = (s·a1, s·a2, s·a3)

Example: 0.5 · (4, 5, 6) = (2, 2.5, 3)

A scalar greater than 1 stretches the vector, a value between 0 and 1 shrinks it, and a negative value reverses its direction.

### 4.4 Dot Product

a · b = a1·b1 + a2·b2 + a3·b3

Example: (1, 2, 3) · (4, 5, 6) = 4 + 10 + 18 = 32

The dot product is also equal to |a| |b| cos θ, where θ is the angle between the vectors. For non-zero vectors:

| Dot product | Meaning |
|---|---|
| Positive | Angle is less than 90° |
| Zero | Vectors are perpendicular |
| Negative | Angle is greater than 90° |

## 5. Requirements

### Software

- Java Development Kit (JDK) 8 or later
- A terminal or command prompt
- Any editor or IDE, such as VS Code, Eclipse or IntelliJ IDEA

### Hardware

Any computer that can run the JDK is sufficient.

### Libraries

Only `java.util.Arrays` from the standard library is used. No external libraries are needed.

## 6. How to Compile and Run

**Step 1.** Save the source code in a file named `Vector.java`. The file name must match the public class name, including the capital V.

**Step 2.** Open a terminal in the folder containing the file.

**Step 3.** Check that Java is installed:

```bash
javac -version
```

**Step 4.** Compile the program:

```bash
javac Vector.java
```

This creates `Vector.class`.

**Step 5.** Run it:

```bash
java Vector
```

### Troubleshooting

| Problem | Likely cause and fix |
|---|---|
| `javac` is not recognised | Install the JDK and add its `bin` folder to PATH |
| Class is public, should be declared in a file | Rename the file to `Vector.java` |
| Could not find or load main class | Run `java Vector`, without `.class`, from the correct folder |

## 7. Program Design

### 7.1 Class Diagram

```text
+-------------------------------------------+
|                  Vector                   |
+-------------------------------------------+
| - c : double[]  {final}                   |
+-------------------------------------------+
| + Vector(x, y)                            |
| + Vector(x, y, z)                         |
| - Vector(values : double[])               |
| + dim() : int                             |
| + get(i : int) : double                   |
| + add(o : Vector) : Vector                |
| + subtract(o : Vector) : Vector           |
| + scale(s : double) : Vector              |
| + dotProduct(o : Vector) : double         |
| - combine(o : Vector, sign : int) : Vector|
| - checkSameDim(o : Vector) : void         |
| + toString() : String                     |
| + main(args : String[]) : void  {static}  |
+-------------------------------------------+
```

### 7.2 Data Representation

The coordinates are stored in one array, `c`, of length 2 or 3. Using an array instead of separate `x`, `y` and `z` fields means a single loop works for both dimensions.

### 7.3 Shared Logic

Addition and subtraction differ only in a sign. Both call `combine`, passing `+1` for addition and `-1` for subtraction. The dimension check is likewise written once, in `checkSameDim`.

### 7.4 Flow of a Binary Operation

1. The caller invokes a method, for example `a.add(b)`.
2. The dimensions of both vectors are compared.
3. If they differ, an exception is thrown.
4. Otherwise a new array is created and filled.
5. A new `Vector` wrapping that array is returned.

## 8. Method Reference

### Constructors

| Constructor | Access | Purpose |
|---|---|---|
| `Vector(double x, double y)` | public | Creates a 2-D vector |
| `Vector(double x, double y, double z)` | public | Creates a 3-D vector |
| `Vector(double[] values)` | private | Builds results inside the class |

The array constructor is private, so outside code cannot pass in an array of the wrong length or keep a reference to the internal data.

### Methods

| Method | Returns | Description |
|---|---|---|
| `dim()` | `int` | Number of coordinates, 2 or 3 |
| `get(int i)` | `double` | Coordinate at index `i` |
| `add(Vector o)` | `Vector` | This vector plus `o` |
| `subtract(Vector o)` | `Vector` | This vector minus `o` |
| `scale(double s)` | `Vector` | This vector multiplied by `s` |
| `dotProduct(Vector o)` | `double` | Sum of products of matching coordinates |
| `toString()` | `String` | Text form of the vector |

## 9. OOP Concepts Used

### 9.1 Class and Object

`Vector` is the class, or blueprint. `a`, `b`, `p` and `q` in `main` are objects, each holding its own coordinates.

### 9.2 Encapsulation

The data array is `private`. Other classes can read a value through `get`, but cannot assign to it.

### 9.3 Abstraction

A user calls `a.dotProduct(b)` without needing to know that the values are stored in an array or computed in a loop.

### 9.4 Constructor Overloading

There are several constructors with different parameter lists. Java chooses the correct one at compile time.

### 9.5 Method Overriding

`toString` overrides the version inherited from `java.lang.Object`, so printing a vector shows its coordinates instead of a hash code.

### 9.6 Immutability

The field is `final`, which stops it from being pointed at another array. `final` alone does not protect the array's contents; that is ensured because the array is private and no method writes to it after the object is created.

## 10. Usage Examples

### Creating vectors

```java
Vector p = new Vector(1, 2);        // 2-D
Vector a = new Vector(1, 2, 3);     // 3-D
```

### Chaining operations

```java
Vector p = new Vector(1, 2);
Vector q = new Vector(3, 4);
Vector r = p.add(q).scale(2);       // [8.0, 12.0]
```

### Testing for perpendicular vectors

```java
Vector x = new Vector(1, 0);
Vector y = new Vector(0, 1);
boolean perpendicular = x.dotProduct(y) == 0;   // true
```

For calculated decimal values, compare with a small tolerance, such as `Math.abs(d) < 1e-9`.

### Finding the magnitude

The class has no magnitude method, but it can be obtained from the dot product:

```java
Vector v = new Vector(3, 4);
double length = Math.sqrt(v.dotProduct(v));     // 5.0
```

## 11. Sample Output

The expected output of `java Vector` is:

```text
2-D: p = [1.0, 2.0], q = [3.0, 4.0]
p.add(q)      = [4.0, 6.0]
p.subtract(q) = [-2.0, -2.0]
p.scale(2)    = [2.0, 4.0]
p.dotProduct(q) = 11.0
After the calls: p = [1.0, 2.0], q = [3.0, 4.0]

3-D: a = [1.0, 2.0, 3.0], b = [4.0, 5.0, 6.0]
a.add(b)      = [5.0, 7.0, 9.0]
a.subtract(b) = [-3.0, -3.0, -3.0]
b.scale(0.5)  = [2.0, 2.5, 3.0]
a.dotProduct(b) = 32.0
After the calls: a = [1.0, 2.0, 3.0], b = [4.0, 5.0, 6.0]

Originals unchanged: true
```

## 12. Testing

The `main` method demonstrates each operation and then checks that all ten original coordinates are unchanged. The table below lists test cases, including some that `main` does not cover and that can be added.

| No. | Test case | Expected result | In `main` |
|---|---|---|---|
| 1 | (1,2) + (3,4) | (4,6) | Yes |
| 2 | (1,2) − (3,4) | (−2,−2) | Yes |
| 3 | 2 × (1,2) | (2,4) | Yes |
| 4 | (1,2) · (3,4) | 11 | Yes |
| 5 | (1,2,3) · (4,5,6) | 32 | Yes |
| 6 | 0 × (1,2,3) | (0,0,0) | No |
| 7 | −1 × (1,2) | (−1,−2) | No |
| 8 | (1,0) · (0,1) | 0 | No |
| 9 | Add 2-D to 3-D | Exception | No |
| 10 | `get(2)` on a 2-D vector | Exception | No |

## 13. Error Handling

Mixing dimensions in `add`, `subtract` or `dotProduct` throws an `IllegalArgumentException`:

```java
try {
    new Vector(1, 2).add(new Vector(1, 2, 3));
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

Output:

```text
Need two vectors of the same dimension: 2 and 3
```

Other cases are handled by Java itself:

- An invalid index in `get` throws `ArrayIndexOutOfBoundsException`.
- Passing `null` as the other vector throws `NullPointerException`.

## 14. Complexity Analysis

Here n is the number of coordinates.

| Operation | Time | Extra space |
|---|---|---|
| Constructor | O(n) | O(n) |
| `add`, `subtract`, `scale` | O(n) | O(n) |
| `dotProduct` | O(n) | O(1) |
| `get`, `dim` | O(1) | O(1) |
| `toString` | O(n) | O(n) |

Since n is at most 3, every operation effectively runs in constant time.

## 15. Limitations

- Only 2-D and 3-D vectors can be created.
- Cross product, magnitude, normalisation and angle are not implemented.
- `equals` and `hashCode` are not overridden, so two vectors with the same values are not considered equal by `equals`.
- Values use `double`, so small rounding errors are possible.
- Inputs are fixed in the code; the program does not read from the user.
- `NaN` and infinite values are not rejected.

## 16. Future Enhancements

- Add `magnitude`, `normalize` and `angleBetween` methods.
- Add a cross product for 3-D vectors.
- Override `equals` and `hashCode`.
- Accept input from the user using `Scanner`.
- Write automated unit tests with JUnit.
- Support vectors of any dimension.

## 17. Conclusion

This project shows how a mathematical idea can be modelled as a Java class. One array and a few loops handle both 2-D and 3-D vectors, private helpers reduce repetition, and immutability ensures that no operation has unexpected side effects. It can be extended with more vector operations without changing how the existing methods are used.

## 18. Appendix: Source Code

```java
import java.util.Arrays;

/** A 2-D or 3-D vector. All operations return new objects and never change this one. */
public class Vector {

    private final double[] c;

    /** Makes a 2-D vector (x, y). */
    public Vector(double x, double y) {
        c = new double[] {x, y};
    }

    /** Makes a 3-D vector (x, y, z). */
    public Vector(double x, double y, double z) {
        c = new double[] {x, y, z};
    }

    /** Number of coordinates: 2 or 3. */
    public int dim() {
        return c.length;
    }

    /** Coordinate at index 0, 1 or 2. */
    public double get(int i) {
        return c[i];
    }

    public Vector add(Vector o) {
        return combine(o, 1);
    }

    public Vector subtract(Vector o) {
        return combine(o, -1);
    }

    /** Returns a new vector where each coordinate is multiplied by s. */
    public Vector scale(double s) {
        double[] r = new double[dim()];
        for (int i = 0; i < dim(); i++) {
            r[i] = c[i] * s;
        }
        return new Vector(r);
    }

    /** Returns this dot o: sum of matching coordinate products. */
    public double dotProduct(Vector o) {
        checkSameDim(o);
        double sum = 0;
        for (int i = 0; i < dim(); i++) {
            sum += c[i] * o.c[i];
        }
        return sum;
    }

    private Vector combine(Vector o, int sign) {
        checkSameDim(o);
        double[] r = new double[dim()];
        for (int i = 0; i < dim(); i++) {
            r[i] = c[i] + sign * o.c[i];
        }
        return new Vector(r);
    }

    private void checkSameDim(Vector o) {
        if (dim() != o.dim()) {
            throw new IllegalArgumentException(
                    "Need two vectors of the same dimension: " + dim() + " and " + o.dim());
        }
    }

    /** Builds a vector from an array of 2 or 3 values. */
    private Vector(double[] values) {
        c = values;
    }

    @Override
    public String toString() {
        return Arrays.toString(c);
    }

    public static void main(String[] args) {
        Vector a = new Vector(1, 2, 3);
        Vector b = new Vector(4, 5, 6);
        Vector p = new Vector(1, 2);
        Vector q = new Vector(3, 4);

        System.out.println("2-D: p = " + p + ", q = " + q);
        System.out.println("p.add(q)      = " + p.add(q));
        System.out.println("p.subtract(q) = " + p.subtract(q));
        System.out.println("p.scale(2)    = " + p.scale(2));
        System.out.println("p.dotProduct(q) = " + p.dotProduct(q));
        System.out.println("After the calls: p = " + p + ", q = " + q);

        System.out.println();
        System.out.println("3-D: a = " + a + ", b = " + b);
        System.out.println("a.add(b)      = " + a.add(b));
        System.out.println("a.subtract(b) = " + a.subtract(b));
        System.out.println("b.scale(0.5)  = " + b.scale(0.5));
        System.out.println("a.dotProduct(b) = " + a.dotProduct(b));
        System.out.println("After the calls: a = " + a + ", b = " + b);

        // Check that the originals did not change.
        boolean unchanged = p.get(0) == 1 && p.get(1) == 2
                && q.get(0) == 3 && q.get(1) == 4
                && a.get(0) == 1 && a.get(1) == 2 && a.get(2) == 3
                && b.get(0) == 4 && b.get(1) == 5 && b.get(2) == 6;
        System.out.println();
        System.out.println("Originals unchanged: " + unchanged);
    }
}
```
