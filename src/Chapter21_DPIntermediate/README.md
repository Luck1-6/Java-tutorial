# Chapter 21: Dynamic Programming Intermediate

This chapter covers intermediate dynamic programming problems that require understanding of DP patterns and optimization techniques.

## Files Overview

### 1. DPIntermediateProblems.java
**Problems Covered:**
- Unique Paths (grid path counting)
- Unique Paths II (with obstacles)
- Minimum Path Sum
- Climbing Stairs (variable steps)
- House Robber II (circular array)
- Longest Increasing Subsequence
- Edit Distance (Levenshtein distance)
- Partition Equal Subset Sum
- Decode Ways

**Key Concepts:**
- 2D DP tables for grid problems
- 1D DP optimization
- Subsequence vs substring problems
- Knapsack pattern variations

## DP Problem Categories

### Grid/Path Problems
- **Unique Paths**: Count ways to reach bottom-right
- **Unique Paths II**: Same with obstacles
- **Minimum Path Sum**: Find minimum cost path

### Sequence Problems
- **Longest Increasing Subsequence**: O(n²) and O(n log n) solutions
- **Edit Distance**: Minimum operations between strings
- **Decode Ways**: Count ways to decode a string

### Optimization Problems
- **House Robber II**: Circular constraint
- **Partition Equal Subset Sum**: 0/1 knapsack variant
- **Climbing Stairs**: Variable step sizes

## Time Complexity Analysis

| Problem | Time | Space | DP Type |
|---------|------|-------|---------|
| Unique Paths | O(m×n) | O(m×n) | 2D Grid |
| Unique Paths II | O(m×n) | O(m×n) | 2D Grid |
| Min Path Sum | O(m×n) | O(m×n) | 2D Grid |
| Climbing Stairs | O(n) | O(n) | 1D Array |
| House Robber II | O(n) | O(1) | 1D Optimized |
| LIS | O(n²) | O(n) | 1D Array |
| Edit Distance | O(m×n) | O(m×n) | 2D String |
| Partition Sum | O(n×sum) | O(sum) | 1D Knapsack |
| Decode Ways | O(n) | O(n) | 1D String |

## Running the Examples

```bash
javac Chapter21_DPIntermediate/DPIntermediateProblems.java
java -cp . Chapter21_DPIntermediate.DPIntermediateProblems
```

## DP Patterns

1. **Grid DP**: dp[i][j] depends on dp[i-1][j] and dp[i][j-1]
2. **Sequence DP**: dp[i] depends on previous elements
3. **Knapsack DP**: Decision to include/exclude items
4. **String DP**: Character-by-character comparison
5. **Optimization DP**: Maximize/minimize with constraints

## Common Techniques

- **Space Optimization**: Reduce 2D to 1D arrays
- **Direction Awareness**: Process grid in specific order
- **Base Cases**: Initialize first row/column
- **State Definition**: Clear meaning for dp[i][j]
- **Transition**: How states relate to each other

## Next Steps

- Chapter 22: Greedy Algorithms
- Chapter 23: Backtracking
- Advanced DP (Matrix Chain, TSP, etc.)