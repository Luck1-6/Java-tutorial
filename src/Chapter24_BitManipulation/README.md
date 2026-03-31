# Chapter 24: Bit Manipulation

This chapter covers bit manipulation techniques for efficient problem solving and optimization.

## Files Overview

### 1. BitManipulationProblems.java
**Problems Covered:**
- Single Number (find unique element)
- Single Number II (appears once, others twice)
- Single Number III (two unique elements)
- Number of 1 Bits (Hamming weight)
- Reverse Bits
- Power of Two
- Missing Number
- Bitwise AND of Range
- Counting Bits
- Maximum XOR of Two Numbers

**Key Concepts:**
- Bitwise operators (&, |, ^, ~, <<, >>)
- Bit masking and shifting
- Two's complement representation
- Bit manipulation tricks

## Bit Manipulation Problem Types

### Single Number Problems
- **Single Number**: XOR all elements
- **Single Number II**: Bit counting approach
- **Single Number III**: XOR and bit isolation

### Bit Counting
- **Number of 1 Bits**: Brian Kernighan's algorithm
- **Counting Bits**: Dynamic programming
- **Hamming Distance**: XOR and count

### Bit Operations
- **Reverse Bits**: Bit reversal
- **Power of Two**: Bit pattern check
- **Missing Number**: XOR property

### Range Operations
- **Bitwise AND of Range**: Find common bits
- **Maximum XOR**: Trie-based approach

## Time Complexity Analysis

| Problem | Time | Space | Key Operation |
|---------|------|-------|---------------|
| Single Number | O(n) | O(1) | XOR scan |
| Single Number II | O(n) | O(1) | Bit counting |
| Single Number III | O(n) | O(1) | XOR + mask |
| Number of 1 Bits | O(log n) | O(1) | Bit counting |
| Reverse Bits | O(1) | O(1) | Bit manipulation |
| Power of Two | O(1) | O(1) | Bit check |
| Missing Number | O(n) | O(1) | XOR |
| Bitwise AND Range | O(log n) | O(1) | Bit clearing |
| Counting Bits | O(n) | O(n) | DP |
| Max XOR | O(n) | O(n) | Trie |

## Running the Examples

```bash
javac Chapter24_BitManipulation/BitManipulationProblems.java
java -cp . Chapter24_BitManipulation.BitManipulationProblems
```

## Essential Bit Operations

### Basic Operators
- **AND (&)**: Bitwise AND (both 1 → 1)
- **OR (|)**: Bitwise OR (either 1 → 1)
- **XOR (^)**: Exclusive OR (different → 1)
- **NOT (~)**: Bitwise complement (flip bits)
- **Left Shift (<<)**: Multiply by 2^n
- **Right Shift (>>)**: Divide by 2^n

### Common Tricks
```java
// Check if even: n & 1 == 0
// Check if power of 2: n & (n-1) == 0
// Get lowest set bit: n & -n
// Clear lowest set bit: n & (n-1)
// Count bits: Integer.bitCount(n)
// Toggle bit i: n ^ (1 << i)
// Check bit i: (n & (1 << i)) != 0
```

## Bit Manipulation Patterns

### XOR Properties
- **Identity**: x ^ 0 = x
- **Self-inverse**: x ^ x = 0
- **Commutative**: x ^ y = y ^ x
- **Associative**: (x ^ y) ^ z = x ^ (y ^ z)

### Masking Techniques
- **Bit Mask**: Use & to extract bits
- **Bit Set**: Use | to set bits
- **Bit Clear**: Use & ~mask to clear bits
- **Bit Toggle**: Use ^ to flip bits

### Common Applications
- **Subsets Generation**: Bit masks for combinations
- **State Compression**: Represent sets as integers
- **Fast Operations**: Replace multiplication/division
- **Memory Optimization**: Pack multiple values

## When to Use Bit Manipulation

- **Space Constraints**: Need compact representation
- **Performance Critical**: Faster than arithmetic
- **Set Operations**: Subsets, combinations
- **Low-level Control**: Direct bit access needed

## Advanced Techniques

- **Bit Trie**: For XOR maximization
- **Bit DP**: State compression DP
- **Bit Parallel**: Process multiple bits simultaneously
- **Gray Code**: Generate binary reflected codes

## Next Steps

- Chapter 25: Two Pointers and Sliding Window