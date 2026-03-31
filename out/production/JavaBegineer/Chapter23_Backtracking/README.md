# Chapter 23: Backtracking

This chapter covers backtracking algorithms for solving constraint satisfaction problems and combinatorial optimization.

## Files Overview

### 1. BacktrackingProblems.java
**Problems Covered:**
- N-Queens Problem
- Subsets Generation
- Permutations
- Combination Sum
- Word Search
- Palindrome Partitioning
- Letter Combinations of Phone Number
- Generate Parentheses
- Sudoku Solver
- Rat in a Maze

**Key Concepts:**
- Backtracking algorithm pattern
- State space tree
- Pruning techniques
- Constraint propagation

## Backtracking Problem Types

### Combinatorial Problems
- **Subsets**: Generate all possible subsets
- **Permutations**: Generate all arrangements
- **Combinations**: Generate combinations with constraints

### Constraint Satisfaction
- **N-Queens**: Place queens without attacking each other
- **Sudoku Solver**: Fill grid with constraints
- **Rat in a Maze**: Find path through maze

### String Problems
- **Word Search**: Find word in grid
- **Palindrome Partitioning**: Partition into palindromes
- **Letter Combinations**: Phone number to letters

### Generation Problems
- **Generate Parentheses**: Valid parentheses combinations
- **Combination Sum**: Numbers that sum to target

## Time Complexity Analysis

| Problem | Time | Space | Notes |
|---------|------|-------|-------|
| N-Queens | O(N!) | O(N²) | Exponential |
| Subsets | O(2^N) | O(2^N) | All subsets |
| Permutations | O(N!) | O(N!) | All arrangements |
| Combination Sum | O(2^N) | O(N) | With duplicates |
| Word Search | O(N*4^L) | O(L) | L = word length |
| Palindrome Partition | O(2^N) | O(N) | Exponential |
| Letter Combinations | O(4^N) | O(N) | Phone digits |
| Generate Parentheses | O(4^N/√N) | O(N) | Catalan number |
| Sudoku | O(9^(81-17)) | O(1) | Worst case |
| Rat in Maze | O(2^(N²)) | O(N²) | Exponential |

## Running the Examples

```bash
javac Chapter23_Backtracking/BacktrackingProblems.java
java -cp . Chapter23_Backtracking.BacktrackingProblems
```

## Backtracking Template

```java
public void backtrack(parameters) {
    // Base case: check if solution is complete
    if (isSolution()) {
        addToResult();
        return;
    }

    // Try all possible choices
    for (each choice in possibleChoices) {
        // Make choice
        makeChoice(choice);

        // Recurse
        backtrack(updated_parameters);

        // Backtrack (undo choice)
        undoChoice(choice);
    }
}
```

## Key Techniques

1. **Pruning**: Stop exploring invalid paths early
2. **State Tracking**: Use arrays/sets to track used elements
3. **Constraint Checking**: Validate partial solutions
4. **Result Collection**: Store valid solutions
5. **Optimization**: Sort input to enable pruning

## Common Patterns

- **Inclusion/Exclusion**: Choose or not choose element
- **Multiple Choices**: Try different options at each step
- **Path Building**: Build solution incrementally
- **Validation**: Check constraints at each step

## When to Use Backtracking

- **Combinatorial Problems**: Generate all possibilities
- **Constraint Satisfaction**: Find valid configurations
- **Optimization**: Find best solution among many
- **Search Problems**: Explore state space systematically

## Optimization Techniques

- **Sorting**: Sort input to enable early pruning
- **Memoization**: Cache results for subproblems
- **Symmetry Breaking**: Avoid equivalent solutions
- **Heuristics**: Guide search towards promising areas

## Next Steps

- Chapter 24: Bit Manipulation
- Chapter 25: Two Pointers and Sliding Window