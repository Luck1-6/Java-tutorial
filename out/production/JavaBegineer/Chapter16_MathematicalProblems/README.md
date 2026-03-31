# Chapter 16: Mathematical Problems

This chapter covers essential mathematical concepts and algorithms frequently used in programming problems and competitive coding.

## Files Overview

### 1. NumberTheoryProblems.java
**Topics Covered:**
- Prime number checking (trial division)
- Sieve of Eratosthenes for finding all primes up to n
- Greatest Common Divisor (GCD) using Euclidean algorithm
- Least Common Multiple (LCM)
- Factorial calculation
- Fast exponentiation (O(log n))
- Square root calculation using binary search

**Key Concepts:**
- Time complexity analysis for each algorithm
- Optimization techniques for mathematical computations
- Handling large numbers and overflow prevention

### 2. CombinatoricsGeometry.java
**Topics Covered:**
- Binomial coefficients C(n,k)
- Permutations P(n,k)
- Catalan numbers
- Euclidean and Manhattan distance
- Triangle area calculation using coordinates
- Matrix addition and multiplication

**Key Concepts:**
- Combinatorial mathematics
- Geometric algorithms
- Matrix operations and their applications
- Distance metrics in computational geometry

## Mathematical Foundations

### Number Theory
- **Prime Numbers**: Fundamental building blocks of mathematics
- **GCD/LCM**: Essential for fraction operations and modular arithmetic
- **Factorials**: Used in permutations, combinations, and series calculations

### Combinatorics
- **Binomial Coefficients**: Count combinations, used in probability and algebra
- **Catalan Numbers**: Count various combinatorial objects (valid parentheses, BSTs, etc.)
- **Permutations**: Arrangements of objects

### Geometry
- **Distance Metrics**: Euclidean (straight-line) vs Manhattan (grid-based) distance
- **Area Calculations**: Coordinate geometry formulas
- **Matrix Operations**: Linear algebra fundamentals

## Applications in Programming

1. **Cryptography**: Prime numbers, modular arithmetic
2. **Computer Graphics**: Matrix transformations, distance calculations
3. **Game Development**: Pathfinding, collision detection
4. **Data Science**: Statistical calculations, probability
5. **Competitive Programming**: Common problem-solving tools

## Running the Examples

```bash
# Compile
javac Chapter16_MathematicalProblems/*.java

# Run Number Theory examples
java -cp . Chapter16_MathematicalProblems.NumberTheoryProblems

# Run Combinatorics and Geometry examples
java -cp . Chapter16_MathematicalProblems.CombinatoricsGeometry
```

## Complexity Analysis

| Algorithm | Time Complexity | Space Complexity |
|-----------|----------------|------------------|
| Prime Check | O(√n) | O(1) |
| Sieve of Eratosthenes | O(n log log n) | O(n) |
| GCD (Euclidean) | O(log min(a,b)) | O(1) |
| Factorial | O(n) | O(1) |
| Power (Fast) | O(log n) | O(1) |
| Binomial Coefficient | O(k) | O(1) |
| Matrix Multiplication | O(n³) | O(n²) |

## Next Steps

After mastering these mathematical concepts, explore:
- Chapter 17: String Matching Algorithms
- Chapter 18: Advanced Analysis (Master Theorem, Asymptotic Notation)
- Advanced topics: Modular arithmetic, Number theory algorithms, Computational geometry