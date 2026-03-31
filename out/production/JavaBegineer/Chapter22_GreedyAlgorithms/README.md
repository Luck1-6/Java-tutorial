# Chapter 22: Greedy Algorithms

This chapter covers greedy algorithm problems where locally optimal choices lead to globally optimal solutions.

## Files Overview

### 1. GreedyAlgorithms.java
**Problems Covered:**
- Jump Game (can reach end)
- Jump Game II (minimum jumps)
- Gas Station (circular route)
- Candy Distribution
- Task Scheduler (CPU scheduling)
- Lemonade Change
- Queue Reconstruction by Height
- Minimum Arrows to Burst Balloons
- Non-overlapping Intervals

**Key Concepts:**
- Greedy choice property
- Optimal substructure
- Sorting as preprocessing
- Interval scheduling

## Greedy Problem Types

### Jump/Game Problems
- **Jump Game**: Greedy farthest reach
- **Jump Game II**: Greedy minimum jumps

### Scheduling Problems
- **Task Scheduler**: Frequency-based scheduling
- **Gas Station**: Circular route optimization
- **Queue Reconstruction**: Height-based ordering

### Distribution Problems
- **Candy Distribution**: Rating-based distribution
- **Lemonade Change**: Bill handling strategy

### Interval Problems
- **Minimum Arrows**: Interval covering
- **Non-overlapping Intervals**: Interval scheduling

## Time Complexity Analysis

| Problem | Time | Space | Key Operation |
|---------|------|-------|---------------|
| Jump Game | O(n) | O(1) | Linear scan |
| Jump Game II | O(n) | O(1) | Greedy jumps |
| Gas Station | O(n) | O(1) | Circular check |
| Candy | O(n) | O(n) | Two passes |
| Task Scheduler | O(n) | O(1) | Frequency sort |
| Lemonade Change | O(n) | O(1) | Bill counting |
| Queue Reconstruction | O(n log n) | O(n) | Sort + insert |
| Min Arrows | O(n log n) | O(1) | Sort intervals |
| Non-overlapping | O(n log n) | O(1) | Sort intervals |

## Running the Examples

```bash
javac Chapter22_GreedyAlgorithms/GreedyAlgorithms.java
java -cp . Chapter22_GreedyAlgorithms.GreedyAlgorithms
```

## Greedy Strategies

1. **Sort First**: Many greedy problems require sorting
2. **Process in Order**: Left to right or by some criteria
3. **Make Local Choice**: Choose best option at each step
4. **Update State**: Track current position/resources
5. **Check Feasibility**: Ensure solution is valid

## Common Patterns

- **Interval Scheduling**: Sort by end time
- **Resource Allocation**: Greedy assignment
- **Path Selection**: Choose locally optimal path
- **Distribution**: Fair allocation strategies

## When to Use Greedy

- **Optimal Substructure**: Problem can be solved optimally
- **Greedy Choice**: Local optimal leads to global optimal
- **No Backtracking**: Decisions are final
- **Efficiency**: Often O(n log n) or better

## Next Steps

- Chapter 23: Backtracking
- Chapter 24: Bit Manipulation
- Chapter 25: Two Pointers and Sliding Window