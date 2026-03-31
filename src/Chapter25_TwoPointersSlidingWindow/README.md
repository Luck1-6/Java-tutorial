# Chapter 25: Two Pointers and Sliding Window

This chapter covers two pointers and sliding window techniques for efficient array and string processing.

## Files Overview

### 1. TwoPointersSlidingWindow.java
**Problems Covered:**
- Container With Most Water
- Trapping Rain Water
- Two Sum (sorted array)
- Three Sum
- Remove Duplicates from Sorted Array
- Minimum Window Substring
- Longest Substring Without Repeating Characters
- Find All Anagrams in String
- Maximum Points You Can Obtain from Cards
- Minimum Size Subarray Sum

**Key Concepts:**
- Two pointers technique
- Sliding window pattern
- Window contraction and expansion
- Optimal window finding

## Two Pointers Problem Types

### Array Problems
- **Two Sum**: Find pair with target sum
- **Three Sum**: Find triplet with zero sum
- **Remove Duplicates**: In-place modification
- **Container Water**: Maximum area calculation

### String Problems
- **Minimum Window**: Smallest substring containing all characters
- **Longest Substring**: Without repeating characters
- **Anagrams**: Find all starting indices

### Sliding Window Problems
- **Fixed Size**: Window of constant length
- **Variable Size**: Dynamic window adjustment
- **Maximum/Minimum**: Optimize window property

## Time Complexity Analysis

| Problem | Time | Space | Window Type |
|---------|------|-------|-------------|
| Container Water | O(n) | O(1) | Two pointers |
| Trapping Rain | O(n) | O(1) | Two pointers |
| Two Sum | O(n) | O(1) | Two pointers |
| Three Sum | O(n²) | O(1) | Two pointers |
| Remove Duplicates | O(n) | O(1) | Two pointers |
| Min Window Substring | O(n) | O(256) | Sliding window |
| Longest Substring | O(n) | O(256) | Sliding window |
| Find Anagrams | O(n) | O(26) | Sliding window |
| Max Points Cards | O(n) | O(1) | Sliding window |
| Min Size Subarray | O(n) | O(1) | Sliding window |

## Running the Examples

```bash
javac Chapter25_TwoPointersSlidingWindow/TwoPointersSlidingWindow.java
java -cp . Chapter25_TwoPointersSlidingWindow.TwoPointersSlidingWindow
```

## Two Pointers Patterns

### Converging Pointers
```java
int left = 0, right = array.length - 1;
while (left < right) {
    // Process array[left] and array[right]
    // Move pointers based on conditions
    if (condition) {
        left++;
    } else {
        right--;
    }
}
```

### Same Direction
```java
int i = 0, j = 0;
while (j < array.length) {
    // Expand window
    // Contract when condition met
    while (condition && i <= j) {
        i++;
    }
    j++;
}
```

## Sliding Window Template

```java
public int slidingWindow(int[] arr, int target) {
    int left = 0;
    int current = 0;
    int result = Integer.MAX_VALUE;

    for (int right = 0; right < arr.length; right++) {
        // Add arr[right] to window
        current += arr[right];

        // Contract window while condition not met
        while (current >= target && left <= right) {
            // Update result
            result = Math.min(result, right - left + 1);
            // Remove arr[left] from window
            current -= arr[left];
            left++;
        }
    }
    return result;
}
```

## Key Techniques

1. **Window Expansion**: Move right pointer to include elements
2. **Window Contraction**: Move left pointer to exclude elements
3. **Invariant Maintenance**: Keep window property valid
4. **Result Tracking**: Update answer during window changes

## Common Patterns

- **Maximum in Window**: Track maximum value
- **Sum in Window**: Maintain running sum
- **Count in Window**: Track frequency/count
- **Valid Window**: Check if window satisfies constraints

## When to Use Two Pointers

- **Sorted Arrays**: Efficient pair finding
- **In-place Modification**: Remove elements
- **Linear Time Required**: Avoid O(n²) solutions
- **Space Constraints**: O(1) space solutions

## When to Use Sliding Window

- **Substring Problems**: Contiguous subarrays
- **Subarray Sum**: Range sum queries
- **Frequency Counting**: Character/element counts
- **Optimization**: Minimize/maximize window properties

## Optimization Tips

- **Precompute Frequencies**: Use arrays for character counts
- **Early Termination**: Break when optimal found
- **Direction Choice**: Choose based on problem constraints
- **Boundary Handling**: Careful with edge cases

## Advanced Applications

- **Multiple Windows**: Nested sliding windows
- **Dynamic Programming**: Combine with DP states
- **Deque for Maximum**: Maintain maximum in window
- **Two Pointers + Binary Search**: Hybrid approaches

## Summary

Two pointers and sliding window techniques provide efficient solutions for:
- Array and string processing problems
- Subarray and substring optimization
- Linear time complexity requirements
- Space-efficient algorithms

This completes the intermediate DSA curriculum, providing a solid foundation for advanced algorithmic problem solving.