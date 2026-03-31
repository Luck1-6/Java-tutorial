# Chapter 20: Tree and Graph Algorithms

This chapter covers intermediate to advanced tree and graph algorithms that are essential for technical interviews and competitive programming.

## Files Overview

### 1. TreeIntermediateProblems.java
**Problems Covered:**
- Level Order Traversal (BFS)
- Validate Binary Search Tree
- Lowest Common Ancestor
- Binary Tree Right Side View
- Sum Root to Leaf Numbers

**Key Concepts:**
- Tree traversals (BFS/DFS)
- BST properties and validation
- Tree path problems
- Level-based operations

### 2. GraphIntermediateProblems.java
**Problems Covered:**
- Number of Islands (DFS)
- Course Schedule (Topological Sort)
- Clone Graph (DFS with memoization)
- Word Ladder (BFS)
- Pacific Atlantic Water Flow (Multi-source BFS)

**Key Concepts:**
- Graph traversal algorithms
- Cycle detection
- Topological sorting
- Multi-source BFS
- Graph cloning and copying

## Tree Algorithms

### Binary Tree Traversals
- **Level Order (BFS)**: O(n) time, O(w) space (w = max width)
- **DFS Variations**: Inorder, preorder, postorder traversals
- **Right Side View**: Modified level order traversal

### BST Operations
- **Validation**: Inorder traversal should be sorted
- **LCA Finding**: Recursive approach with BST properties
- **Path Sum**: Root-to-leaf path calculations

### Graph Algorithms

### Traversal Algorithms
- **DFS**: O(V + E) time, O(V) space
- **BFS**: O(V + E) time, O(V) space
- **Multi-source BFS**: For problems with multiple starting points

### Advanced Graph Problems
- **Topological Sort**: For dependency resolution
- **Cycle Detection**: In directed graphs
- **Graph Cloning**: Deep copy with visited tracking
- **Word Ladder**: Shortest path in unweighted graph

## Time Complexity Analysis

| Algorithm | Time | Space | Application |
|-----------|------|-------|-------------|
| Level Order | O(n) | O(w) | Tree visualization |
| BST Validation | O(n) | O(h) | Tree property checks |
| Lowest Common Ancestor | O(h) | O(h) | Tree queries |
| Right Side View | O(n) | O(w) | Tree views |
| Number of Islands | O(m×n) | O(m×n) | Grid problems |
| Course Schedule | O(V+E) | O(V+E) | Dependency graphs |
| Clone Graph | O(V+E) | O(V) | Graph copying |
| Word Ladder | O(V+E) | O(V) | Shortest paths |
| Pacific Atlantic | O(m×n) | O(m×n) | Multi-source flow |

## Running the Examples

```bash
# Compile tree problems
javac Chapter20_TreeGraphAlgorithms/TreeIntermediateProblems.java

# Compile graph problems
javac Chapter20_TreeGraphAlgorithms/GraphIntermediateProblems.java

# Run tree examples
java -cp . Chapter20_TreeGraphAlgorithms.TreeIntermediateProblems

# Run graph examples
java -cp . Chapter20_TreeGraphAlgorithms.GraphIntermediateProblems
```

## Key Techniques

### Tree Techniques
1. **Recursive Tree Traversal**: For path-based problems
2. **Level Order BFS**: For level-based operations
3. **BST Properties**: For efficient searching and validation
4. **Path Tracking**: For root-to-leaf problems

### Graph Techniques
1. **DFS with Visited**: For exploration and cycle detection
2. **BFS with Queue**: For shortest paths
3. **Topological Sort**: For dependency ordering
4. **Multi-source BFS**: For flow and distance problems

## Common Patterns

- **Tree Recursion**: Base case + recursive calls on children
- **Graph Traversal**: Visited array + DFS/BFS
- **BST Validation**: Inorder traversal properties
- **Topological Sort**: Indegree counting + queue
- **Multi-source**: Multiple starting points in queue

## Applications

- **Tree Algorithms**: File systems, expression parsing, decision trees
- **Graph Algorithms**: Social networks, routing, dependency management
- **Traversal**: Search problems, connectivity analysis
- **Shortest Paths**: Navigation, network routing

## Next Steps

After mastering tree and graph algorithms:
- Chapter 21: Dynamic Programming Intermediate
- Chapter 22: Greedy Algorithms
- Chapter 23: Backtracking
- Advanced graph problems (Dijkstra, MST, etc.)