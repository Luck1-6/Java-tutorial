# Chapter 19: Intermediate Problem Solving

This chapter covers intermediate-level problems that build upon the basic concepts from Chapter 15. These problems require combining multiple techniques and data structures.

## Files Overview

### 1. ArrayIntermediateProblems.java
**Problems Covered:**
- 3Sum (finding triplets that sum to zero)
- Container With Most Water (two pointers for maximum area)
- Trapping Rain Water (two pointers for water collection)
- Next Permutation (array manipulation)
- Rotate Array (array reversal technique)

**Key Concepts:**
- Two pointers technique
- Array manipulation and rotation
- Mathematical optimization
- Handling edge cases in array problems

### 2. StringIntermediateProblems.java
**Problems Covered:**
- Longest Substring Without Repeating Characters (sliding window)
- Group Anagrams (hashing and sorting)
- Minimum Window Substring (sliding window with character counts)
- Valid Parentheses Advanced (multiple types of brackets)
- String to Integer (atoi) (string parsing with constraints)

**Key Concepts:**
- Sliding window technique
- Character frequency counting
- String manipulation and parsing
- Hash-based grouping

### 3. LinkedListIntermediateProblems.java
**Problems Covered:**
- Merge Two Sorted Lists
- Add Two Numbers (representing numbers as linked lists)
- Remove Nth Node From End
- Intersection of Two Linked Lists
- Reorder List (rearranging nodes)

**Key Concepts:**
- Multiple pointer techniques
- Linked list manipulation
- Dummy node usage
- Cycle detection and intersection finding

## Problem Categories

### Array Problems
- **3Sum**: O(n²) time, requires sorting and two pointers
- **Container With Most Water**: O(n) time, greedy two pointers
- **Trapping Rain Water**: O(n) time, two pointers with height tracking
- **Next Permutation**: O(n) time, in-place array manipulation
- **Rotate Array**: O(n) time, reversal algorithm

### String Problems
- **Longest Substring**: O(n) time, sliding window with hash set
- **Group Anagrams**: O(n * k log k) time, sorting-based grouping
- **Minimum Window**: O(n) time, sliding window with frequency maps
- **Valid Parentheses**: O(n) time, stack-based validation
- **String to Integer**: O(n) time, careful parsing with overflow checks

### Linked List Problems
- **Merge Lists**: O(m + n) time, iterative merging
- **Add Numbers**: O(max(m,n)) time, digit-by-digit addition
- **Remove Nth Node**: O(n) time, two pointers technique
- **Intersection**: O(m + n) time, length difference approach
- **Reorder List**: O(n) time, finding middle and reversing

## Common Techniques

1. **Two Pointers**: For arrays and strings, often with different speeds
2. **Sliding Window**: For substring/subarray problems
3. **Hash Maps**: For frequency counting and grouping
4. **Dummy Nodes**: For linked list manipulation
5. **Sorting**: As preprocessing for many algorithms

## Time Complexity Analysis

| Problem | Time Complexity | Space Complexity | Technique |
|---------|----------------|------------------|-----------|
| 3Sum | O(n²) | O(1) | Two pointers |
| Container Water | O(n) | O(1) | Two pointers |
| Trapping Rain | O(n) | O(1) | Two pointers |
| Next Permutation | O(n) | O(1) | Array manipulation |
| Longest Substring | O(n) | O(min(n,k)) | Sliding window |
| Group Anagrams | O(n k log k) | O(n k) | Hash + sort |
| Minimum Window | O(n) | O(k) | Sliding window |
| Merge Lists | O(m+n) | O(1) | Iterative merge |
| Add Numbers | O(max(m,n)) | O(max(m,n)) | Linked list |
| Remove Nth Node | O(n) | O(1) | Two pointers |

## Running the Examples

```bash
# Compile all files
javac Chapter19_IntermediateProblems/*.java

# Run array problems
java -cp . Chapter19_IntermediateProblems.ArrayIntermediateProblems

# Run string problems
java -cp . Chapter19_IntermediateProblems.StringIntermediateProblems

# Run linked list problems
java -cp . Chapter19_IntermediateProblems.LinkedListIntermediateProblems
```

## Prerequisites

- Understanding of basic data structures (arrays, strings, linked lists)
- Familiarity with time/space complexity analysis
- Knowledge of basic algorithms (sorting, searching)

## Next Steps

After mastering these intermediate problems, move to:
- Chapter 20: Tree and Graph Algorithms
- Chapter 21: Dynamic Programming Intermediate
- Chapter 22: Greedy Algorithms
- Chapter 23: Backtracking
- Chapter 24: Bit Manipulation
- Chapter 25: Two Pointers and Sliding Window

## Interview Preparation

These problems are commonly asked in:
- Software engineering interviews
- Coding competitions
- Technical assessments
- Algorithm design challenges

Focus on understanding the problem constraints, edge cases, and optimal solutions.