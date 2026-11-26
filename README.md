# Java OOP Utilities

A collection of two self-contained Java utilities demonstrating object-oriented design, custom string expression parsing, and low-level binary file I/O.

## Modules

### 1. `rational-expression-evaluator`
A fraction arithmetic library and mathematical expression parser supporting:
- Exact fraction addition (`+`), subtraction (`-`), multiplication (`*`), division (`:`), inversion, and greatest-common-divisor simplification.
- Operator precedence (`*` and `:` evaluated before `+` and `-`).
- Nested parenthesized expressions (e.g., `(5/3*3/5):(6/4-1/2)`).

### 2. `binary-matrix-storage`
A disk-backed 2D `double` matrix (`FileArray`) built on `RandomAccessFile`:
- Initializes a fixed-size `row x col` matrix on disk using 8-byte IEEE 754 `double` slots.
- Supports $O(1)$ random element reads and writes (`getMember`, `setMember`) via direct byte-offset seeking, as well as full row and column extraction (`getFullRow`, `getFullCol`).

## Project Structure

```text
java-oop-utilities/
├── .gitignore
├── README.md
├── rational-expression-evaluator/
│   └── src/
│       ├── Main.java          # Usage examples and expression evaluation tests
│       └── Rational.java      # Fraction model, arithmetic ops, and expression parser
└── binary-matrix-storage/
    └── src/
        ├── FileArray.java     # RandomAccessFile-backed 2D double matrix
        └── Main.java          # Matrix initialization and read/write demo
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 11 or higher

### Compile and Run

**Rational Expression Evaluator:**
```bash
cd rational-expression-evaluator
javac -d out src/*.java
java -cp out Main
```

**Binary Matrix Storage:**
```bash
cd binary-matrix-storage
javac -d out src/*.java
java -cp out Main
```
