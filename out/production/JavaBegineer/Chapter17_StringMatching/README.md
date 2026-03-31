# Chapter 17: String Matching Algorithms

This chapter covers advanced string algorithms including pattern matching, string manipulation, and text processing techniques.

## Files Overview

### 1. StringMatchingAlgorithms.java
**Algorithms Covered:**
- Naive string matching
- Knuth-Morris-Pratt (KMP) algorithm
- Rabin-Karp algorithm
- Z-algorithm
- Longest Common Prefix (LCP)
- String permutations

**Key Concepts:**
- Pattern matching efficiency
- Preprocessing techniques
- Hashing for string comparison
- Prefix/suffix arrays

## String Matching Algorithms

### 1. Naive Approach
- **Time Complexity**: O((n-m+1) × m)
- **Space Complexity**: O(1)
- **Best For**: Small texts, simple implementations
- **Limitations**: Inefficient for large texts

### 2. KMP Algorithm
- **Time Complexity**: O(n + m)
- **Space Complexity**: O(m) for LPS array
- **Key Idea**: Avoid unnecessary character comparisons using prefix table
- **Applications**: Text editors, DNA sequence matching, network security

### 3. Rabin-Karp Algorithm
- **Time Complexity**: Average O(n + m), Worst O((n-m+1) × m)
- **Space Complexity**: O(1)
- **Key Idea**: Use hashing to find pattern matches
- **Advantages**: Multiple pattern matching, 2D pattern matching
- **Applications**: Plagiarism detection, digital forensics

### 4. Z-Algorithm
- **Time Complexity**: O(n + m)
- **Space Complexity**: O(n + m)
- **Key Idea**: Compute Z-array for string matching
- **Applications**: String compression, bioinformatics

## Additional String Problems

### Longest Common Prefix
- Find the longest prefix common to all strings in an array
- Used in autocomplete systems and dictionary applications

### String Permutations
- Generate all possible arrangements of a string
- Important for anagram problems and combinatorial algorithms

## Algorithm Comparisons

| Algorithm | Preprocessing | Matching | Best Case | Worst Case | Space |
|-----------|---------------|----------|-----------|------------|-------|
| Naive | None | O((n-m+1)×m) | O(n) | O((n-m+1)×m) | O(1) |
| KMP | O(m) | O(n) | O(n) | O(n) | O(m) |
| Rabin-Karp | O(m) | O(n) | O(n+m) | O((n-m+1)×m) | O(1) |
| Z-Algorithm | O(m) | O(n) | O(n) | O(n) | O(n) |

## Applications

1. **Text Editors**: Find and replace operations
2. **Search Engines**: Pattern matching in large text corpora
3. **Bioinformatics**: DNA sequence alignment and matching
4. **Network Security**: Intrusion detection, virus scanning
5. **Data Compression**: Pattern recognition in compression algorithms
6. **Natural Language Processing**: Tokenization, parsing

## Running the Examples

```bash
# Compile
javac Chapter17_StringMatching/*.java

# Run string matching examples
java -cp . Chapter17_StringMatching.StringMatchingAlgorithms
```

## Implementation Notes

- **Hashing in Rabin-Karp**: Use large prime numbers to minimize collisions
- **LPS Array in KMP**: Longest Proper Prefix which is also Suffix
- **Z-Array**: Length of longest substring starting at position i that matches prefix
- **Rolling Hash**: Efficient hash updates for sliding windows

## Common Pitfalls

1. **Integer Overflow**: Use long for hash calculations
2. **Negative Hash Values**: Handle negative results in modular arithmetic
3. **Character Encoding**: Consider different character sets
4. **Memory Limits**: Large texts may require streaming approaches

## Advanced Topics

- **Aho-Corasick Algorithm**: Multiple pattern matching
- **Boyer-Moore Algorithm**: Sublinear time in practice
- **Suffix Arrays**: Efficient substring search
- **Trie Data Structure**: Prefix-based string operations
- **Approximate String Matching**: Handling typos and variations

## Next Steps

After mastering string algorithms, explore:
- Chapter 18: Advanced Analysis (Master Theorem, Asymptotic Notation)
- Advanced string problems: Regular expressions, compression algorithms
- Real-world applications: Text mining, information retrieval