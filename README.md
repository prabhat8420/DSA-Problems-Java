# DSA Problems in Java

A curated collection of **Data Structures & Algorithms** problems solved in Java — covering arrays, sorting, pattern printing, ArrayList operations, and fundamental Java methods.

> *"The only way to learn a new algorithm is to implement it from scratch."*

---

## Table of Contents

- [About](#about)
- [Topics Covered](#topics-covered)
- [Problem List](#problem-list)
- [How to Run](#how-to-run)
- [Folder Structure](#folder-structure)
- [Contributing](#contributing)
- [Connect](#connect)

---

## About

This repository is my personal DSA practice log — every problem I solve, every pattern I print, every array I rotate. It's built for anyone who's learning DSA in Java and wants clean, readable implementations with no fluff.

**Language:** Java  
**Level:** Beginner → Intermediate  
**Goal:** Consistency over complexity.

---

## Topics Covered

| Category | Problems | Concepts |
|----------|----------|----------|
| **Arrays** | 14 | Two Sum, Missing Number, Next Permutation, Rotation, Merge Sort, Wave Conversion |
| **Pattern Printing** | 7+ | Number triangles, star patterns, diamond patterns, symmetry grids |
| **Sorting** | 2 | Bubble Sort (optimized with early termination) |
| **ArrayList** | 2 | Add One to Number (carry propagation), ArrayList DSA |
| **Java Methods** | 6 | Recursion basics, swap, permutations & combinations, built-in functions |

---

## Problem List

### Arrays

| # | Problem | File | Approach |
|---|---------|------|----------|
| 1 | **Two Sum** | `TwoSum.java` | Brute Force — O(n²) |
| 2 | **Two Sum (Optimized)** | `TwoSuminWithLessTimeComplexity.java` | HashMap — O(n) |
| 3 | **Two Sum Using Method** | `TwoSumUsingMethod.java` | Method-based approach |
| 4 | **Missing Number** | `MissingNumber.java` | Sum formula — O(n) |
| 5 | **Next Permutation** | `NextPermutation.java` | In-place rearrangement — O(n) |
| 6 | **Max Element** | `MaxElement.java` | Linear scan |
| 7 | **Minimum Element** | `MinimumElement.java` | Linear scan |
| 8 | **Target Element** | `TargetElement.java` | Search problem |
| 9 | **Sum of Array Elements** | `SumOfarrayElements.java` | Iterative sum |
| 10 | **Reverse Array by Swapping** | `ReversThearrayBySwaping.java` | Two-pointer swap |
| 11 | **Rotate by K Times** | `RotateBy_K_Times.java` | Direct rotation |
| 12 | **Rotate by K Times (Method)** | `RotateBy_K_TimesUsingMethod.java` | Method-based rotation |
| 13 | **Merge Sort** | `MergeShort.java` | Divide & Conquer |
| 14 | **Convert to Wave** | `ConvertWave.java` | Swap adjacent pairs |
| 15 | **Shallow Copy vs Deep Copy** | `ShallowCopyDeepcopy.java` | Reference vs value copy |
| 16 | **Input/Output** | `inputOutput.java` | Scanner basics |

### Pattern Printing

| # | Pattern | File |
|---|---------|------|
| 1 | Number Triangle | `PatternPrinting.java` |
| 2 | 0-1 Triangle | `PatternPrinting.java` |
| 3 | Odd Number Triangle | `PatternPrinting.java` |
| 4 | Right-aligned Star Triangle | `PatternPrinting.java` |
| 5 | Right-aligned Number Triangle | `PatternPrinting.java` |
| 6 | Pyramid Pattern | `PatternPrinting.java` |
| 7 | Diamond/Symmetric Grid | `PatternPrinting.java` |

### Sorting

| # | Algorithm | File | Time Complexity |
|---|-----------|------|-----------------|
| 1 | Bubble Sort (Optimized) | `BubbleSorting.java` | O(n²) worst, O(n) best |

### ArrayList

| # | Problem | File |
|---|---------|------|
| 1 | Add One to Number | `AddOne.java` |
| 2 | ArrayList DSA | `ArrayListDSA.java` |

### Java Methods & Fundamentals

| # | Topic | File |
|---|-------|------|
| 1 | Function Arguments | `FunctionArgument.java` |
| 2 | Return Types | `ReturnType.java` |
| 3 | Return Types (Advanced) | `ReturnType_2.java` |
| 4 | Swap Two Numbers | `SwapingOfTwoNumber.java` |
| 5 | Permutation & Combination | `PermutationNdCombination.java` |
| 6 | Built-in Functions | `BuiltIn.java` |
| 7 | Syntax Basics | `Syntax.java` |

---

## How to Run

1. **Clone the repo**
   ```bash
   git clone https://github.com/prabhat8420/DSA-Problems-Java.git
   cd DSA-Problems-Java
   ```

2. **Compile any file**
   ```bash
   javac Javarrays/TwoSum.java
   ```

3. **Run it**
   ```bash
   java Javarrays.TwoSum
   ```

> **Note:** Each file uses `Scanner` for input. Enter values when prompted.

---

## Folder Structure

```
DSA-Problems-Java/
├── README.md
├── ArrayList/
│   ├── AddOne.java
│   └── ArrayListDSA.java
├── array_sorting/
│   └── BubbleSorting.java
├── JavaPatterns/
│   └── PatternPrinting.java
├── Javarrays/
│   ├── TwoSum.java
│   ├── TwoSuminWithLessTimeComplexity.java
│   ├── MissingNumber.java
│   ├── NextPermutation.java
│   ├── MergeShort.java
│   ├── RotateBy_K_Times.java
│   ├── RotateBy_K_TimesUsingMethod.java
│   ├── ReversThearrayBySwaping.java
│   ├── ConvertWave.java
│   ├── MaxElement.java
│   ├── MinimumElement.java
│   ├── TargetElement.java
│   ├── SumOfarrayElements.java
│   ├── ShallowCopyDeepcopy.java
│   └── inputOutput.java
└── MethodsInJava/
    ├── FunctionArgument.java
    ├── ReturnType.java
    ├── ReturnType_2.java
    ├── SwapingOfTwoNumber.java
    ├── PermutationNdCombination.java
    ├── BuiltIn.java
    └── Syntax.java
```

---

## Contributing

This is a personal practice repo, but if you spot a bug or want to add a better approach:

1. Fork the repo
2. Create a branch (`git checkout -b feature/new-algorithm`)
3. Commit your changes
4. Open a Pull Request

---

## Connect

**Prabhat** — [GitHub](https://github.com/prabhat8420)

---

<p align="center">
  <i>"Code daily. Solve consistently. Level up."</i>
</p>
