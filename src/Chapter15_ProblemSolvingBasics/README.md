# Chapter 15: Problem Solving Basics

This chapter focuses on applying Data Structures and Algorithms concepts to solve common coding problems. Each file contains multiple problems with different approaches and complexities.

## Files Overview

### 1. TwoSumProblem.java
**Problems Covered:**
- Two Sum (Brute Force and HashMap approaches)
- Two Sum II (Sorted Array)
- Three Sum

**Key Concepts:**
- HashMap for O(n) time complexity
- Two-pointer technique for sorted arrays
- Handling duplicates in three sum

### 2. PalindromeProblems.java
**Problems Covered:**
- Valid Palindrome
- Palindrome Number
- Longest Palindromic Substring

**Key Concepts:**
- String manipulation
- Two-pointer technique
- Dynamic programming for longest palindrome

### 3. AnagramCheck.java
**Problems Covered:**
- Valid Anagram
- Group Anagrams
- Find All Anagrams in String

**Key Concepts:**
- Character counting with arrays
- HashMap for grouping
- Sliding window technique

### 4. ArrayManipulationProblems.java
**Problems Covered:**
- Remove Duplicates from Sorted Array
- Move Zeroes
- Merge Sorted Arrays
- Find Missing Number
- Contains Duplicate

**Key Concepts:**
- In-place array manipulation
- Two-pointer technique
- XOR operations for missing numbers
- HashSet for duplicate detection

### 5. LinkedListProblems.java
**Problems Covered:**
- Reverse Linked List
- Find Middle Node
- Detect Cycle
- Remove Nth Node from End

**Key Concepts:**
- Slow and fast pointers
- Dummy node technique
- Cycle detection algorithm
- Linked list reversal

### 6. StackQueueProblems.java
**Problems Covered:**
- Valid Parentheses
- Min Stack
- Queue using Stacks
- Daily Temperatures

**Key Concepts:**
- Stack operations
- Monotonic stack
- Queue implementation using stacks
- Next greater element pattern

### 7. TreeProblems.java
**Problems Covered:**
- Binary Tree Traversals (Inorder, Preorder, Postorder, Level Order)
- Maximum Depth
- Symmetric Tree
- Path Sum

**Key Concepts:**
- Recursive tree traversal
- Iterative level order traversal
- Mirror checking
- Root-to-leaf path problems

### 8. DynamicProgrammingProblems.java
**Problems Covered:**
- Climbing Stairs
- Fibonacci Sequence
- Maximum Subarray (Kadane's Algorithm)
- House Robber
- Coin Change

**Key Concepts:**
- Bottom-up dynamic programming
- Space optimization
- Kadane's algorithm
- Unbounded knapsack pattern

## Running the Examples

To compile and run any of these files:

```bash
# Compile
javac Chapter15_ProblemSolvingBasics/Filename.java

# Run
java -cp . Chapter15_ProblemSolvingBasics.Filename
```

## Time and Space Complexity

Each problem includes comments about:
- Time complexity analysis
- Space complexity analysis
- Optimal vs brute force approaches

## Common Patterns Used

1. **Two Pointers**: For arrays and strings
2. **HashMap/HashSet**: For O(1) lookups
3. **Slow/Fast Pointers**: For linked lists and cycles
4. **Monotonic Stack**: For next greater element problems
5. **Dynamic Programming**: For optimization problems
6. **Sliding Window**: For substring/subarray problems

## Next Steps

After mastering these basic problems, move to:
- Chapter 16: Intermediate Problem Solving
- Chapter 17: Advanced Problem Solving
- Practice on platforms like LeetCode, HackerRank, or CodeSignal