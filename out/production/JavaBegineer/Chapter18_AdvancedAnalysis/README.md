# Chapter 18: Advanced Analysis

This chapter covers advanced algorithm analysis techniques including asymptotic notation, the Master Theorem, and complexity analysis of common algorithms.

## Files Overview

### 1. AsymptoticAnalysis.java
**Topics Covered:**
- Big O, Big Ω, Big Θ notation
- Master Theorem application and examples
- Algorithm analysis (Binary Search, Quick Sort, Merge Sort, Graph Traversal)
- Amortized analysis with dynamic arrays
- Space complexity analysis

**Key Concepts:**
- Asymptotic behavior of algorithms
- Time and space complexity analysis
- Master Theorem cases and applications
- Amortized analysis techniques

## Asymptotic Notation

### Big O Notation (O)
- **Definition**: Upper bound on growth rate
- **Usage**: Worst-case analysis
- **Examples**:
  - O(1): Constant time
  - O(log n): Logarithmic time
  - O(n): Linear time
  - O(n log n): Linearithmic time
  - O(n²): Quadratic time
  - O(2^n): Exponential time

### Big Ω Notation (Ω)
- **Definition**: Lower bound on growth rate
- **Usage**: Best-case analysis
- **Examples**: Ω(n²) means at least quadratic time

### Big Θ Notation (Θ)
- **Definition**: Tight bound on growth rate
- **Usage**: When upper and lower bounds are the same
- **Examples**: Θ(n log n) for comparison-based sorting algorithms

## Master Theorem

For recurrences of the form: T(n) = aT(n/b) + f(n)

### Case 1: f(n) = O(n^(log_b a - ε))
- **Condition**: f(n) grows slower than n^(log_b a)
- **Solution**: T(n) = Θ(n^(log_b a))
- **Example**: T(n) = 9T(n/3) + n → T(n) = Θ(n²)

### Case 2: f(n) = Θ(n^(log_b a))
- **Condition**: f(n) grows at same rate as n^(log_b a)
- **Solution**: T(n) = Θ(n^(log_b a) log n)
- **Example**: T(n) = 2T(n/2) + n → T(n) = Θ(n log n)

### Case 3: f(n) = Ω(n^(log_b a + ε))
- **Condition**: f(n) grows faster than n^(log_b a)
- **Solution**: T(n) = Θ(f(n))
- **Example**: T(n) = T(n/2) + n² → T(n) = Θ(n²)

## Algorithm Analysis Examples

### Sorting Algorithms

| Algorithm | Best | Average | Worst | Space | Stable |
|-----------|------|---------|-------|-------|--------|
| Quick Sort | Ω(n log n) | Θ(n log n) | O(n²) | O(log n) | No |
| Merge Sort | Ω(n log n) | Θ(n log n) | O(n log n) | O(n) | Yes |
| Heap Sort | Ω(n log n) | Θ(n log n) | O(n log n) | O(1) | No |
| Bubble Sort | Ω(n) | Θ(n²) | O(n²) | O(1) | Yes |

### Search Algorithms

| Algorithm | Time Complexity | Space Complexity | Notes |
|-----------|----------------|------------------|-------|
| Linear Search | O(n) | O(1) | Simple, works on unsorted data |
| Binary Search | O(log n) | O(1) | Requires sorted data |
| Hash Table | O(1) average | O(n) | Fast lookups, hash collisions |

### Graph Algorithms

| Algorithm | Time | Space | Application |
|-----------|------|-------|-------------|
| DFS | O(V + E) | O(V) | Topological sort, connected components |
| BFS | O(V + E) | O(V) | Shortest path in unweighted graphs |
| Dijkstra | O((V + E) log V) | O(V) | Shortest path in weighted graphs |
| Bellman-Ford | O(V × E) | O(V) | Negative weight edges |

## Amortized Analysis

### Definition
- **Amortized Cost**: Average cost per operation over a sequence of operations
- **Types**: Aggregate, Accounting, Potential method

### Dynamic Array Example
- **Operations**: Append elements to a resizable array
- **Cost Analysis**:
  - Most appends: O(1) time
  - Resize operations: O(n) time but infrequent
  - Amortized cost: O(1) per operation

## Space Complexity

### Common Space Complexities
- **O(1)**: Constant space (primitive variables)
- **O(log n)**: Logarithmic space (recursion stack)
- **O(n)**: Linear space (arrays, lists)
- **O(n²)**: Quadratic space (matrices)

### Algorithm Space Requirements
- **In-place algorithms**: Modify input, use O(1) extra space
- **Divide and conquer**: O(log n) stack space
- **Dynamic programming**: O(n) or O(n²) for memoization tables

## Running the Examples

```bash
# Compile
javac Chapter18_AdvancedAnalysis/*.java

# Run analysis examples
java -cp . Chapter18_AdvancedAnalysis.AsymptoticAnalysis
```

## Practical Applications

1. **Algorithm Selection**: Choose appropriate algorithms based on constraints
2. **Performance Optimization**: Identify bottlenecks in code
3. **Scalability Analysis**: Predict how algorithms perform with larger inputs
4. **Resource Planning**: Estimate memory and time requirements

## Common Analysis Mistakes

1. **Ignoring Constants**: O(2n) is still O(n), but constants matter in practice
2. **Wrong Base for Logs**: Specify log base when it affects analysis
3. **Hidden Complexities**: Consider all operations, not just dominant terms
4. **Best vs Worst Case**: Always specify which case you're analyzing

## Advanced Topics

- **Smoothed Analysis**: Between worst-case and average-case
- **Parameterized Complexity**: Analysis with additional parameters
- **Fine-grained Complexity**: Distinguishing between similar complexities
- **Lower Bounds**: Theoretical limits on algorithm performance

## Next Steps

After understanding algorithm analysis:
- Practice analyzing your own algorithms
- Study advanced data structures and their complexities
- Explore competitive programming platforms
- Consider research in algorithm design and analysis